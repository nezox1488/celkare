package org.apache.commons.codec.language.bm;

// Декомпилировано с демаппингом из: org/apache/commons/codec/language/bm/Rule.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Rule {

    // ========== ПОЛЯ ==========
    public static final org.apache.commons.codec.language.bm.Rule$RPattern ALL_STRINGS_RMATCHER;
    public static final java.lang.String ALL = "ALL";
    private static final java.lang.String DOUBLE_QUOTE = """;
    private static final java.lang.String HASH_INCLUDE = "#include";
    private static final java.util.Map RULES;
    private final org.apache.commons.codec.language.bm.Rule$RPattern lContext;
    private final java.lang.String pattern;
    private final org.apache.commons.codec.language.bm.Rule$PhonemeExpr phoneme;
    private final org.apache.commons.codec.language.bm.Rule$RPattern rContext;

    // ========== МЕТОДЫ ==========

    private static boolean contains(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String createResourceName(org.apache.commons.codec.language.bm.NameType arg0, org.apache.commons.codec.language.bm.RuleType arg1, java.lang.String arg2) {
        // Байткод инструкций: 19
        // Строковые константы: "org/apache/commons/codec/langu..."
        // Вызовы методов: org.apache.commons.codec.language.bm.NameType.getName, org.apache.commons.codec.language.bm.RuleType.getName, java.lang.String.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Scanner createScanner(org.apache.commons.codec.language.bm.NameType arg0, org.apache.commons.codec.language.bm.RuleType arg1, java.lang.String arg2) {
        // Байткод инструкций: 31
        // Строковые константы: "Unable to load resource: ", "UTF-8"
        // Вызовы методов: org.apache.commons.codec.language.bm.Rule.createResourceName, java.lang.Class.getClassLoader, java.lang.ClassLoader.getResourceAsStream, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Scanner createScanner(java.lang.String arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "org/apache/commons/codec/langu...", "Unable to load resource: ", "UTF-8"
        // Вызовы методов: java.lang.String.format, java.lang.Class.getClassLoader, java.lang.ClassLoader.getResourceAsStream, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean endsWith(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.util.List getInstance(org.apache.commons.codec.language.bm.NameType arg0, org.apache.commons.codec.language.bm.RuleType arg1, org.apache.commons.codec.language.bm.Languages$LanguageSet arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.codec.language.bm.Rule.getInstanceMap, java.util.ArrayList.<init>, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getInstance(org.apache.commons.codec.language.bm.NameType arg0, org.apache.commons.codec.language.bm.RuleType arg1, java.lang.String arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.asList, java.util.HashSet.<init>, org.apache.commons.codec.language.bm.Languages$LanguageSet.from, org.apache.commons.codec.language.bm.Rule.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map getInstanceMap(org.apache.commons.codec.language.bm.NameType arg0, org.apache.commons.codec.language.bm.RuleType arg1, org.apache.commons.codec.language.bm.Languages$LanguageSet arg2) {
        // Байткод инструкций: 16
        // Строковые константы: "any"
        // Вызовы методов: org.apache.commons.codec.language.bm.Languages$LanguageSet.isSingleton, org.apache.commons.codec.language.bm.Languages$LanguageSet.getAny, org.apache.commons.codec.language.bm.Rule.getInstanceMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Map getInstanceMap(org.apache.commons.codec.language.bm.NameType arg0, org.apache.commons.codec.language.bm.RuleType arg1, java.lang.String arg2) {
        // Байткод инструкций: 38
        // Строковые константы: "No rules found for %s, %s, %s."
        // Вызовы методов: java.util.Map.get, org.apache.commons.codec.language.bm.NameType.getName, org.apache.commons.codec.language.bm.RuleType.getName, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.codec.language.bm.Rule.RULES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.commons.codec.language.bm.Rule$Phoneme parsePhoneme(java.lang.String arg0) {
        // Байткод инструкций: 53
        // Строковые константы: "[", "]", "Phoneme expression contains a ..." и еще 1
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.endsWith, java.lang.IllegalArgumentException.<init>, java.lang.String.substring, java.lang.String.length и другие...
        // Доступ к полям: org.apache.commons.codec.language.bm.Languages.ANY_LANGUAGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.commons.codec.language.bm.Rule$PhonemeExpr parsePhonemeExpr(java.lang.String arg0) {
        // Байткод инструкций: 78
        // Строковые константы: "(", ")", "Phoneme starts with '(' so mus..." и еще 4
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.endsWith, java.lang.IllegalArgumentException.<init>, java.util.ArrayList.<init>, java.lang.String.length и другие...
        // Доступ к полям: org.apache.commons.codec.language.bm.Languages.ANY_LANGUAGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map parseRules(java.util.Scanner arg0, java.lang.String arg1) {
        // Байткод инструкций: 223
        // Строковые константы: "*/", "/*", "//" и еще 12
        // Вызовы методов: java.util.HashMap.<init>, java.util.Scanner.hasNextLine, java.util.Scanner.nextLine, java.lang.String.endsWith, java.lang.String.startsWith и другие...
        // Доступ к полям: org.apache.commons.codec.language.bm.Rule.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.commons.codec.language.bm.Rule$RPattern pattern(java.lang.String arg0) {
        // Байткод инструкций: 159
        // Строковые константы: "^", "$", "[" и еще 4
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.endsWith, java.lang.String.length, java.lang.String.substring, java.lang.String.contains и другие...
        // Доступ к полям: org.apache.commons.codec.language.bm.Rule.ALL_STRINGS_RMATCHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean startsWith(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String stripQuotes(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Строковые константы: """, """
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.substring, java.lang.String.endsWith, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Rule(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, org.apache.commons.codec.language.bm.Rule$PhonemeExpr arg3) {
        // Байткод инструкций: 31
        // Строковые константы: "$", "^"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.commons.codec.language.bm.Rule.pattern
        // Доступ к полям: org.apache.commons.codec.language.bm.Rule.pattern, org.apache.commons.codec.language.bm.Rule.lContext, org.apache.commons.codec.language.bm.Rule.rContext, org.apache.commons.codec.language.bm.Rule.phoneme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.codec.language.bm.Rule$RPattern getLContext() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.bm.Rule.lContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.bm.Rule.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.codec.language.bm.Rule$PhonemeExpr getPhoneme() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.bm.Rule.phoneme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.codec.language.bm.Rule$RPattern getRContext() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.codec.language.bm.Rule.rContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean patternAndContextMatches(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "Can not match pattern at negat..."
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>, java.lang.String.length, java.lang.CharSequence.length, java.lang.CharSequence.subSequence, java.lang.Object.equals и другие...
        // Доступ к полям: org.apache.commons.codec.language.bm.Rule.pattern, org.apache.commons.codec.language.bm.Rule.rContext, org.apache.commons.codec.language.bm.Rule.lContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$100(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.language.bm.Rule.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$200(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.language.bm.Rule.endsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$300(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.language.bm.Rule.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
