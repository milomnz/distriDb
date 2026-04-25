DELIMITER $$

CREATE PROCEDURE sp_multiplicacion(IN a DOUBLE, IN b DOUBLE)
BEGIN
    INSERT INTO operaciones (operando_a, operando_b, resultado, estado)
    VALUES (a, b, a * b, 'completado');
END $$

DELIMITER ;