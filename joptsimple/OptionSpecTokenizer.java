package joptsimple;

// Декомпилировано с демаппингом из: joptsimple/OptionSpecTokenizer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class OptionSpecTokenizer {

    // ========== ПОЛЯ ==========
    private static final char POSIXLY_CORRECT_MARKER = 43;
    private static final char HELP_MARKER = 42;
    private java.lang.String specification;
    private int index;

    // ========== МЕТОДЫ ==========

    OptionSpecTokenizer(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "null option specification"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: joptsimple.OptionSpecTokenizer.specification
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean hasMore() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: joptsimple.OptionSpecTokenizer.index, joptsimple.OptionSpecTokenizer.specification
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    joptsimple.AbstractOptionSpec next() {
        // Байткод инструкций: 93
        // Строковые константы: "W"
        // Вызовы методов: joptsimple.OptionSpecTokenizer.hasMore, java.util.NoSuchElementException.<init>, java.lang.String.charAt, java.lang.String.valueOf, java.lang.String.equals и другие...
        // Доступ к полям: joptsimple.OptionSpecTokenizer.specification, joptsimple.OptionSpecTokenizer.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void configure(joptsimple.OptionParser arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: joptsimple.OptionSpecTokenizer.adjustForPosixlyCorrect, joptsimple.OptionSpecTokenizer.hasMore, joptsimple.OptionSpecTokenizer.next, joptsimple.OptionParser.recognize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void adjustForPosixlyCorrect(joptsimple.OptionParser arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.String.charAt, joptsimple.OptionParser.posixlyCorrect, java.lang.String.substring
        // Доступ к полям: joptsimple.OptionSpecTokenizer.specification
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private joptsimple.AbstractOptionSpec handleReservedForExtensionsToken() {
        // Байткод инструкций: 29
        // Строковые константы: "W"
        // Вызовы методов: joptsimple.OptionSpecTokenizer.hasMore, joptsimple.NoArgumentOptionSpec.<init>, java.lang.String.charAt, joptsimple.AlternativeLongOptionSpec.<init>
        // Доступ к полям: joptsimple.OptionSpecTokenizer.specification, joptsimple.OptionSpecTokenizer.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private joptsimple.AbstractOptionSpec handleArgumentAcceptingOption(java.lang.String arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: joptsimple.OptionSpecTokenizer.hasMore, java.lang.String.charAt, joptsimple.OptionalArgumentOptionSpec.<init>, joptsimple.RequiredArgumentOptionSpec.<init>
        // Доступ к полям: joptsimple.OptionSpecTokenizer.index, joptsimple.OptionSpecTokenizer.specification
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
