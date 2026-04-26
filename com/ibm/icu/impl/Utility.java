package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/Utility.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Utility {

    // ========== ПОЛЯ ==========
    private static final char APOSTROPHE = 39;
    private static final char BACKSLASH = 92;
    private static final int MAGIC_UNSIGNED = -2147483648;
    private static final char ESCAPE = 42405;
    static final byte ESCAPE_BYTE = -91;
    public static java.lang.String LINE_SEPARATOR;
    static final char[] HEX_DIGIT;
    private static final char[] UNESCAPE_MAP;
    static final char[] DIGITS;

    // ========== МЕТОДЫ ==========

    public Utility() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final boolean arrayEquals(java.lang.Object[] arg0, java.lang.Object arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.impl.Utility.arrayRegionMatches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean arrayEquals(int[] arg0, java.lang.Object arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.impl.Utility.arrayRegionMatches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean arrayEquals(double[] arg0, java.lang.Object arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.impl.Utility.arrayRegionMatches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean arrayEquals(byte[] arg0, java.lang.Object arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.impl.Utility.arrayRegionMatches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean arrayEquals(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: com.ibm.icu.impl.Utility.arrayEquals, java.lang.Object.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean arrayRegionMatches(java.lang.Object[] arg0, int arg1, java.lang.Object[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.impl.Utility.arrayEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean arrayRegionMatches(char[] arg0, int arg1, char[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 31
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean arrayRegionMatches(int[] arg0, int arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 31
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean arrayRegionMatches(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean arrayRegionMatches(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 31
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final boolean sameObjects(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int checkCompare(java.lang.Comparable arg0, java.lang.Comparable arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Comparable.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int checkHash(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final java.lang.String arrayToRLEString(int[] arg0) {
        // Байткод инструкций: 53
        // Числовые константы: 65535
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.Utility.appendInt, com.ibm.icu.impl.Utility.encodeRun, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.String arrayToRLEString(short[] arg0) {
        // Байткод инструкций: 63
        // Числовые константы: 65535
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.encodeRun, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.String arrayToRLEString(char[] arg0) {
        // Байткод инструкций: 65
        // Числовые константы: 65535
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.encodeRun, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.String arrayToRLEString(byte[] arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.encodeRun, com.ibm.icu.impl.Utility.appendEncodedByte, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final void encodeRun(java.lang.Appendable arg0, int arg1, int arg2) {
        // Байткод инструкций: 50
        // Числовые константы: 42405, 42405, 42405, 42405, 42405
        // Вызовы методов: com.ibm.icu.impl.Utility.appendInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final void appendInt(java.lang.Appendable arg0, int arg1) {
        // Байткод инструкций: 26
        // Числовые константы: 65535
        // Вызовы методов: java.lang.Appendable.append, com.ibm.icu.impl.IllegalIcuArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final void encodeRun(java.lang.Appendable arg0, short arg1, int arg2) {
        // Байткод инструкций: 71
        // Числовые константы: 42405, 42405, 42405, 42405, 42405 и еще 1
        // Вызовы методов: java.lang.Appendable.append, com.ibm.icu.impl.IllegalIcuArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final void encodeRun(java.lang.Appendable arg0, byte arg1, int arg2, byte[] arg3) {
        // Байткод инструкций: 59
        // Вызовы методов: com.ibm.icu.impl.Utility.appendEncodedByte и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final void appendEncodedByte(java.lang.Appendable arg0, byte arg1, byte[] arg2) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Appendable.append, com.ibm.icu.impl.IllegalIcuArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final int[] RLEStringToIntArray(java.lang.String arg0) {
        // Байткод инструкций: 92
        // Строковые константы: "Bad run-length encoded int arr..."
        // Числовые константы: 42405, 42405
        // Вызовы методов: com.ibm.icu.impl.Utility.getInt, java.lang.String.length, java.lang.IllegalStateException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static final int getInt(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final short[] RLEStringToShortArray(java.lang.String arg0) {
        // Байткод инструкций: 90
        // Строковые константы: "Bad run-length encoded short a..."
        // Числовые константы: 42405, 42405
        // Вызовы методов: java.lang.String.charAt, java.lang.String.length, java.lang.IllegalStateException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final char[] RLEStringToCharArray(java.lang.String arg0) {
        // Байткод инструкций: 87
        // Строковые константы: "Bad run-length encoded short a..."
        // Числовые константы: 42405, 42405
        // Вызовы методов: java.lang.String.charAt, java.lang.String.length, java.lang.IllegalStateException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final byte[] RLEStringToByteArray(java.lang.String arg0) {
        // Байткод инструкций: 131
        // Строковые константы: "Bad run-length encoded byte ar...", "Excess data in RLE byte array ..."
        // Вызовы методов: java.lang.String.charAt, java.lang.IllegalStateException.<init>, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.String formatForSource(java.lang.String arg0) {
        // Байткод инструкций: 179
        // Строковые константы: "        "", "\n", "\t" и еще 2
        // Числовые константы: 61440
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.StringBuilder.append, java.lang.String.charAt, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.Utility.LINE_SEPARATOR, com.ibm.icu.impl.Utility.HEX_DIGIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.String format1ForSource(java.lang.String arg0) {
        // Байткод инструкций: 152
        // Строковые константы: """, "\n", "\t" и еще 2
        // Числовые константы: 61440
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.Utility.HEX_DIGIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.String escape(java.lang.String arg0) {
        // Байткод инструкций: 80
        // Строковые константы: "\\", "\u", "\U"
        // Числовые константы: 65535
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.Character.codePointAt, com.ibm.icu.text.UTF16.getCharCount, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int unescapeAt(java.lang.String arg0, int[] arg1) {
        // Байткод инструкций: 275
        // Числовые константы: 1114112
        // Вызовы методов: java.lang.String.length, java.lang.Character.codePointAt, com.ibm.icu.text.UTF16.getCharCount, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.lang.UCharacter.digit и другие...
        // Доступ к полям: com.ibm.icu.impl.Utility.UNESCAPE_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String unescape(java.lang.String arg0) {
        // Байткод инструкций: 75
        // Строковые константы: "Invalid escape sequence "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.Utility.unescapeAt, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String unescapeLeniently(java.lang.String arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.Utility.unescapeAt, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hex(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.Utility.hex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hex(long arg0, int arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "-8000000000000000", "0000000000000000"
        // Числовые константы: -9223372036854775808
        // Вызовы методов: java.lang.Long.toString, java.lang.String.toUpperCase, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.substring и другие...
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hex(java.lang.CharSequence arg0) {
        // Байткод инструкций: 11
        // Строковые константы: ","
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.Utility.hex, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Appendable hex(java.lang.CharSequence arg0, int arg1, java.lang.CharSequence arg2, boolean arg3, java.lang.Appendable arg4) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.CharSequence.length, java.lang.Character.codePointAt, java.lang.Appendable.append, com.ibm.icu.impl.Utility.hex, com.ibm.icu.text.UTF16.getCharCount и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hex(byte[] arg0, int arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.Utility.hex, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hex(java.lang.CharSequence arg0, int arg1, java.lang.CharSequence arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.Utility.hex, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void split(java.lang.String arg0, char arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 53
        // Строковые константы: ""
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String[] split(java.lang.String arg0, char arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.String.length, java.lang.String.charAt, java.lang.String.substring, java.util.ArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int lookup(java.lang.String arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean parseChar(java.lang.String arg0, int[] arg1, char arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.impl.PatternProps.skipWhiteSpace, java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int parsePattern(java.lang.String arg0, int arg1, int arg2, java.lang.String arg3, int[] arg4) {
        // Байткод инструкций: 92
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.PatternProps.isWhiteSpace, com.ibm.icu.impl.PatternProps.skipWhiteSpace, com.ibm.icu.impl.Utility.parseInteger и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int parsePattern(java.lang.String arg0, com.ibm.icu.text.Replaceable arg1, int arg2, int arg3) {
        // Байткод инструкций: 76
        // Вызовы методов: java.lang.String.length, java.lang.Character.codePointAt, com.ibm.icu.text.Replaceable.char32At, com.ibm.icu.impl.PatternProps.isWhiteSpace, com.ibm.icu.text.UTF16.getCharCount и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int parseInteger(java.lang.String arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 78
        // Строковые константы: "0x"
        // Вызовы методов: java.lang.String.regionMatches, java.lang.String.charAt, com.ibm.icu.lang.UCharacter.digit и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String parseUnicodeIdentifier(java.lang.String arg0, int[] arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.Character.codePointAt, java.lang.StringBuilder.length, com.ibm.icu.lang.UCharacter.isUnicodeIdentifierStart и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void recursiveAppendNumber(java.lang.Appendable arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.impl.Utility.recursiveAppendNumber, java.lang.Appendable.append, com.ibm.icu.impl.IllegalIcuArgumentException.<init>
        // Доступ к полям: com.ibm.icu.impl.Utility.DIGITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Appendable appendNumber(java.lang.Appendable arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 48
        // Строковые константы: "Illegal radix ", "-"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.Appendable.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int parseNumber(java.lang.String arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.String.length, java.lang.Character.codePointAt, com.ibm.icu.lang.UCharacter.digit и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isUnprintable(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean escapeUnprintable(java.lang.Appendable arg0, int arg1) {
        // Байткод инструкций: 115
        // Числовые константы: -65536
        // Вызовы методов: com.ibm.icu.impl.Utility.isUnprintable, java.lang.Appendable.append, com.ibm.icu.impl.IllegalIcuArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.Utility.DIGITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int quotedIndexOf(java.lang.String arg0, int arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.String.charAt, java.lang.String.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void appendToRule(java.lang.StringBuffer arg0, int arg1, boolean arg2, boolean arg3, java.lang.StringBuffer arg4) {
        // Байткод инструкций: 212
        // Вызовы методов: com.ibm.icu.impl.Utility.isUnprintable, java.lang.StringBuffer.length, java.lang.StringBuffer.charAt, java.lang.StringBuffer.append, java.lang.StringBuffer.delete и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void appendToRule(java.lang.StringBuffer arg0, java.lang.String arg1, boolean arg2, boolean arg3, java.lang.StringBuffer arg4) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.Utility.appendToRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void appendToRule(java.lang.StringBuffer arg0, com.ibm.icu.text.UnicodeMatcher arg1, boolean arg2, java.lang.StringBuffer arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.UnicodeMatcher.toPattern, com.ibm.icu.impl.Utility.appendToRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final int compareUnsigned(int arg0, int arg1) {
        // Байткод инструкций: 22
        // Числовые константы: -2147483648, -2147483648
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final byte highBit(int arg0) {
        // Байткод инструкций: 74
        // Числовые константы: 65536
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String valueOf(int[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.appendCodePoint, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String repeat(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 31
        // Строковые константы: ""
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] splitString(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "\Q", "\E"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.String.split
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] splitWhitespace(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "\s+"
        // Вызовы методов: java.lang.String.split
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String fromHex(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 12
        // Строковые константы: "\s+"
        // Вызовы методов: java.util.regex.Pattern.compile, com.ibm.icu.impl.Utility.fromHex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String fromHex(java.lang.String arg0, int arg1, java.util.regex.Pattern arg2) {
        // Байткод инструкций: 54
        // Строковые константы: "code point too short: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.regex.Pattern.split, java.lang.String.length, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int addExact(int arg0, int arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "integer overflow"
        // Вызовы методов: java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean charSequenceEquals(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int charSequenceHashCode(java.lang.CharSequence arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.Appendable appendTo(java.lang.CharSequence arg0, java.lang.Appendable arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Appendable.append, com.ibm.icu.util.ICUUncheckedIOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
