-- Member 2: Charity Kitchens. Run AFTER KitchenSeeder. Safe to run more than once.

-- 1) VIEW: each kitchen with its phones and number of donations
DROP VIEW IF EXISTS v_kitchen_details;
CREATE VIEW v_kitchen_details AS
SELECT k.kitchen_id, k.kitchen_name, k.city, k.governorate, k.capacity,
       EXTRACT(YEAR FROM AGE(CURRENT_DATE, k.opening_date))::INT AS years_active,
       STRING_AGG(DISTINCT p.phone, ', ') AS phones,
       COUNT(DISTINCT d.donation_id) AS total_donations
FROM charity_kitchen k
LEFT JOIN kitchen_phone p ON p.kitchen_id = k.kitchen_id
LEFT JOIN donation d      ON d.kitchen_id = k.kitchen_id
GROUP BY k.kitchen_id;

SELECT * FROM v_kitchen_details;

-- 2) MATERIALIZED VIEW: kitchens and capacity per governorate
DROP MATERIALIZED VIEW IF EXISTS mv_governorate_capacity;
CREATE MATERIALIZED VIEW mv_governorate_capacity AS
SELECT governorate,
       COUNT(*) AS total_kitchens,
       SUM(capacity) AS total_capacity
FROM charity_kitchen
GROUP BY governorate;

SELECT * FROM mv_governorate_capacity;

-- 3) FUNCTION: number of donations received by a kitchen
CREATE OR REPLACE FUNCTION get_kitchen_donation_count(p_kitchen_id INT)
RETURNS INT AS $$
    SELECT COUNT(*)::INT FROM donation WHERE kitchen_id = p_kitchen_id;
$$ LANGUAGE sql;

SELECT kitchen_id, kitchen_name, get_kitchen_donation_count(kitchen_id) AS donations
FROM charity_kitchen;

-- 4) STORED PROCEDURE: change a kitchen's capacity
CREATE OR REPLACE PROCEDURE update_kitchen_capacity(p_kitchen_id INT, p_capacity INT)
LANGUAGE plpgsql AS $$
BEGIN
    UPDATE charity_kitchen SET capacity = p_capacity WHERE kitchen_id = p_kitchen_id;
    IF NOT FOUND THEN
        RAISE EXCEPTION 'Kitchen % does not exist', p_kitchen_id;
    END IF;
END;
$$;

CALL update_kitchen_capacity(1, 150);  -- 1 = first kitchen_id in the table
SELECT kitchen_id, kitchen_name, capacity FROM charity_kitchen ORDER BY kitchen_id;

-- 5) INDEX: search kitchens by governorate
CREATE INDEX IF NOT EXISTS idx_kitchen_governorate ON charity_kitchen(governorate);

SELECT indexname, indexdef FROM pg_indexes WHERE tablename = 'charity_kitchen';
