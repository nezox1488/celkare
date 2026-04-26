package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/URLHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class URLHandler {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PROPNAME = "urlhandler.props";
    private static final java.util.Map handlers;
    private static final boolean DEBUG;

    // ========== МЕТОДЫ ==========

    public URLHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.impl.URLHandler get(java.net.URL arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: java.net.URL.getProtocol, java.util.Map.get, java.lang.reflect.Method.invoke, java.io.PrintStream.println, com.ibm.icu.impl.URLHandler.getDefault и другие...
        // Доступ к полям: com.ibm.icu.impl.URLHandler.handlers, com.ibm.icu.impl.URLHandler.DEBUG, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static com.ibm.icu.impl.URLHandler getDefault(java.net.URL arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "file", "jar", "wsjar"
        // Вызовы методов: java.net.URL.getProtocol, java.lang.String.equals, com.ibm.icu.impl.URLHandler$FileURLHandler.<init>, com.ibm.icu.impl.URLHandler$JarURLHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void guide(com.ibm.icu.impl.URLHandler$URLVisitor arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.URLHandler.guide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void guide(com.ibm.icu.impl.URLHandler$URLVisitor arg0, boolean arg1, boolean arg2);

    static boolean access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.impl.URLHandler.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
