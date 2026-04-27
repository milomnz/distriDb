DELIMITER $$

CREATE PROCEDURE sp_division(IN a DOUBLE, IN b DOUBLE, OUT p_resultado DOUBLE)
BEGIN
    DECLARE resultado DOUBLE;
    IF b = 0 THEN
        SET p_resultado = NULL;
        INSERT INTO operaciones (operando_a, operando_b, resultado, estado)
        VALUES (a, b, NULL, 'error');
    ELSE
        SET resultado = a / b;
        SET p_resultado = resultado;
        INSERT INTO operaciones (operando_a, operando_b, resultado, estado)
        VALUES (a, b, resultado, 'completado');
    END IF;
END $$

DELIMITER ;