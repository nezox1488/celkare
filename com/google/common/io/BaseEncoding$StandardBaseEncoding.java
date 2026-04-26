package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/BaseEncoding$StandardBaseEncoding.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class BaseEncoding$StandardBaseEncoding extends com.google.common.io.BaseEncoding {

    // ========== ПОЛЯ ==========
    final com.google.common.io.BaseEncoding$Alphabet alphabet;
    final java.lang.Character paddingChar;
    private transient com.google.common.io.BaseEncoding upperCase;
    private transient com.google.common.io.BaseEncoding lowerCase;

    // ========== МЕТОДЫ ==========

    BaseEncoding$StandardBaseEncoding(java.lang.String arg0, java.lang.String arg1, java.lang.Character arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.String.toCharArray, com.google.common.io.BaseEncoding$Alphabet.<init>, com.google.common.io.BaseEncoding$StandardBaseEncoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    BaseEncoding$StandardBaseEncoding(com.google.common.io.BaseEncoding$Alphabet arg0, java.lang.Character arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "Padding character %s was alrea..."
        // Вызовы методов: com.google.common.io.BaseEncoding.<init>, com.google.common.base.Preconditions.checkNotNull, java.lang.Character.charValue, com.google.common.io.BaseEncoding$Alphabet.matches, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$StandardBaseEncoding.paddingChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.base.CharMatcher padding() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.base.CharMatcher.none, java.lang.Character.charValue, com.google.common.base.CharMatcher.is
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.paddingChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int maxEncodedSize(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.math.IntMath.divide
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$Alphabet.charsPerChunk, com.google.common.io.BaseEncoding$Alphabet.bytesPerChunk, java.math.RoundingMode.CEILING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.io.OutputStream encodingStream(java.io.Writer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.BaseEncoding$StandardBaseEncoding$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void encodeTo(java.lang.Appendable arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkPositionIndexes, java.lang.Math.min, com.google.common.io.BaseEncoding$StandardBaseEncoding.encodeChunkTo
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$Alphabet.bytesPerChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void encodeChunkTo(java.lang.Appendable arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 117
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkPositionIndexes, com.google.common.base.Preconditions.checkArgument, com.google.common.io.BaseEncoding$Alphabet.encode, java.lang.Appendable.append и другие...
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$Alphabet.bytesPerChunk, com.google.common.io.BaseEncoding$Alphabet.bitsPerChar, com.google.common.io.BaseEncoding$Alphabet.mask, com.google.common.io.BaseEncoding$StandardBaseEncoding.paddingChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int maxDecodedSize(int arg0) {
        // Байткод инструкций: 13
        // Числовые константы: 7, 8
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$Alphabet.bitsPerChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean canDecode(java.lang.CharSequence arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.io.BaseEncoding$StandardBaseEncoding.padding, com.google.common.base.CharMatcher.trimTrailingFrom, java.lang.CharSequence.length, com.google.common.io.BaseEncoding$Alphabet.isValidPaddingStartPosition, java.lang.CharSequence.charAt
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int decodeTo(byte[] arg0, java.lang.CharSequence arg1) throws com.google.common.io.BaseEncoding$DecodingException {
        // Байткод инструкций: 126
        // Строковые константы: "Invalid input length "
        // Числовые константы: 255
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.BaseEncoding$StandardBaseEncoding.padding, com.google.common.base.CharMatcher.trimTrailingFrom, java.lang.CharSequence.length, com.google.common.io.BaseEncoding$Alphabet.isValidPaddingStartPosition и другие...
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$Alphabet.charsPerChunk, com.google.common.io.BaseEncoding$Alphabet.bitsPerChar, com.google.common.io.BaseEncoding$Alphabet.bytesPerChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.io.InputStream decodingStream(java.io.Reader arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.BaseEncoding$StandardBaseEncoding$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.io.BaseEncoding omitPadding() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.io.BaseEncoding$StandardBaseEncoding.newInstance
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.paddingChar, com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.io.BaseEncoding withPadChar(char arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Character.charValue, java.lang.Character.valueOf, com.google.common.io.BaseEncoding$StandardBaseEncoding.newInstance
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$Alphabet.bitsPerChar, com.google.common.io.BaseEncoding$StandardBaseEncoding.paddingChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.io.BaseEncoding withSeparator(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "Separator (%s) cannot contain ..."
        // Вызовы методов: com.google.common.io.BaseEncoding$StandardBaseEncoding.padding, com.google.common.base.CharMatcher.or, com.google.common.base.CharMatcher.matchesNoneOf, com.google.common.base.Preconditions.checkArgument, com.google.common.io.BaseEncoding$SeparatedBaseEncoding.<init>
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.io.BaseEncoding upperCase() {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.io.BaseEncoding$Alphabet.upperCase, com.google.common.io.BaseEncoding$StandardBaseEncoding.newInstance
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.upperCase, com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$StandardBaseEncoding.paddingChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.io.BaseEncoding lowerCase() {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.io.BaseEncoding$Alphabet.lowerCase, com.google.common.io.BaseEncoding$StandardBaseEncoding.newInstance
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.lowerCase, com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$StandardBaseEncoding.paddingChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.io.BaseEncoding newInstance(com.google.common.io.BaseEncoding$Alphabet arg0, java.lang.Character arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.BaseEncoding$StandardBaseEncoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 39
        // Строковые константы: "BaseEncoding.", ".omitPadding()", ".withPadChar('" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, com.google.common.io.BaseEncoding$Alphabet.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$Alphabet.bitsPerChar, com.google.common.io.BaseEncoding$StandardBaseEncoding.paddingChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.io.BaseEncoding$Alphabet.equals, com.google.common.base.Objects.equal
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$StandardBaseEncoding.paddingChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.io.BaseEncoding$Alphabet.hashCode, com.google.common.base.Objects.hashCode
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$StandardBaseEncoding.paddingChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
