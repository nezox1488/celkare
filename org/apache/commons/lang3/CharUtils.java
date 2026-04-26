package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/CharUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CharUtils {

    // ========== ПОЛЯ ==========
    private static final java.lang.String[] CHAR_STRING_ARRAY;
    private static final char[] HEX_DIGITS;
    public static final char LF = 10;
    public static final char CR = 13;

    // ========== МЕТОДЫ ==========

    public CharUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Character toCharacterObject(char arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Character.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Character toCharacterObject(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.StringUtils.isEmpty, java.lang.String.charAt, java.lang.Character.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char toChar(java.lang.Character arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "The Character must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.Character.charValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static char toChar(java.lang.Character arg0, char arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Character.charValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static char toChar(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "The String must not be empty"
        // Вызовы методов: org.apache.commons.lang3.StringUtils.isEmpty, java.lang.IllegalArgumentException.<init>, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static char toChar(java.lang.String arg0, char arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.lang3.StringUtils.isEmpty, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static int toIntValue(char arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "The character ", " is not in the range '0' - '9'"
        // Вызовы методов: org.apache.commons.lang3.CharUtils.isAsciiNumeric, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int toIntValue(char arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.lang3.CharUtils.isAsciiNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int toIntValue(java.lang.Character arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "The character must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.Character.charValue, org.apache.commons.lang3.CharUtils.toIntValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int toIntValue(java.lang.Character arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Character.charValue, org.apache.commons.lang3.CharUtils.toIntValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String toString(char arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.String.<init>
        // Доступ к полям: org.apache.commons.lang3.CharUtils.CHAR_STRING_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.lang.Character arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Character.charValue, org.apache.commons.lang3.CharUtils.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String unicodeEscaped(char arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "\u"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.lang3.CharUtils.HEX_DIGITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String unicodeEscaped(java.lang.Character arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Character.charValue, org.apache.commons.lang3.CharUtils.unicodeEscaped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isAscii(char arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAsciiPrintable(char arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAsciiControl(char arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAsciiAlpha(char arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.lang3.CharUtils.isAsciiAlphaUpper, org.apache.commons.lang3.CharUtils.isAsciiAlphaLower
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAsciiAlphaUpper(char arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAsciiAlphaLower(char arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAsciiNumeric(char arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAsciiAlphanumeric(char arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.lang3.CharUtils.isAsciiAlpha, org.apache.commons.lang3.CharUtils.isAsciiNumeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int compare(char arg0, char arg1) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
