package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/AffixUtils.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AffixUtils {

    // ========== ПОЛЯ ==========
    private static final int STATE_BASE = 0;
    private static final int STATE_FIRST_QUOTE = 1;
    private static final int STATE_INSIDE_QUOTE = 2;
    private static final int STATE_AFTER_QUOTE = 3;
    private static final int STATE_FIRST_CURR = 4;
    private static final int STATE_SECOND_CURR = 5;
    private static final int STATE_THIRD_CURR = 6;
    private static final int STATE_FOURTH_CURR = 7;
    private static final int STATE_FIFTH_CURR = 8;
    private static final int STATE_OVERFLOW_CURR = 9;
    private static final int TYPE_CODEPOINT = 0;
    public static final int TYPE_MINUS_SIGN = -1;
    public static final int TYPE_PLUS_SIGN = -2;
    public static final int TYPE_PERCENT = -3;
    public static final int TYPE_PERMILLE = -4;
    public static final int TYPE_CURRENCY_SINGLE = -5;
    public static final int TYPE_CURRENCY_DOUBLE = -6;
    public static final int TYPE_CURRENCY_TRIPLE = -7;
    public static final int TYPE_CURRENCY_QUAD = -8;
    public static final int TYPE_CURRENCY_QUINT = -9;
    public static final int TYPE_CURRENCY_OVERFLOW = -15;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public AffixUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int estimateLength(java.lang.CharSequence arg0) {
        // Байткод инструкций: 99
        // Строковые константы: "Unterminated quote: "", """
        // Вызовы методов: java.lang.CharSequence.length, java.lang.Character.codePointAt, java.lang.AssertionError.<init>, java.lang.Character.charCount, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int escape(java.lang.CharSequence arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 90
        // Строковые константы: "''"
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.CharSequence.length, java.lang.Character.codePointAt, java.lang.StringBuilder.append, java.lang.StringBuilder.appendCodePoint и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String escape(java.lang.CharSequence arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.number.AffixUtils.escape, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final com.ibm.icu.text.NumberFormat$Field getFieldForType(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.NumberFormat$Field.SIGN, com.ibm.icu.text.NumberFormat$Field.PERCENT, com.ibm.icu.text.NumberFormat$Field.PERMILLE, com.ibm.icu.text.NumberFormat$Field.CURRENCY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int unescape(java.lang.CharSequence arg0, com.ibm.icu.impl.FormattedStringBuilder arg1, int arg2, com.ibm.icu.impl.number.AffixUtils$SymbolProvider arg3, com.ibm.icu.text.NumberFormat$Field arg4) {
        // Байткод инструкций: 72
        // Числовые константы: 65533
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.AffixUtils.hasNext, com.ibm.icu.impl.number.AffixUtils.nextToken, com.ibm.icu.impl.number.AffixUtils.getTypeOrCp, com.ibm.icu.impl.FormattedStringBuilder.insertCodePoint и другие...
        // Доступ к полям: com.ibm.icu.impl.number.AffixUtils.$assertionsDisabled, com.ibm.icu.text.NumberFormat$Field.CURRENCY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int unescapedCount(java.lang.CharSequence arg0, boolean arg1, com.ibm.icu.impl.number.AffixUtils$SymbolProvider arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: com.ibm.icu.impl.number.AffixUtils.hasNext, com.ibm.icu.impl.number.AffixUtils.nextToken, com.ibm.icu.impl.number.AffixUtils.getTypeOrCp, com.ibm.icu.impl.number.AffixUtils$SymbolProvider.getSymbol, java.lang.CharSequence.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean containsType(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.number.AffixUtils.hasNext, com.ibm.icu.impl.number.AffixUtils.nextToken, com.ibm.icu.impl.number.AffixUtils.getTypeOrCp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean hasCurrencySymbols(java.lang.CharSequence arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.number.AffixUtils.hasNext, com.ibm.icu.impl.number.AffixUtils.nextToken, com.ibm.icu.impl.number.AffixUtils.getTypeOrCp, com.ibm.icu.impl.number.AffixUtils.getFieldForType
        // Доступ к полям: com.ibm.icu.text.NumberFormat$Field.CURRENCY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String replaceType(java.lang.CharSequence arg0, int arg1, char arg2) {
        // Байткод инструкций: 44
        // Строковые константы: ""
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.toString, java.lang.String.toCharArray, com.ibm.icu.impl.number.AffixUtils.hasNext, com.ibm.icu.impl.number.AffixUtils.nextToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean containsOnlySymbolsAndIgnorables(java.lang.CharSequence arg0, com.ibm.icu.text.UnicodeSet arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.impl.number.AffixUtils.hasNext, com.ibm.icu.impl.number.AffixUtils.nextToken, com.ibm.icu.impl.number.AffixUtils.getTypeOrCp, com.ibm.icu.text.UnicodeSet.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void iterateWithConsumer(java.lang.CharSequence arg0, com.ibm.icu.impl.number.AffixUtils$TokenConsumer arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.AffixUtils.hasNext, com.ibm.icu.impl.number.AffixUtils.nextToken, com.ibm.icu.impl.number.AffixUtils.getTypeOrCp, com.ibm.icu.impl.number.AffixUtils$TokenConsumer.consumeToken
        // Доступ к полям: com.ibm.icu.impl.number.AffixUtils.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long nextToken(long arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 325
        // Строковые константы: "Unterminated quote in pattern ...", """
        // Числовые константы: -1, -1
        // Вызовы методов: com.ibm.icu.impl.number.AffixUtils.getOffset, com.ibm.icu.impl.number.AffixUtils.getState, java.lang.CharSequence.length, java.lang.Character.codePointAt, java.lang.Character.charCount и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static boolean hasNext(long arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.AffixUtils.getState, com.ibm.icu.impl.number.AffixUtils.getOffset, java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // Доступ к полям: com.ibm.icu.impl.number.AffixUtils.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int getTypeOrCp(long arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.AffixUtils.getType, com.ibm.icu.impl.number.AffixUtils.getCodePoint
        // Доступ к полям: com.ibm.icu.impl.number.AffixUtils.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static long makeTag(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.AffixUtils.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static int getOffset(long arg0) {
        // Байткод инструкций: 5
        // Числовые константы: -1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getType(long arg0) {
        // Байткод инструкций: 7
        // Числовые константы: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getState(long arg0) {
        // Байткод инструкций: 7
        // Числовые константы: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getCodePoint(long arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
