package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/BaseEncoding$Base64Encoding.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BaseEncoding$Base64Encoding extends com.google.common.io.BaseEncoding$StandardBaseEncoding {

    // ========== МЕТОДЫ ==========

    BaseEncoding$Base64Encoding(java.lang.String arg0, java.lang.String arg1, java.lang.Character arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.String.toCharArray, com.google.common.io.BaseEncoding$Alphabet.<init>, com.google.common.io.BaseEncoding$Base64Encoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private BaseEncoding$Base64Encoding(com.google.common.io.BaseEncoding$Alphabet arg0, java.lang.Character arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.io.BaseEncoding$StandardBaseEncoding.<init>, com.google.common.io.BaseEncoding$Alphabet.access$000, com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void encodeTo(java.lang.Appendable arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 103
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkPositionIndexes, com.google.common.io.BaseEncoding$Alphabet.encode, java.lang.Appendable.append, com.google.common.io.BaseEncoding$Base64Encoding.encodeChunkTo и другие...
        // Доступ к полям: com.google.common.io.BaseEncoding$Base64Encoding.alphabet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int decodeTo(byte[] arg0, java.lang.CharSequence arg1) throws com.google.common.io.BaseEncoding$DecodingException {
        // Байткод инструкций: 120
        // Строковые константы: "Invalid input length "
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.BaseEncoding$Base64Encoding.padding, com.google.common.base.CharMatcher.trimTrailingFrom, java.lang.CharSequence.length, com.google.common.io.BaseEncoding$Alphabet.isValidPaddingStartPosition и другие...
        // Доступ к полям: com.google.common.io.BaseEncoding$Base64Encoding.alphabet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.google.common.io.BaseEncoding newInstance(com.google.common.io.BaseEncoding$Alphabet arg0, java.lang.Character arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.BaseEncoding$Base64Encoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
