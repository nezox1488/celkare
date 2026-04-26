package org.apache.logging.log4j.core.config.plugins.validation.validators;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/validation/validators/ValidPortValidator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ValidPortValidator implements org.apache.logging.log4j.core.config.plugins.validation.ConstraintValidator {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private org.apache.logging.log4j.core.config.plugins.validation.constraints.ValidPort annotation;

    // ========== МЕТОДЫ ==========

    public ValidPortValidator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initialize(org.apache.logging.log4j.core.config.plugins.validation.constraints.ValidPort arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.validation.validators.ValidPortValidator.annotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isValid(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 46
        // Числовые константы: 65535
        // Вызовы методов: java.lang.Object.toString, java.lang.Integer.valueOf, org.apache.logging.log4j.core.config.plugins.convert.TypeConverters.convert, org.apache.logging.log4j.core.config.plugins.validation.validators.ValidPortValidator.isValid, java.lang.Class.isInstance
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.validation.validators.ValidPortValidator.LOGGER, org.apache.logging.log4j.core.config.plugins.validation.validators.ValidPortValidator.annotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void initialize(java.lang.annotation.Annotation arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.validation.validators.ValidPortValidator.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
