package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/ByteSink.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ByteSink {

    // ========== МЕТОДЫ ==========

    protected ByteSink() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.io.CharSink asCharSink(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.io.ByteSink$AsCharSink.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.io.OutputStream openStream() throws java.io.IOException;

    public java.io.OutputStream openBufferedStream() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.io.ByteSink.openStream, java.io.BufferedOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.Closer.create, com.google.common.io.ByteSink.openStream, com.google.common.io.Closer.register, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long writeFrom(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.Closer.create, com.google.common.io.ByteSink.openStream, com.google.common.io.Closer.register, com.google.common.io.ByteStreams.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
