DELIMITER $$

CREATE PROCEDURE sp_division(IN a DOUBLE, IN b DOUBLE)
BEGIN
    IF b = 0 THEN
        INSERT INTO operaciones (operando_a, operando_b, resultado, estado)
        VALUES (a, b, NULL, 'error');
    ELSE
        INSERT INTO operaciones (operando_a, operando_b, resultado, estado)
        VALUES (a, b, a / b, 'completado');
    END IF;
END $$

DELIMITER ;