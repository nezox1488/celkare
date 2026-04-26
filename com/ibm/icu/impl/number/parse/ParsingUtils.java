package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/ParsingUtils.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ParsingUtils {

    // ========== ПОЛЯ ==========
    public static final int PARSE_FLAG_IGNORE_CASE = 1;
    public static final int PARSE_FLAG_MONETARY_SEPARATORS = 2;
    public static final int PARSE_FLAG_STRICT_SEPARATORS = 4;
    public static final int PARSE_FLAG_STRICT_GROUPING_SIZE = 8;
    public static final int PARSE_FLAG_INTEGER_ONLY = 16;
    public static final int PARSE_FLAG_GROUPING_DISABLED = 32;
    public static final int PARSE_FLAG_INCLUDE_UNPAIRED_AFFIXES = 128;
    public static final int PARSE_FLAG_USE_FULL_AFFIXES = 256;
    public static final int PARSE_FLAG_EXACT_AFFIX = 512;
    public static final int PARSE_FLAG_PLUS_SIGN_ALLOWED = 1024;
    public static final int PARSE_FLAG_FORCE_BIG_DECIMAL = 4096;
    public static final int PARSE_FLAG_NO_FOREIGN_CURRENCIES = 8192;
    public static final int PARSE_FLAG_ALLOW_INFINITE_RECURSION = 16384;
    public static final int PARSE_FLAG_STRICT_IGNORABLES = 32768;
    public static final int PARSE_FLAG_JAVA_COMPATIBILITY_IGNORABLES = 65536;

    // ========== МЕТОДЫ ==========

    public ParsingUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void putLeadCodePoints(com.ibm.icu.text.UnicodeSet arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.ranges, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.UnicodeSet.add
        // Доступ к полям: com.ibm.icu.text.UnicodeSet$EntryRange.codepoint, com.ibm.icu.text.UnicodeSet$EntryRange.codepointEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void putLeadCodePoint(java.lang.String arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.String.isEmpty, java.lang.String.codePointAt, com.ibm.icu.text.UnicodeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean safeContains(com.ibm.icu.text.UnicodeSet arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.text.UnicodeSet.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
