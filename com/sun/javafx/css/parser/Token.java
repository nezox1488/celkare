package com.sun.javafx.css.parser;

// Декомпилировано с демаппингом из: com/sun/javafx/css/parser/Token.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Token {

    // ========== ПОЛЯ ==========
    public static final int EOF = -1;
    public static final int INVALID = 0;
    public static final int SKIP = 1;
    public static final com.sun.javafx.css.parser.Token EOF_TOKEN;
    public static final com.sun.javafx.css.parser.Token INVALID_TOKEN;
    public static final com.sun.javafx.css.parser.Token SKIP_TOKEN;
    private final java.lang.String text;
    private int offset;
    private int line;
    private final int type;

    // ========== МЕТОДЫ ==========

    public Token(int arg0, java.lang.String arg1, int arg2, int arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.css.parser.Token.type, com.sun.javafx.css.parser.Token.text, com.sun.javafx.css.parser.Token.line, com.sun.javafx.css.parser.Token.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Token(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.css.parser.Token.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Token(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.css.parser.Token.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Token() {
        // Байткод инструкций: 5
        // Строковые константы: "INVALID"
        // Вызовы методов: com.sun.javafx.css.parser.Token.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getText() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.css.parser.Token.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.css.parser.Token.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLine() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.css.parser.Token.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void setLine(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.css.parser.Token.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.css.parser.Token.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void setOffset(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.css.parser.Token.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 33
        // Строковые константы: ",<"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.sun.javafx.css.parser.Token.line, com.sun.javafx.css.parser.Token.offset, com.sun.javafx.css.parser.Token.text, com.sun.javafx.css.parser.Token.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.Object.getClass, java.lang.String.equals
        // Доступ к полям: com.sun.javafx.css.parser.Token.type, com.sun.javafx.css.parser.Token.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.sun.javafx.css.parser.Token.type, com.sun.javafx.css.parser.Token.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
