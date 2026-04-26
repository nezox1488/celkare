package org.apache.commons.lang3.reflect;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/reflect/ConstructorUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ConstructorUtils {

    // ========== МЕТОДЫ ==========

    public ConstructorUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object invokeConstructor(java.lang.Class arg0, java.lang.Object[] arg1) throws java.lang.NoSuchMethodException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.ArrayUtils.nullToEmpty, org.apache.commons.lang3.ClassUtils.toClass, org.apache.commons.lang3.reflect.ConstructorUtils.invokeConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object invokeConstructor(java.lang.Class arg0, java.lang.Object[] arg1, java.lang.Class[] arg2) throws java.lang.NoSuchMethodException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException {
        // Байткод инструкций: 41
        // Строковые константы: "No such accessible constructor..."
        // Вызовы методов: org.apache.commons.lang3.ArrayUtils.nullToEmpty, org.apache.commons.lang3.reflect.ConstructorUtils.getMatchingAccessibleConstructor, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object invokeExactConstructor(java.lang.Class arg0, java.lang.Object[] arg1) throws java.lang.NoSuchMethodException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.ArrayUtils.nullToEmpty, org.apache.commons.lang3.ClassUtils.toClass, org.apache.commons.lang3.reflect.ConstructorUtils.invokeExactConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object invokeExactConstructor(java.lang.Class arg0, java.lang.Object[] arg1, java.lang.Class[] arg2) throws java.lang.NoSuchMethodException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException {
        // Байткод инструкций: 30
        // Строковые константы: "No such accessible constructor..."
        // Вызовы методов: org.apache.commons.lang3.ArrayUtils.nullToEmpty, org.apache.commons.lang3.reflect.ConstructorUtils.getAccessibleConstructor, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.reflect.Constructor getAccessibleConstructor(java.lang.Class arg0, java.lang.Class[] arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "class cannot be null"
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, java.lang.Class.getConstructor, org.apache.commons.lang3.reflect.ConstructorUtils.getAccessibleConstructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.reflect.Constructor getAccessibleConstructor(java.lang.reflect.Constructor arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "constructor cannot be null"
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, org.apache.commons.lang3.reflect.MemberUtils.isAccessible, java.lang.reflect.Constructor.getDeclaringClass, org.apache.commons.lang3.reflect.ConstructorUtils.isAccessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.reflect.Constructor getMatchingAccessibleConstructor(java.lang.Class arg0, java.lang.Class[] arg1) {
        // Байткод инструкций: 69
        // Строковые константы: "class cannot be null"
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, java.lang.Class.getConstructor, org.apache.commons.lang3.reflect.MemberUtils.setAccessibleWorkaround, java.lang.Class.getConstructors, org.apache.commons.lang3.reflect.MemberUtils.isMatchingConstructor и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isAccessible(java.lang.Class arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Class.getModifiers, java.lang.reflect.Modifier.isPublic, java.lang.Class.getEnclosingClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
