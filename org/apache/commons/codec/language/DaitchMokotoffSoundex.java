package org.apache.commons.codec.language;

// Декомпилировано с демаппингом из: org/apache/commons/codec/language/DaitchMokotoffSoundex.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DaitchMokotoffSoundex implements org.apache.commons.codec.StringEncoder {

    // ========== ПОЛЯ ==========
    private static final java.lang.String COMMENT = "//";
    private static final java.lang.String DOUBLE_QUOTE = """;
    private static final java.lang.String MULTILINE_COMMENT_END = "*/";
    private static final java.lang.String MULTILINE_COMMENT_START = "/*";
    private static final java.lang.String RESOURCE_FILE = "org/apache/commons/codec/language/dmrules.txt";
    private static final int MAX_LENGTH = 6;
    private static final java.util.Map RULES;
    private static final java.util.Map FOLDINGS;
    private final boolean folding;

    // ========== МЕТОДЫ ==========

    private static void parseRules(java.util.Scanner arg0, java.lang.String arg1, java.util.Map arg2, java.util.Map arg3) {
        // Байткод инструкций: 244
        // Строковые константы: "*/", "/*", "//" и еще 13
        // Вызовы методов: java.util.Scanner.hasNextLine, java.util.Scanner.nextLine, java.lang.String.endsWith, java.lang.String.startsWith, java.lang.String.indexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String stripQuotes(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Строковые константы: """, """
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.substring, java.lang.String.endsWith, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public DaitchMokotoffSoundex() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.language.DaitchMokotoffSoundex.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DaitchMokotoffSoundex(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.codec.language.DaitchMokotoffSoundex.folding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String cleanup(java.lang.String arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.toCharArray, java.lang.Character.isWhitespace, java.lang.Character.toLowerCase, java.lang.Character.valueOf и другие...
        // Доступ к полям: org.apache.commons.codec.language.DaitchMokotoffSoundex.folding, org.apache.commons.codec.language.DaitchMokotoffSoundex.FOLDINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object encode(java.lang.Object arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 14
        // Строковые константы: "Parameter supplied to DaitchMo..."
        // Вызовы методов: org.apache.commons.codec.EncoderException.<init>, org.apache.commons.codec.language.DaitchMokotoffSoundex.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encode(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.codec.language.DaitchMokotoffSoundex.soundex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String soundex(java.lang.String arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: org.apache.commons.codec.language.DaitchMokotoffSoundex.soundex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String[] soundex(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 230
        // Вызовы методов: org.apache.commons.codec.language.DaitchMokotoffSoundex.cleanup, java.util.LinkedHashSet.<init>, org.apache.commons.codec.language.DaitchMokotoffSoundex$Branch.<init>, java.util.Set.add, java.lang.String.length и другие...
        // Доступ к полям: org.apache.commons.codec.language.DaitchMokotoffSoundex.RULES, java.util.Collections.EMPTY_LIST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
