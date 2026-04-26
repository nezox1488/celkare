package joptsimple;

// Декомпилировано с демаппингом из: joptsimple/ParserRules.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class ParserRules {

    // ========== ПОЛЯ ==========
    static final char HYPHEN_CHAR = 45;
    static final java.lang.String HYPHEN;
    static final java.lang.String DOUBLE_HYPHEN = "--";
    static final java.lang.String OPTION_TERMINATOR = "--";
    static final java.lang.String RESERVED_FOR_EXTENSIONS = "W";

    // ========== МЕТОДЫ ==========

    private ParserRules() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isShortOptionToken(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.equals, joptsimple.ParserRules.isLongOptionToken
        // Доступ к полям: joptsimple.ParserRules.HYPHEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isLongOptionToken(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "--"
        // Вызовы методов: java.lang.String.startsWith, joptsimple.ParserRules.isOptionTerminator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isOptionTerminator(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "--"
        // Вызовы методов: java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void ensureLegalOption(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.valueOf, joptsimple.IllegalOptionSpecificationException.<init>, java.lang.String.length, java.lang.String.charAt
        // Доступ к полям: joptsimple.ParserRules.HYPHEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void ensureLegalOptions(java.util.List arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, joptsimple.ParserRules.ensureLegalOption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void ensureLegalOptionCharacter(char arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Character.isLetterOrDigit, joptsimple.ParserRules.isAllowedPunctuation, java.lang.String.valueOf, joptsimple.IllegalOptionSpecificationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isAllowedPunctuation(char arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "?._-"
        // Вызовы методов: java.lang.String.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
