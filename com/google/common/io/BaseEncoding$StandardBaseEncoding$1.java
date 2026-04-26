package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/BaseEncoding$StandardBaseEncoding$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class BaseEncoding$StandardBaseEncoding$1 extends java.io.OutputStream {

    // ========== ПОЛЯ ==========
    int bitBuffer;
    int bitBufferLength;
    int writtenChars;
    final java.io.Writer val$out;
    final com.google.common.io.BaseEncoding$StandardBaseEncoding this$0;

    // ========== МЕТОДЫ ==========

    BaseEncoding$StandardBaseEncoding$1(com.google.common.io.BaseEncoding$StandardBaseEncoding arg0, java.io.Writer arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.OutputStream.<init>
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding$1.this$0, com.google.common.io.BaseEncoding$StandardBaseEncoding$1.val$out, com.google.common.io.BaseEncoding$StandardBaseEncoding$1.bitBuffer, com.google.common.io.BaseEncoding$StandardBaseEncoding$1.bitBufferLength, com.google.common.io.BaseEncoding$StandardBaseEncoding$1.writtenChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 70
        // Вызовы методов: com.google.common.io.BaseEncoding$Alphabet.encode, java.io.Writer.write и другие...
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding$1.bitBuffer, com.google.common.io.BaseEncoding$StandardBaseEncoding$1.bitBufferLength, com.google.common.io.BaseEncoding$StandardBaseEncoding$1.this$0, com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$Alphabet.bitsPerChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.Writer.flush
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding$1.val$out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 65
        // Вызовы методов: com.google.common.io.BaseEncoding$Alphabet.encode, java.io.Writer.write, java.lang.Character.charValue, java.io.Writer.close и другие...
        // Доступ к полям: com.google.common.io.BaseEncoding$StandardBaseEncoding$1.bitBufferLength, com.google.common.io.BaseEncoding$StandardBaseEncoding$1.bitBuffer, com.google.common.io.BaseEncoding$StandardBaseEncoding$1.this$0, com.google.common.io.BaseEncoding$StandardBaseEncoding.alphabet, com.google.common.io.BaseEncoding$Alphabet.bitsPerChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
