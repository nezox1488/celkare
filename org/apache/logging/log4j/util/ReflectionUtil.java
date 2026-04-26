package org.apache.logging.log4j.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/util/ReflectionUtil.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ReflectionUtil {

    // ========== ПОЛЯ ==========
    static final int JDK_7u25_OFFSET;
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final boolean SUN_REFLECTION_SUPPORTED;
    private static final java.lang.reflect.Method GET_CALLER_CLASS;
    private static final org.apache.logging.log4j.util.ReflectionUtil$PrivateSecurityManager SECURITY_MANAGER;

    // ========== МЕТОДЫ ==========

    private ReflectionUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean supportsFastReflection() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.util.ReflectionUtil.SUN_REFLECTION_SUPPORTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Class getCallerClass(int arg0) {
        // Байткод инструкций: 61
        // Строковые константы: "Error in ReflectionUtil.getCal...", "Could not find class in Reflec..."
        // Вызовы методов: java.lang.Integer.toString, java.lang.IndexOutOfBoundsException.<init>, org.apache.logging.log4j.util.ReflectionUtil.supportsFastReflection, java.lang.Integer.valueOf, java.lang.reflect.Method.invoke и другие...
        // Доступ к полям: org.apache.logging.log4j.util.ReflectionUtil.GET_CALLER_CLASS, org.apache.logging.log4j.util.ReflectionUtil.JDK_7u25_OFFSET, org.apache.logging.log4j.util.ReflectionUtil.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.StackTraceElement getEquivalentStackTraceElement(int arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "Could not find an appropriate ..."
        // Вызовы методов: java.lang.Throwable.<init>, java.lang.Throwable.getStackTrace, org.apache.logging.log4j.util.ReflectionUtil.isValid, java.lang.Integer.valueOf, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.util.ReflectionUtil.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isValid(java.lang.StackTraceElement arg0) {
        // Байткод инструкций: 66
        // Строковые константы: "sun.reflect.", "java.lang.reflect.", "invoke" и еще 6
        // Вызовы методов: java.lang.StackTraceElement.isNativeMethod, java.lang.StackTraceElement.getClassName, java.lang.String.startsWith, java.lang.StackTraceElement.getMethodName, java.lang.String.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Class getCallerClass(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Строковые константы: ""
        // Вызовы методов: org.apache.logging.log4j.util.ReflectionUtil.getCallerClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Class getCallerClass(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: org.apache.logging.log4j.util.ReflectionUtil.supportsFastReflection, org.apache.logging.log4j.util.ReflectionUtil.getCallerClass, java.lang.Class.getName, java.lang.String.equals, java.lang.String.startsWith и другие...
        // Доступ к полям: org.apache.logging.log4j.util.ReflectionUtil.SECURITY_MANAGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Class getCallerClass(java.lang.Class arg0) {
        // Байткод инструкций: 54
        // Строковые константы: ""
        // Вызовы методов: org.apache.logging.log4j.util.ReflectionUtil.supportsFastReflection, org.apache.logging.log4j.util.ReflectionUtil.getCallerClass, java.lang.Object.equals, org.apache.logging.log4j.util.ReflectionUtil$PrivateSecurityManager.getCallerClass, java.lang.Class.getName и другие...
        // Доступ к полям: org.apache.logging.log4j.util.ReflectionUtil.SECURITY_MANAGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getCallerClassName(java.lang.String arg0, java.lang.String arg1, java.lang.StackTraceElement[] arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.StackTraceElement.getClassName, java.lang.String.equals, java.lang.String.startsWith, java.lang.Class.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Stack getCurrentStackTrace() {
        // Байткод инструкций: 67
        // Вызовы методов: org.apache.logging.log4j.util.ReflectionUtil$PrivateSecurityManager.getClassContext, java.util.Stack.<init>, java.util.Stack.ensureCapacity, java.util.Stack.push, org.apache.logging.log4j.util.ReflectionUtil.supportsFastReflection и другие...
        // Доступ к полям: org.apache.logging.log4j.util.ReflectionUtil.SECURITY_MANAGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
