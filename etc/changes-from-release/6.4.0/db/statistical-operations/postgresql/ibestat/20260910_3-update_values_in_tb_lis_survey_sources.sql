-- --------------------------------------------------------------------------------------------------
-- --------------------------------------  SOLO PARA IBESTAT  ---------------------------------------
-- --------------------------------------------------------------------------------------------------
-- --------------------------------------------------------------------------------------------------
-- ---- Poblar la descripción (es/en/ca) de los valores de TB_LIS_SURVEY_SOURCES.
-- ---- Las filas ya existen (solo con IDENTIFIER); se crea la internacionalización y se actualiza
-- ---- la columna DESCRIPTION para que el desplegable muestre la etiqueta en lugar del código.
-- ---- Script re-ejecutable: cada bloque solo actúa si el IDENTIFIER existe y su DESCRIPTION es NULL.
-- --------------------------------------------------------------------------------------------------

-- NOTA. Cada bloque DO $$ ... END $$ debe ejecutarse en secuencia.
--------------------------------------------------------------------------------------------------------------------------

-- ===========================================================
-- ENCUESTA
-- ===========================================================
DO $$
BEGIN
    IF EXISTS (SELECT 1 FROM TB_LIS_SURVEY_SOURCES WHERE IDENTIFIER = 'ENCUESTA' AND DESCRIPTION IS NULL) THEN

        INSERT INTO TB_INTERNATIONAL_STRINGS (ID, VERSION)
        VALUES (GET_NEXT_SEQUENCE_VALUE('I18NSTRS'), 1);
        UPDATE TB_SEQUENCES SET SEQUENCE_NEXT_VALUE = SEQUENCE_NEXT_VALUE + 1 WHERE SEQUENCE_NAME = 'I18NSTRS';

        INSERT INTO TB_LOCALISED_STRINGS (ID, LABEL, LOCALE, INTERNATIONAL_STRING_FK, VERSION)
        VALUES (GET_NEXT_SEQUENCE_VALUE('L10NSTRS'), 'Encuesta', 'es',
                (SELECT MAX(ID) FROM TB_INTERNATIONAL_STRINGS), 1);
        UPDATE TB_SEQUENCES SET SEQUENCE_NEXT_VALUE = SEQUENCE_NEXT_VALUE + 1 WHERE SEQUENCE_NAME = 'L10NSTRS';

        INSERT INTO TB_LOCALISED_STRINGS (ID, LABEL, LOCALE, INTERNATIONAL_STRING_FK, VERSION)
        VALUES (GET_NEXT_SEQUENCE_VALUE('L10NSTRS'), 'Survey', 'en',
                (SELECT MAX(ID) FROM TB_INTERNATIONAL_STRINGS), 1);
        UPDATE TB_SEQUENCES SET SEQUENCE_NEXT_VALUE = SEQUENCE_NEXT_VALUE + 1 WHERE SEQUENCE_NAME = 'L10NSTRS';

        INSERT INTO TB_LOCALISED_STRINGS (ID, LABEL, LOCALE, INTERNATIONAL_STRING_FK, VERSION)
        VALUES (GET_NEXT_SEQUENCE_VALUE('L10NSTRS'), 'Enquesta', 'ca',
                (SELECT MAX(ID) FROM TB_INTERNATIONAL_STRINGS), 1);
        UPDATE TB_SEQUENCES SET SEQUENCE_NEXT_VALUE = SEQUENCE_NEXT_VALUE + 1 WHERE SEQUENCE_NAME = 'L10NSTRS';

        UPDATE TB_LIS_SURVEY_SOURCES
        SET DESCRIPTION = (SELECT MAX(ID) FROM TB_INTERNATIONAL_STRINGS)
        WHERE IDENTIFIER = 'ENCUESTA';

    END IF;
END $$;

-- ===========================================================
-- ADMINISTRACION
-- ===========================================================
DO $$
BEGIN
    IF EXISTS (SELECT 1 FROM TB_LIS_SURVEY_SOURCES WHERE IDENTIFIER = 'ADMINISTRACION' AND DESCRIPTION IS NULL) THEN

        INSERT INTO TB_INTERNATIONAL_STRINGS (ID, VERSION)
        VALUES (GET_NEXT_SEQUENCE_VALUE('I18NSTRS'), 1);
        UPDATE TB_SEQUENCES SET SEQUENCE_NEXT_VALUE = SEQUENCE_NEXT_VALUE + 1 WHERE SEQUENCE_NAME = 'I18NSTRS';

        INSERT INTO TB_LOCALISED_STRINGS (ID, LABEL, LOCALE, INTERNATIONAL_STRING_FK, VERSION)
        VALUES (GET_NEXT_SEQUENCE_VALUE('L10NSTRS'), 'Administración', 'es',
                (SELECT MAX(ID) FROM TB_INTERNATIONAL_STRINGS), 1);
        UPDATE TB_SEQUENCES SET SEQUENCE_NEXT_VALUE = SEQUENCE_NEXT_VALUE + 1 WHERE SEQUENCE_NAME = 'L10NSTRS';

        INSERT INTO TB_LOCALISED_STRINGS (ID, LABEL, LOCALE, INTERNATIONAL_STRING_FK, VERSION)
        VALUES (GET_NEXT_SEQUENCE_VALUE('L10NSTRS'), 'Administration', 'en',
                (SELECT MAX(ID) FROM TB_INTERNATIONAL_STRINGS), 1);
        UPDATE TB_SEQUENCES SET SEQUENCE_NEXT_VALUE = SEQUENCE_NEXT_VALUE + 1 WHERE SEQUENCE_NAME = 'L10NSTRS';

        INSERT INTO TB_LOCALISED_STRINGS (ID, LABEL, LOCALE, INTERNATIONAL_STRING_FK, VERSION)
        VALUES (GET_NEXT_SEQUENCE_VALUE('L10NSTRS'), 'Administració', 'ca',
                (SELECT MAX(ID) FROM TB_INTERNATIONAL_STRINGS), 1);
        UPDATE TB_SEQUENCES SET SEQUENCE_NEXT_VALUE = SEQUENCE_NEXT_VALUE + 1 WHERE SEQUENCE_NAME = 'L10NSTRS';

        UPDATE TB_LIS_SURVEY_SOURCES
        SET DESCRIPTION = (SELECT MAX(ID) FROM TB_INTERNATIONAL_STRINGS)
        WHERE IDENTIFIER = 'ADMINISTRACION';

    END IF;
END $$;
