package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/UTF16.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class UTF16 {

    // ========== ПОЛЯ ==========
    public static final int SINGLE_CHAR_BOUNDARY = 1;
    public static final int LEAD_SURROGATE_BOUNDARY = 2;
    public static final int TRAIL_SURROGATE_BOUNDARY = 5;
    public static final int CODEPOINT_MIN_VALUE = 0;
    public static final int CODEPOINT_MAX_VALUE = 1114111;
    public static final int SUPPLEMENTARY_MIN_VALUE = 65536;
    public static final int LEAD_SURROGATE_MIN_VALUE = 55296;
    public static final int TRAIL_SURROGATE_MIN_VALUE = 56320;
    public static final int LEAD_SURROGATE_MAX_VALUE = 56319;
    public static final int TRAIL_SURROGATE_MAX_VALUE = 57343;
    public static final int SURROGATE_MIN_VALUE = 55296;
    public static final int SURROGATE_MAX_VALUE = 57343;
    private static final int LEAD_SURROGATE_BITMASK = -1024;
    private static final int TRAIL_SURROGATE_BITMASK = -1024;
    private static final int SURROGATE_BITMASK = -2048;
    private static final int LEAD_SURROGATE_BITS = 55296;
    private static final int TRAIL_SURROGATE_BITS = 56320;
    private static final int SURROGATE_BITS = 55296;
    private static final int LEAD_SURROGATE_SHIFT_ = 10;
    private static final int TRAIL_SURROGATE_MASK_ = 1023;
    private static final int LEAD_SURROGATE_OFFSET_ = 55232;

    // ========== МЕТОДЫ ==========

    private UTF16() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int charAt(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 15
        // Числовые константы: 55296
        // Вызовы методов: java.lang.String.charAt, com.ibm.icu.text.UTF16._charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int _charAt(java.lang.String arg0, int arg1, char arg2) {
        // Байткод инструкций: 51
        // Числовые константы: 57343, 56319, 56320, 57343, 55296 и еще 1
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.Character.toCodePoint и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int charAt(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 15
        // Числовые константы: 55296
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.text.UTF16._charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int _charAt(java.lang.CharSequence arg0, int arg1, char arg2) {
        // Байткод инструкций: 51
        // Числовые константы: 57343, 56319, 56320, 57343, 55296 и еще 1
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, java.lang.Character.toCodePoint и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int charAt(java.lang.StringBuffer arg0, int arg1) {
        // Байткод инструкций: 62
        // Числовые константы: 56319
        // Вызовы методов: java.lang.StringBuffer.length, java.lang.StringIndexOutOfBoundsException.<init>, java.lang.StringBuffer.charAt, com.ibm.icu.text.UTF16.isSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int charAt(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 72
        // Числовые константы: 56319
        // Вызовы методов: java.lang.ArrayIndexOutOfBoundsException.<init>, com.ibm.icu.text.UTF16.isSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate, java.lang.Character.toCodePoint, com.ibm.icu.text.UTF16.isLeadSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int charAt(com.ibm.icu.text.Replaceable arg0, int arg1) {
        // Байткод инструкций: 62
        // Числовые константы: 56319
        // Вызовы методов: com.ibm.icu.text.Replaceable.length, java.lang.StringIndexOutOfBoundsException.<init>, com.ibm.icu.text.Replaceable.charAt, com.ibm.icu.text.UTF16.isSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getCharCount(int arg0) {
        // Байткод инструкций: 8
        // Числовые константы: 65536
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int bounds(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.String.charAt, com.ibm.icu.text.UTF16.isSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate, java.lang.String.length, com.ibm.icu.text.UTF16.isTrailSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int bounds(java.lang.StringBuffer arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.StringBuffer.charAt, com.ibm.icu.text.UTF16.isSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate, java.lang.StringBuffer.length, com.ibm.icu.text.UTF16.isTrailSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int bounds(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.ArrayIndexOutOfBoundsException.<init>, com.ibm.icu.text.UTF16.isSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isSurrogate(char arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 55296
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isTrailSurrogate(char arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 56320
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isLeadSurrogate(char arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 55296
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static char getLeadSurrogate(int arg0) {
        // Байткод инструкций: 13
        // Числовые константы: 65536, 55232
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static char getTrailSurrogate(int arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 65536, 56320
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static java.lang.String valueOf(int arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Illegal codepoint"
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.UTF16.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String valueOf(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.UTF16.bounds, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String valueOf(java.lang.StringBuffer arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.UTF16.bounds, java.lang.StringBuffer.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String valueOf(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.text.UTF16.bounds, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int findOffsetFromCodePoint(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.String.length, java.lang.StringIndexOutOfBoundsException.<init>, java.lang.String.charAt, com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int findOffsetFromCodePoint(java.lang.StringBuffer arg0, int arg1) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.StringBuffer.length, java.lang.StringIndexOutOfBoundsException.<init>, java.lang.StringBuffer.charAt, com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int findOffsetFromCodePoint(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 57
        // Вызовы методов: java.lang.ArrayIndexOutOfBoundsException.<init>, com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int findCodePointOffset(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.String.length, java.lang.StringIndexOutOfBoundsException.<init>, java.lang.String.charAt, com.ibm.icu.text.UTF16.isTrailSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int findCodePointOffset(java.lang.StringBuffer arg0, int arg1) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.StringBuffer.length, java.lang.StringIndexOutOfBoundsException.<init>, java.lang.StringBuffer.charAt, com.ibm.icu.text.UTF16.isTrailSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int findCodePointOffset(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 61
        // Вызовы методов: java.lang.StringIndexOutOfBoundsException.<init>, com.ibm.icu.text.UTF16.isTrailSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.StringBuffer append(java.lang.StringBuffer arg0, int arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "Illegal codepoint: "
        // Числовые константы: 1114111, 65536
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toHexString, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer appendCodePoint(java.lang.StringBuffer arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.UTF16.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int append(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 38
        // Строковые константы: "Illegal codepoint"
        // Числовые константы: 1114111, 65536
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.UTF16.getLeadSurrogate, com.ibm.icu.text.UTF16.getTrailSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int countCodePoint(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.UTF16.findCodePointOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int countCodePoint(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.StringBuffer.length, com.ibm.icu.text.UTF16.findCodePointOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int countCodePoint(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.UTF16.findCodePointOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void setCharAt(java.lang.StringBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.StringBuffer.charAt, com.ibm.icu.text.UTF16.isSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate, java.lang.StringBuffer.length, com.ibm.icu.text.UTF16.isTrailSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int setCharAt(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 126
        // Вызовы методов: java.lang.ArrayIndexOutOfBoundsException.<init>, com.ibm.icu.text.UTF16.isSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate, com.ibm.icu.text.UTF16.valueOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int moveCodePointOffset(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 115
        // Вызовы методов: java.lang.String.length, java.lang.StringIndexOutOfBoundsException.<init>, java.lang.String.charAt, com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int moveCodePointOffset(java.lang.StringBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 115
        // Вызовы методов: java.lang.StringBuffer.length, java.lang.StringIndexOutOfBoundsException.<init>, java.lang.StringBuffer.charAt, com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int moveCodePointOffset(char[] arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 145
        // Вызовы методов: java.lang.StringIndexOutOfBoundsException.<init>, com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.StringBuffer insert(java.lang.StringBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.UTF16.valueOf, java.lang.StringBuffer.length, com.ibm.icu.text.UTF16.bounds, java.lang.StringBuffer.insert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int insert(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 64
        // Вызовы методов: com.ibm.icu.text.UTF16.valueOf, com.ibm.icu.text.UTF16.bounds, java.lang.String.length, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.StringBuffer delete(java.lang.StringBuffer arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.text.UTF16.bounds, java.lang.StringBuffer.delete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int delete(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.text.UTF16.bounds, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOf(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 90
        // Строковые константы: "Argument char32 is not a valid..."
        // Числовые константы: 1114111, 55296, 57343, 65536, 65536
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.String.indexOf, com.ibm.icu.text.UTF16.isLeadSurrogate, java.lang.String.length, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOf(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.UTF16.isTrailSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate, java.lang.String.indexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOf(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 93
        // Строковые константы: "Argument char32 is not a valid..."
        // Числовые константы: 1114111, 55296, 57343, 65536, 65536
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.String.indexOf, com.ibm.icu.text.UTF16.isLeadSurrogate, java.lang.String.length, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOf(java.lang.String arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.UTF16.isTrailSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate, java.lang.String.indexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int lastIndexOf(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 90
        // Строковые константы: "Argument char32 is not a valid..."
        // Числовые константы: 1114111, 55296, 57343, 65536, 65536
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.String.lastIndexOf, com.ibm.icu.text.UTF16.isLeadSurrogate, java.lang.String.length, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int lastIndexOf(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.UTF16.isTrailSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate, java.lang.String.lastIndexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int lastIndexOf(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 93
        // Строковые константы: "Argument char32 is not a valid..."
        // Числовые константы: 1114111, 55296, 57343, 65536, 65536
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.String.lastIndexOf, com.ibm.icu.text.UTF16.isLeadSurrogate, java.lang.String.length, java.lang.String.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int lastIndexOf(java.lang.String arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 80
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.UTF16.isTrailSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate, java.lang.String.lastIndexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String replace(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 90
        // Строковые константы: "Argument oldChar32 is not a va...", "Argument newChar32 is not a va..."
        // Числовые константы: 1114111, 1114111, 65536
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.UTF16.indexOf, com.ibm.icu.text.UTF16.toString, java.lang.String.length, java.lang.StringBuffer.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String replace(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 59
        // Вызовы методов: com.ibm.icu.text.UTF16.indexOf, java.lang.String.length, java.lang.StringBuffer.<init>, java.lang.StringBuffer.replace, java.lang.StringBuffer.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuffer reverse(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.StringBuffer.length, java.lang.StringBuffer.<init>, java.lang.StringBuffer.charAt, com.ibm.icu.text.UTF16.isTrailSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean hasMoreCodePointsThan(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean hasMoreCodePointsThan(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 79
        // Строковые константы: "Start and limit indexes should..."
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>, com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean hasMoreCodePointsThan(java.lang.StringBuffer arg0, int arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.StringBuffer.length, java.lang.StringBuffer.charAt, com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String newString(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 114
        // Числовые константы: 1114111, 65536, 55232, 56320
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.Math.ceil, java.lang.System.arraycopy, java.lang.String.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getSingleCodePoint(java.lang.CharSequence arg0) {
        // Байткод инструкций: 37
        // Числовые константы: 65535
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, java.lang.Character.codePointAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compareCodePoint(int arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.CharSequence.length, java.lang.Character.codePointAt, java.lang.Character.charCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.lang.String toString(int arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 65536
        // Вызовы методов: java.lang.String.valueOf, java.lang.StringBuilder.<init>, com.ibm.icu.text.UTF16.getLeadSurrogate, java.lang.StringBuilder.append, com.ibm.icu.text.UTF16.getTrailSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
