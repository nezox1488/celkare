package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/StackWalkUtil.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class StackWalkUtil {

    // ========== МЕТОДЫ ==========

    private StackWalkUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.StackTraceElement[] stackWalkArray(java.lang.Object[] arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object stackWalkGetMethod(java.lang.Class arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getStackTrace, java.lang.StackTraceElement.getClassName, java.lang.Class.getName, java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isSameMethod(java.lang.StackTraceElement arg0, java.lang.StackTraceElement arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.StackTraceElement.getMethodName, org.lwjgl.system.StackWalkUtil.isSameMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isSameMethod(java.lang.StackTraceElement arg0, java.lang.StackTraceElement arg1, java.lang.String arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.StackTraceElement.getMethodName, java.lang.String.equals, java.lang.StackTraceElement.getClassName, java.lang.StackTraceElement.getFileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isAutoCloseable(java.lang.StackTraceElement arg0, java.lang.StackTraceElement arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "$closeResource", "closeFinally", "AutoCloseable.kt"
        // Вызовы методов: org.lwjgl.system.StackWalkUtil.isSameMethod, java.lang.StackTraceElement.getMethodName, java.lang.String.equals, java.lang.StackTraceElement.getFileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.Object stackWalkCheckPop(java.lang.Class arg0, java.lang.Object arg1) {
        // Байткод инструкций: 69
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getStackTrace, java.lang.StackTraceElement.getClassName, java.lang.Class.getName, java.lang.String.startsWith и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] stackWalkGetTrace() {
        // Байткод инструкций: 28
        // Строковые константы: "org.lwjgl.system.Memory"
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getStackTrace, java.lang.StackTraceElement.getClassName, java.lang.String.startsWith, java.util.Arrays.copyOfRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
