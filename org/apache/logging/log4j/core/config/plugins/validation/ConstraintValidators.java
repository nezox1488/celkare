package org.apache.logging.log4j.core.config.plugins.validation;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/validation/ConstraintValidators.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ConstraintValidators {

    // ========== МЕТОДЫ ==========

    private ConstraintValidators() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Collection findValidators(java.lang.annotation.Annotation[] arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.annotation.Annotation.annotationType, java.lang.Class.isAnnotationPresent, org.apache.logging.log4j.core.config.plugins.validation.ConstraintValidators.getValidator, java.util.Collection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.config.plugins.validation.ConstraintValidator getValidator(java.lang.annotation.Annotation arg0, java.lang.Class arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Class.getAnnotation, org.apache.logging.log4j.core.config.plugins.validation.Constraint.value, org.apache.logging.log4j.core.config.plugins.validation.ConstraintValidators.getConstraintValidatorAnnotationType, java.lang.Object.equals, org.apache.logging.log4j.core.util.ReflectionUtil.instantiate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.Type getConstraintValidatorAnnotationType(java.lang.Class arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Class.getGenericInterfaces, java.lang.reflect.ParameterizedType.getRawType, java.lang.Object.equals, java.lang.reflect.ParameterizedType.getActualTypeArguments
        // Доступ к полям: java.lang.Void.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
