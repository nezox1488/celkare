package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/BaseEncoding$Alphabet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BaseEncoding$Alphabet extends com.google.common.base.CharMatcher {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final char[] chars;
    final int mask;
    final int bitsPerChar;
    final int charsPerChunk;
    final int bytesPerChunk;
    private final byte[] decodabet;
    private final boolean[] validPadding;

    // ========== МЕТОДЫ ==========

    BaseEncoding$Alphabet(java.lang.String arg0, char[] arg1) {
        // Байткод инструкций: 158
        // Строковые константы: "Illegal alphabet length ", "Illegal alphabet ", "Non-ASCII character: %s" и еще 1
        // Вызовы методов: com.google.common.base.CharMatcher.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.math.IntMath.log2, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.google.common.io.BaseEncoding$Alphabet.name, com.google.common.io.BaseEncoding$Alphabet.chars, java.math.RoundingMode.UNNECESSARY, com.google.common.io.BaseEncoding$Alphabet.bitsPerChar, com.google.common.io.BaseEncoding$Alphabet.charsPerChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    char encode(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.io.BaseEncoding$Alphabet.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    boolean isValidPaddingStartPosition(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.google.common.io.BaseEncoding$Alphabet.validPadding, com.google.common.io.BaseEncoding$Alphabet.charsPerChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean canDecode(char arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: com.google.common.io.BaseEncoding$Alphabet.decodabet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int decode(char arg0) throws com.google.common.io.BaseEncoding$DecodingException {
        // Байткод инструкций: 45
        // Строковые константы: "Unrecognized character: ", "0x"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.base.CharMatcher.invisible, com.google.common.base.CharMatcher.matches, java.lang.Integer.toHexString
        // Доступ к полям: com.google.common.io.BaseEncoding$Alphabet.decodabet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean hasLowerCase() {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.base.Ascii.isLowerCase
        // Доступ к полям: com.google.common.io.BaseEncoding$Alphabet.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean hasUpperCase() {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.base.Ascii.isUpperCase
        // Доступ к полям: com.google.common.io.BaseEncoding$Alphabet.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.common.io.BaseEncoding$Alphabet upperCase() {
        // Байткод инструкций: 54
        // Строковые константы: "Cannot call upperCase() on a m...", ".upperCase()"
        // Вызовы методов: com.google.common.io.BaseEncoding$Alphabet.hasLowerCase, com.google.common.io.BaseEncoding$Alphabet.hasUpperCase, com.google.common.base.Preconditions.checkState, com.google.common.base.Ascii.toUpperCase, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.google.common.io.BaseEncoding$Alphabet.chars, com.google.common.io.BaseEncoding$Alphabet.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.io.BaseEncoding$Alphabet lowerCase() {
        // Байткод инструкций: 54
        // Строковые константы: "Cannot call lowerCase() on a m...", ".lowerCase()"
        // Вызовы методов: com.google.common.io.BaseEncoding$Alphabet.hasUpperCase, com.google.common.io.BaseEncoding$Alphabet.hasLowerCase, com.google.common.base.Preconditions.checkState, com.google.common.base.Ascii.toLowerCase, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.google.common.io.BaseEncoding$Alphabet.chars, com.google.common.io.BaseEncoding$Alphabet.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean matches(char arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.CharMatcher.ascii, com.google.common.base.CharMatcher.matches
        // Доступ к полям: com.google.common.io.BaseEncoding$Alphabet.decodabet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.io.BaseEncoding$Alphabet.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Arrays.equals
        // Доступ к полям: com.google.common.io.BaseEncoding$Alphabet.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Arrays.hashCode
        // Доступ к полям: com.google.common.io.BaseEncoding$Alphabet.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static char[] access$000(com.google.common.io.BaseEncoding$Alphabet arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.io.BaseEncoding$Alphabet.chars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
