package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/Java7Support.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class Java7Support {

    // ========== ПОЛЯ ==========
    private static final boolean IS_JAVA7;
    private static java.lang.reflect.Method isSymbolicLink;
    private static java.lang.reflect.Method delete;
    private static java.lang.reflect.Method toPath;
    private static java.lang.reflect.Method exists;
    private static java.lang.reflect.Method toFile;
    private static java.lang.reflect.Method readSymlink;
    private static java.lang.reflect.Method createSymlink;
    private static java.lang.Object emptyLinkOpts;
    private static java.lang.Object emptyFileAttributes;

    // ========== МЕТОДЫ ==========

    Java7Support() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isSymLink(java.io.File arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.Boolean.booleanValue, java.lang.RuntimeException.<init>
        // Доступ к полям: org.apache.commons.io.Java7Support.toPath, org.apache.commons.io.Java7Support.isSymbolicLink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.io.File readSymbolicLink(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.RuntimeException.<init>
        // Доступ к полям: org.apache.commons.io.Java7Support.toPath, org.apache.commons.io.Java7Support.readSymlink, org.apache.commons.io.Java7Support.toFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean exists(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.Boolean.booleanValue, java.lang.RuntimeException.<init>, java.lang.reflect.InvocationTargetException.getTargetException
        // Доступ к полям: org.apache.commons.io.Java7Support.toPath, org.apache.commons.io.Java7Support.exists, org.apache.commons.io.Java7Support.emptyLinkOpts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.io.File createSymbolicLink(java.io.File arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 59
        // Вызовы методов: org.apache.commons.io.Java7Support.exists, java.lang.reflect.Method.invoke, java.lang.RuntimeException.<init>, java.lang.reflect.InvocationTargetException.getTargetException и другие...
        // Доступ к полям: org.apache.commons.io.Java7Support.toPath, org.apache.commons.io.Java7Support.createSymlink, org.apache.commons.io.Java7Support.emptyFileAttributes, org.apache.commons.io.Java7Support.toFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void delete(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.RuntimeException.<init>, java.lang.reflect.InvocationTargetException.getTargetException
        // Доступ к полям: org.apache.commons.io.Java7Support.toPath, org.apache.commons.io.Java7Support.delete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isAtLeastJava7() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.io.Java7Support.IS_JAVA7
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
