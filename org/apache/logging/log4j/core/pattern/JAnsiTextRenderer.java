package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/JAnsiTextRenderer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class JAnsiTextRenderer implements org.apache.logging.log4j.core.pattern.TextRenderer {

    // ========== ПОЛЯ ==========
    public static final java.util.Map DefaultExceptionStyleMap;
    static final java.util.Map DefaultMessageStyleMap;
    private static final java.util.Map PrefedinedStyleMaps;
    private final java.lang.String beginToken;
    private final int beginTokenLen;
    private final java.lang.String endToken;
    private final int endTokenLen;
    private final java.util.Map styleMap;

    // ========== МЕТОДЫ ==========

    private static void put(java.util.Map arg0, java.lang.String arg1, org.fusesource.jansi.AnsiRenderer$Code[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JAnsiTextRenderer(java.lang.String[] arg0, java.util.Map arg1) {
        // Байткод инструкций: 209
        // Строковые константы: "@|", "|@", " " и еще 8
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.split, java.util.Map.size, java.util.HashMap.<init>, java.util.Map.putAll и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.PrefedinedStyleMaps, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.styleMap, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.beginToken, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.endToken, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.beginTokenLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getStyleMap() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.styleMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void render(org.fusesource.jansi.Ansi arg0, org.fusesource.jansi.AnsiRenderer$Code arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: org.fusesource.jansi.AnsiRenderer$Code.isColor, org.fusesource.jansi.AnsiRenderer$Code.isBackground, org.fusesource.jansi.AnsiRenderer$Code.getColor, org.fusesource.jansi.Ansi.bg, org.fusesource.jansi.Ansi.fg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void render(org.fusesource.jansi.Ansi arg0, org.fusesource.jansi.AnsiRenderer$Code[] arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.render
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String render(java.lang.String arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: org.fusesource.jansi.Ansi.ansi, java.util.Map.get, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.render, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.toCode, org.fusesource.jansi.Ansi.a
        // Доступ к полям: org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.styleMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void render(java.lang.String arg0, java.lang.StringBuilder arg1, java.lang.String arg2) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.render, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void render(java.lang.StringBuilder arg0, java.lang.StringBuilder arg1) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 98
        // Строковые константы: " ", ","
        // Вызовы методов: java.lang.StringBuilder.indexOf, java.lang.StringBuilder.append, java.lang.StringBuilder.length, java.lang.StringBuilder.substring, java.lang.String.split и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.beginToken, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.endToken, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.beginTokenLen, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.endTokenLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.fusesource.jansi.AnsiRenderer$Code toCode(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.toUpperCase, org.fusesource.jansi.AnsiRenderer$Code.valueOf
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 32
        // Строковые константы: "JAnsiMessageRenderer [beginTok...", ", beginTokenLen=", ", endToken=" и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.beginToken, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.beginTokenLen, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.endToken, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.endTokenLen, org.apache.logging.log4j.core.pattern.JAnsiTextRenderer.styleMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
