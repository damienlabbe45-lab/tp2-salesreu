DELIMITER //
CREATE TRIGGER trg_reserve_date_before_insert
    BEFORE INSERT ON reserve
    FOR EACH ROW
BEGIN
    IF NEW.date < CURDATE() THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'La date de reservation ne peut pas etre dans le passe';
END IF;
END//
DELIMITER ;