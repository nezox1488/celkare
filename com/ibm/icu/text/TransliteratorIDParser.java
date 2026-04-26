package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/TransliteratorIDParser.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TransliteratorIDParser {

    // ========== ПОЛЯ ==========
    private static final char ID_DELIM = 59;
    private static final char TARGET_SEP = 45;
    private static final char VARIANT_SEP = 47;
    private static final char OPEN_REV = 40;
    private static final char CLOSE_REV = 41;
    private static final java.lang.String ANY = "Any";
    private static final int FORWARD = 0;
    private static final int REVERSE = 1;
    private static final java.util.Map SPECIAL_INVERSES;

    // ========== МЕТОДЫ ==========

    TransliteratorIDParser() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.TransliteratorIDParser$SingleID parseFilterID(java.lang.String arg0, int[] arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.text.TransliteratorIDParser.parseFilterID, com.ibm.icu.text.TransliteratorIDParser.specsToID
        // Доступ к полям: com.ibm.icu.text.TransliteratorIDParser$Specs.filter, com.ibm.icu.text.TransliteratorIDParser$SingleID.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.TransliteratorIDParser$SingleID parseSingleID(java.lang.String arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 157
        // Вызовы методов: com.ibm.icu.text.TransliteratorIDParser.parseFilterID, com.ibm.icu.impl.Utility.parseChar, com.ibm.icu.text.TransliteratorIDParser.specsToID, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorIDParser$SingleID.canonID, com.ibm.icu.text.TransliteratorIDParser$Specs.filter, com.ibm.icu.text.TransliteratorIDParser$SingleID.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.UnicodeSet parseGlobalFilter(java.lang.String arg0, int[] arg1, int arg2, int[] arg3, java.lang.StringBuffer arg4) {
        // Байткод инструкций: 180
        // Вызовы методов: com.ibm.icu.impl.Utility.parseChar, com.ibm.icu.impl.PatternProps.skipWhiteSpace, com.ibm.icu.text.UnicodeSet.resemblesPattern, java.text.ParsePosition.<init>, com.ibm.icu.text.UnicodeSet.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean parseCompoundID(java.lang.String arg0, int arg1, java.lang.StringBuffer arg2, java.util.List arg3, com.ibm.icu.text.UnicodeSet[] arg4) {
        // Байткод инструкций: 172
        // Вызовы методов: java.util.List.clear, java.lang.StringBuffer.setLength, com.ibm.icu.text.TransliteratorIDParser.parseGlobalFilter, com.ibm.icu.impl.Utility.parseChar, com.ibm.icu.text.TransliteratorIDParser.parseSingleID и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorIDParser$SingleID.canonID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.List instantiateList(java.util.List arg0) {
        // Байткод инструкций: 68
        // Строковые константы: "Illegal ID ", "Any-Null", "Internal error; cannot instant..."
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorIDParser$SingleID.basicID, com.ibm.icu.text.TransliteratorIDParser$SingleID.canonID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] IDtoSTV(java.lang.String arg0) {
        // Байткод инструкций: 114
        // Строковые константы: "Any", "", ""
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.length, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String STVtoID(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "Any"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.length, java.lang.StringBuilder.append, java.lang.String.length, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void registerSpecialInverse(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.util.CaseInsensitiveString.<init>, java.util.Map.put, java.lang.String.equalsIgnoreCase
        // Доступ к полям: com.ibm.icu.text.TransliteratorIDParser.SPECIAL_INVERSES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.ibm.icu.text.TransliteratorIDParser$Specs parseFilterID(java.lang.String arg0, int[] arg1, boolean arg2) {
        // Байткод инструкций: 183
        // Строковые константы: "Any", "Any"
        // Вызовы методов: com.ibm.icu.impl.PatternProps.skipWhiteSpace, java.lang.String.length, com.ibm.icu.text.UnicodeSet.resemblesPattern, java.text.ParsePosition.<init>, com.ibm.icu.text.UnicodeSet.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.TransliteratorIDParser$SingleID specsToID(com.ibm.icu.text.TransliteratorIDParser$Specs arg0, int arg1) {
        // Байткод инструкций: 96
        // Строковые константы: "", "", ""
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.StringBuilder.insert, com.ibm.icu.text.TransliteratorIDParser$SingleID.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorIDParser$Specs.sawSource, com.ibm.icu.text.TransliteratorIDParser$Specs.source, com.ibm.icu.text.TransliteratorIDParser$Specs.target, com.ibm.icu.text.TransliteratorIDParser$Specs.variant, com.ibm.icu.text.TransliteratorIDParser$Specs.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.TransliteratorIDParser$SingleID specsToSpecialInverse(com.ibm.icu.text.TransliteratorIDParser$Specs arg0) {
        // Байткод инструкций: 88
        // Строковые константы: "Any", "Any", "Any-"
        // Вызовы методов: java.lang.String.equalsIgnoreCase, com.ibm.icu.util.CaseInsensitiveString.<init>, java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorIDParser$Specs.source, com.ibm.icu.text.TransliteratorIDParser.SPECIAL_INVERSES, com.ibm.icu.text.TransliteratorIDParser$Specs.target, com.ibm.icu.text.TransliteratorIDParser$Specs.filter, com.ibm.icu.text.TransliteratorIDParser$Specs.sawSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
