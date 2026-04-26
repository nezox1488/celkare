package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/ReflectionUtil.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ReflectionUtil {

    // ========== МЕТОДЫ ==========

    private ReflectionUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isAccessible(java.lang.reflect.AccessibleObject arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "No member provided"
        // Вызовы методов: java.util.Objects.requireNonNull, java.lang.reflect.Member.getModifiers, java.lang.reflect.Modifier.isPublic, java.lang.reflect.Member.getDeclaringClass, java.lang.Class.getModifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void makeAccessible(java.lang.reflect.AccessibleObject arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.util.ReflectionUtil.isAccessible, java.lang.reflect.AccessibleObject.isAccessible, java.lang.reflect.AccessibleObject.setAccessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void makeAccessible(java.lang.reflect.Field arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "No field provided"
        // Вызовы методов: java.util.Objects.requireNonNull, org.apache.logging.log4j.core.util.ReflectionUtil.isAccessible, java.lang.reflect.Field.getModifiers, java.lang.reflect.Modifier.isFinal, java.lang.reflect.Field.isAccessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object getFieldValue(java.lang.reflect.Field arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "No instance given for non-stat..."
        // Вызовы методов: org.apache.logging.log4j.core.util.ReflectionUtil.makeAccessible, java.lang.reflect.Field.getModifiers, java.lang.reflect.Modifier.isStatic, java.util.Objects.requireNonNull, java.lang.reflect.Field.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object getStaticFieldValue(java.lang.reflect.Field arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.ReflectionUtil.getFieldValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setFieldValue(java.lang.reflect.Field arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 26
        // Строковые константы: "No instance given for non-stat..."
        // Вызовы методов: org.apache.logging.log4j.core.util.ReflectionUtil.makeAccessible, java.lang.reflect.Field.getModifiers, java.lang.reflect.Modifier.isStatic, java.util.Objects.requireNonNull, java.lang.reflect.Field.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setStaticFieldValue(java.lang.reflect.Field arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.util.ReflectionUtil.setFieldValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.reflect.Constructor getDefaultConstructor(java.lang.Class arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "No class provided"
        // Вызовы методов: java.util.Objects.requireNonNull, java.lang.Class.getDeclaredConstructor, org.apache.logging.log4j.core.util.ReflectionUtil.makeAccessible, java.lang.Class.getConstructor, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object instantiate(java.lang.Class arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "No class provided", "Unreachable"
        // Вызовы методов: java.util.Objects.requireNonNull, org.apache.logging.log4j.core.util.ReflectionUtil.getDefaultConstructor, java.lang.reflect.Constructor.newInstance, java.lang.IllegalArgumentException.<init>, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
