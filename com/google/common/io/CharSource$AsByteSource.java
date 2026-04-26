package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/CharSource$AsByteSource.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharSource$AsByteSource extends com.google.common.io.ByteSource {

    // ========== ПОЛЯ ==========
    final java.nio.charset.Charset charset;
    final com.google.common.io.CharSource this$0;

    // ========== МЕТОДЫ ==========

    CharSource$AsByteSource(com.google.common.io.CharSource arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.io.ByteSource.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.io.CharSource$AsByteSource.this$0, com.google.common.io.CharSource$AsByteSource.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.io.CharSource asCharSource(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.charset.Charset.equals, com.google.common.io.ByteSource.asCharSource
        // Доступ к полям: com.google.common.io.CharSource$AsByteSource.charset, com.google.common.io.CharSource$AsByteSource.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.InputStream openStream() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.io.CharSource.openStream, com.google.common.io.ReaderInputStream.<init>
        // Доступ к полям: com.google.common.io.CharSource$AsByteSource.this$0, com.google.common.io.CharSource$AsByteSource.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Строковые константы: ".asByteSource(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.io.CharSource$AsByteSource.this$0, com.google.common.io.CharSource$AsByteSource.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
