-- ========== 1) VIEW ==========
CREATE OR REPLACE VIEW v_donation_details AS
SELECT n.donation_id,
       n.donation_date,
       n.status,
       d.first_name || ' ' || d.last_name AS donor_name,
       k.kitchen_name,
       f.item_name,
       c.quantity,
       f.unit
FROM donation n
JOIN donor d            ON d.donor_id = n.donor_id
JOIN charity_kitchen k  ON k.kitchen_id = n.kitchen_id
JOIN contains c         ON c.donation_id = n.donation_id
JOIN food_item f        ON f.item_id = c.item_id;

SELECT * FROM v_donation_details;

-- ========== 2) MATERIALIZED VIEW ==========
CREATE MATERIALIZED VIEW mv_donor_summary AS
SELECT d.donor_id,
       d.first_name || ' ' || d.last_name AS donor_name,
       COUNT(DISTINCT n.donation_id) AS total_donations,
       COALESCE(SUM(c.quantity), 0) AS total_quantity
FROM donor d
LEFT JOIN donation n  ON n.donor_id = d.donor_id
LEFT JOIN contains c  ON c.donation_id = n.donation_id
GROUP BY d.donor_id, d.first_name, d.last_name;

SELECT * FROM mv_donor_summary;
REFRESH MATERIALIZED VIEW mv_donor_summary;

-- ========== 3) FUNCTION ==========
CREATE OR REPLACE FUNCTION get_donor_total_donations(p_donor_id INT)
RETURNS INT AS $$
DECLARE
    total INT;
BEGIN
    SELECT COUNT(*) INTO total
    FROM donation
    WHERE donor_id = p_donor_id;
    RETURN total;
END;
$$ LANGUAGE plpgsql;

SELECT get_donor_total_donations(1);

-- ========== 4) STORED PROCEDURE ==========
CREATE OR REPLACE PROCEDURE update_donation_status(p_donation_id INT, p_new_status VARCHAR)
LANGUAGE plpgsql
AS $$
BEGIN
    UPDATE donation
    SET status = p_new_status
    WHERE donation_id = p_donation_id;
END;
$$;

CALL update_donation_status(2, 'Received');
SELECT donation_id, status FROM donation;

-- ========== 5) INDEX ==========
CREATE INDEX idx_donation_donor_id ON donation(donor_id);

SELECT indexname, indexdef FROM pg_indexes WHERE tablename = 'donation';
