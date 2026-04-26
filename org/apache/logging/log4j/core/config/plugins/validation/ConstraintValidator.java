package org.apache.logging.log4j.core.config.plugins.validation;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/validation/ConstraintValidator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ConstraintValidator {

    // ========== МЕТОДЫ ==========

    public abstract void initialize(java.lang.annotation.Annotation arg0);

    public abstract boolean isValid(java.lang.String arg0, java.lang.Object arg1);

}
