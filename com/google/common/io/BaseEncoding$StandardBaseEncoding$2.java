package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/BaseEncoding$StandardBaseEncoding$2.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class BaseEncoding$StandardBaseEncoding$2 extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    int bitBuffer;
    int bitBufferLength;
    int readChars;
    boolean hitPadding;
    final com.google.common.base.CharMatcher paddingMatcher;
    final java.io.Reader val$reader;
    final com.google.common.io.BaseEncoding$StandardBaseEncoding this$0;

    // ========== МЕТОДЫ ==========

    BaseEncoding$StandardBaseEncoding$2(com.google.common.io.BaseEncoding$StandardBaseEncoding arg0, java.io.Reader arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.io.InputStream.<init>, com.google.common.io.BaseEncoding$StandardBaseEncoding.padding
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding$2.this$0, com.google.common.io.BaseEncoding$StandardBaseEncoding$2.val$reader, com.google.common.io.BaseEncoding$StandardBaseEncoding$2.bitBuffer, com.google.common.io.BaseEncoding$StandardBaseEncoding$2.bitBufferLength, com.google.common.io.BaseEncoding$StandardBaseEncoding$2.readChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 154
        // Строковые константы: "Invalid input length ", "Padding cannot start at index ", "Expected padding character but..." и еще 1
        // Вызовы методов: java.io.Reader.read, com.google.common.io.BaseEncoding$Alphabet.isValidPaddingStartPosition, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding$2.val$reader, com.google.common.io.BaseEncoding$StandardBaseEncoding$2.hitPadding, com.google.common.io.BaseEncoding$StandardBaseEncoding$2.this$0, com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$StandardBaseEncoding$2.readChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.Reader.close
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding$2.val$reader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
