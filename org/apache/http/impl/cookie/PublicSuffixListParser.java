package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/PublicSuffixListParser.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class PublicSuffixListParser {

    // ========== ПОЛЯ ==========
    private static final int MAX_LINE_LEN = 256;
    private final org.apache.http.impl.cookie.PublicSuffixFilter filter;

    // ========== МЕТОДЫ ==========

    PublicSuffixListParser(org.apache.http.impl.cookie.PublicSuffixFilter arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.cookie.PublicSuffixListParser.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parse(java.io.Reader arg0) throws java.io.IOException {
        // Байткод инструкций: 86
        // Строковые константы: "//", ".", "!"
        // Вызовы методов: java.util.ArrayList.<init>, java.io.BufferedReader.<init>, java.lang.StringBuilder.<init>, org.apache.http.impl.cookie.PublicSuffixListParser.readLine, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.cookie.PublicSuffixListParser.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean readLine(java.io.Reader arg0, java.lang.StringBuilder arg1) throws java.io.IOException {
        // Байткод инструкций: 54
        // Строковые константы: "Line too long"
        // Вызовы методов: java.lang.StringBuilder.setLength, java.io.Reader.read, java.lang.Character.isWhitespace, java.lang.StringBuilder.append, java.lang.StringBuilder.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
