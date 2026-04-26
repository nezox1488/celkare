package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Ascii.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Ascii {

    // ========== ПОЛЯ ==========
    public static final byte NUL = 0;
    public static final byte SOH = 1;
    public static final byte STX = 2;
    public static final byte ETX = 3;
    public static final byte EOT = 4;
    public static final byte ENQ = 5;
    public static final byte ACK = 6;
    public static final byte BEL = 7;
    public static final byte BS = 8;
    public static final byte HT = 9;
    public static final byte LF = 10;
    public static final byte NL = 10;
    public static final byte VT = 11;
    public static final byte FF = 12;
    public static final byte CR = 13;
    public static final byte SO = 14;
    public static final byte SI = 15;
    public static final byte DLE = 16;
    public static final byte DC1 = 17;
    public static final byte XON = 17;
    public static final byte DC2 = 18;
    public static final byte DC3 = 19;
    public static final byte XOFF = 19;
    public static final byte DC4 = 20;
    public static final byte NAK = 21;
    public static final byte SYN = 22;
    public static final byte ETB = 23;
    public static final byte CAN = 24;
    public static final byte EM = 25;
    public static final byte SUB = 26;
    public static final byte ESC = 27;
    public static final byte FS = 28;
    public static final byte GS = 29;
    public static final byte RS = 30;
    public static final byte US = 31;
    public static final byte SP = 32;
    public static final byte SPACE = 32;
    public static final byte DEL = 127;
    public static final char MIN = 0;
    public static final char MAX = 127;

    // ========== МЕТОДЫ ==========

    private Ascii() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String toLowerCase(java.lang.String arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.google.common.base.Ascii.isUpperCase, java.lang.String.toCharArray, java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toLowerCase(java.lang.CharSequence arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.google.common.base.Ascii.toLowerCase, java.lang.CharSequence.length, java.lang.CharSequence.charAt, java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char toLowerCase(char arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Ascii.isUpperCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static java.lang.String toUpperCase(java.lang.String arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.google.common.base.Ascii.isLowerCase, java.lang.String.toCharArray, java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toUpperCase(java.lang.CharSequence arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.google.common.base.Ascii.toUpperCase, java.lang.CharSequence.length, java.lang.CharSequence.charAt, java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char toUpperCase(char arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.Ascii.isLowerCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public static boolean isLowerCase(char arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isUpperCase(char arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String truncate(java.lang.CharSequence arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "maxLength (%s) must be >= leng..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.length, com.google.common.base.Preconditions.checkArgument, java.lang.CharSequence.length, java.lang.CharSequence.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean equalsIgnoreCase(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.google.common.base.Ascii.getAlphaIndex и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int getAlphaIndex(char arg0) {
        // Байткод инструкций: 7
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
