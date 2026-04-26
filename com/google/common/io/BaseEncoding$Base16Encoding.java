package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/BaseEncoding$Base16Encoding.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BaseEncoding$Base16Encoding extends com.google.common.io.BaseEncoding$StandardBaseEncoding {

    // ========== ПОЛЯ ==========
    final char[] encoding;

    // ========== МЕТОДЫ ==========

    BaseEncoding$Base16Encoding(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.toCharArray, com.google.common.io.BaseEncoding$Alphabet.<init>, com.google.common.io.BaseEncoding$Base16Encoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private BaseEncoding$Base16Encoding(com.google.common.io.BaseEncoding$Alphabet arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: com.google.common.io.BaseEncoding$StandardBaseEncoding.<init>, com.google.common.io.BaseEncoding$Alphabet.access$000, com.google.common.base.Preconditions.checkArgument, com.google.common.io.BaseEncoding$Alphabet.encode
        // Доступ к полям: com.google.common.io.BaseEncoding$Base16Encoding.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void encodeTo(java.lang.Appendable arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkPositionIndexes, java.lang.Appendable.append
        // Доступ к полям: com.google.common.io.BaseEncoding$Base16Encoding.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int decodeTo(byte[] arg0, java.lang.CharSequence arg1) throws com.google.common.io.BaseEncoding$DecodingException {
        // Байткод инструкций: 61
        // Строковые константы: "Invalid input length "
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.CharSequence.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.google.common.io.BaseEncoding$Base16Encoding.alphabet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.google.common.io.BaseEncoding newInstance(com.google.common.io.BaseEncoding$Alphabet arg0, java.lang.Character arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.BaseEncoding$Base16Encoding.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
