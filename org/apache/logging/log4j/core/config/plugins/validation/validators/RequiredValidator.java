package org.apache.logging.log4j.core.config.plugins.validation.validators;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/validation/validators/RequiredValidator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RequiredValidator implements org.apache.logging.log4j.core.config.plugins.validation.ConstraintValidator {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private org.apache.logging.log4j.core.config.plugins.validation.constraints.Required annotation;

    // ========== МЕТОДЫ ==========

    public RequiredValidator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initialize(org.apache.logging.log4j.core.config.plugins.validation.constraints.Required arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.validation.validators.RequiredValidator.annotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isValid(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.util.Assert.isNonEmpty, org.apache.logging.log4j.core.config.plugins.validation.validators.RequiredValidator.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean err(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: ": "
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.config.plugins.validation.constraints.Required.message, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.validation.validators.RequiredValidator.LOGGER, org.apache.logging.log4j.core.config.plugins.validation.validators.RequiredValidator.annotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void initialize(java.lang.annotation.Annotation arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.validation.validators.RequiredValidator.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
