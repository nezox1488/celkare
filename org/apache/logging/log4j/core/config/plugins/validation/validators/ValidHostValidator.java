package org.apache.logging.log4j.core.config.plugins.validation.validators;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/validation/validators/ValidHostValidator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ValidHostValidator implements org.apache.logging.log4j.core.config.plugins.validation.ConstraintValidator {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private org.apache.logging.log4j.core.config.plugins.validation.constraints.ValidHost annotation;

    // ========== МЕТОДЫ ==========

    public ValidHostValidator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initialize(org.apache.logging.log4j.core.config.plugins.validation.constraints.ValidHost arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.validation.validators.ValidHostValidator.annotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isValid(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.validation.constraints.ValidHost.message, org.apache.logging.log4j.Logger.error, java.lang.Object.toString, java.net.InetAddress.getByName
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.validation.validators.ValidHostValidator.LOGGER, org.apache.logging.log4j.core.config.plugins.validation.validators.ValidHostValidator.annotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void initialize(java.lang.annotation.Annotation arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.config.plugins.validation.validators.ValidHostValidator.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
