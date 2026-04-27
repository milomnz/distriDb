DELIMITER $$

CREATE PROCEDURE sp_multiplicacion(IN a DOUBLE, IN b DOUBLE, OUT p_resultado DOUBLE)
BEGIN
    DECLARE resultado DOUBLE;
    SET resultado = a * b;
    SET p_resultado = resultado;
    INSERT INTO operaciones (operando_a, operando_b, resultado, estado)
    VALUES (a, b, resultado, 'completado');
END $$

DELIMITER ;