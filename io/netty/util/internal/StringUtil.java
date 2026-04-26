package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/StringUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class StringUtil {

    // ========== ПОЛЯ ==========
    public static final java.lang.String EMPTY_STRING = "";
    public static final java.lang.String NEWLINE;
    public static final char DOUBLE_QUOTE = 34;
    public static final char COMMA = 44;
    public static final char LINE_FEED = 10;
    public static final char CARRIAGE_RETURN = 13;
    public static final char TAB = 9;
    public static final char SPACE = 32;
    private static final java.lang.String[] BYTE2HEX_PAD;
    private static final java.lang.String[] BYTE2HEX_NOPAD;
    private static final int CSV_NUMBER_ESCAPE_CHARACTERS = 7;
    private static final char PACKAGE_SEPARATOR_CHAR = 46;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private StringUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String substringAfter(java.lang.String arg0, char arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean commonSuffixOfLength(java.lang.String arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.String.length, java.lang.String.regionMatches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String byteToHexStringPadded(int arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.util.internal.StringUtil.BYTE2HEX_PAD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Appendable byteToHexStringPadded(java.lang.Appendable arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.StringUtil.byteToHexStringPadded, java.lang.Appendable.append, io.netty.util.internal.PlatformDependent.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toHexStringPadded(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.StringUtil.toHexStringPadded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toHexStringPadded(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.toHexStringPadded, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Appendable toHexStringPadded(java.lang.Appendable arg0, byte[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.internal.StringUtil.toHexStringPadded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Appendable toHexStringPadded(java.lang.Appendable arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.util.internal.StringUtil.byteToHexStringPadded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String byteToHexString(int arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.util.internal.StringUtil.BYTE2HEX_NOPAD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Appendable byteToHexString(java.lang.Appendable arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.internal.StringUtil.byteToHexString, java.lang.Appendable.append, io.netty.util.internal.PlatformDependent.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toHexString(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.internal.StringUtil.toHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toHexString(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.toHexString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Appendable toHexString(java.lang.Appendable arg0, byte[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.internal.StringUtil.toHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Appendable toHexString(java.lang.Appendable arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.util.internal.StringUtil.byteToHexString, io.netty.util.internal.StringUtil.toHexStringPadded и другие...
        // Доступ к полям: io.netty.util.internal.StringUtil.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int decodeHexNibble(char arg0) {
        // Байткод инструкций: 35
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte decodeHexByte(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "invalid hex byte '%s' at index..."
        // Вызовы методов: java.lang.CharSequence.charAt, io.netty.util.internal.StringUtil.decodeHexNibble, java.lang.CharSequence.subSequence, java.lang.Integer.valueOf, java.lang.String.format и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte[] decodeHexDump(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "length: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.util.internal.StringUtil.decodeHexByte и другие...
        // Доступ к полям: io.netty.util.internal.EmptyArrays.EMPTY_BYTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] decodeHexDump(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.internal.StringUtil.decodeHexDump
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String simpleClassName(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "null_object"
        // Вызовы методов: java.lang.Object.getClass, io.netty.util.internal.StringUtil.simpleClassName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String simpleClassName(java.lang.Class arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "clazz"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.Class.getName, java.lang.String.lastIndexOf, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence escapeCsv(java.lang.CharSequence arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.internal.StringUtil.escapeCsv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence escapeCsv(java.lang.CharSequence arg0, boolean arg1) {
        // Байткод инструкций: 230
        // Строковые константы: "value", ""
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.CharSequence.length, io.netty.util.internal.StringUtil.indexOfFirstNonOwsChar, io.netty.util.internal.StringUtil.indexOfLastNonOwsChar, java.lang.CharSequence.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence unescapeCsv(java.lang.CharSequence arg0) {
        // Байткод инструкций: 87
        // Строковые константы: "value"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.CharSequence.length, java.lang.CharSequence.charAt, io.netty.util.internal.StringUtil.isDoubleQuote, io.netty.util.internal.StringUtil.validateCsvFormat и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List unescapeCsvFields(java.lang.CharSequence arg0) {
        // Байткод инструкций: 130
        // Вызовы методов: java.util.ArrayList.<init>, io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.internal.InternalThreadLocalMap.stringBuilder, java.lang.CharSequence.length, java.lang.CharSequence.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void validateCsvFormat(java.lang.CharSequence arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, io.netty.util.internal.StringUtil.newInvalidEscapedCsvFieldException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.IllegalArgumentException newInvalidEscapedCsvFieldException(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "invalid escaped CSV field: ", " index: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int length(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isNullOrEmpty(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.String.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int indexOfNonWhiteSpace(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, java.lang.Character.isWhitespace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isSurrogate(char arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 55296, 57343
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isDoubleQuote(char arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean endsWith(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.CharSequence trimOws(java.lang.CharSequence arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.internal.StringUtil.indexOfFirstNonOwsChar, io.netty.util.internal.StringUtil.indexOfLastNonOwsChar, java.lang.CharSequence.subSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int indexOfFirstNonOwsChar(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.CharSequence.charAt, io.netty.util.internal.StringUtil.isOws
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int indexOfLastNonOwsChar(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.CharSequence.charAt, io.netty.util.internal.StringUtil.isOws
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isOws(char arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
