package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/WriterOutputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WriterOutputStream extends java.io.OutputStream {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_BUFFER_SIZE = 1024;
    private final java.io.Writer writer;
    private final java.nio.charset.CharsetDecoder decoder;
    private final boolean writeImmediately;
    private final java.nio.ByteBuffer decoderIn;
    private final java.nio.CharBuffer decoderOut;

    // ========== МЕТОДЫ ==========

    public WriterOutputStream(java.io.Writer arg0, java.nio.charset.CharsetDecoder arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.output.WriterOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WriterOutputStream(java.io.Writer arg0, java.nio.charset.CharsetDecoder arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 23
        // Вызовы методов: java.io.OutputStream.<init>, java.nio.ByteBuffer.allocate, java.nio.charset.CharsetDecoder.charset, org.apache.commons.io.output.WriterOutputStream.checkIbmJdkWithBrokenUTF16, java.nio.CharBuffer.allocate
        // Доступ к полям: org.apache.commons.io.output.WriterOutputStream.decoderIn, org.apache.commons.io.output.WriterOutputStream.writer, org.apache.commons.io.output.WriterOutputStream.decoder, org.apache.commons.io.output.WriterOutputStream.writeImmediately, org.apache.commons.io.output.WriterOutputStream.decoderOut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WriterOutputStream(java.io.Writer arg0, java.nio.charset.Charset arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 14
        // Строковые константы: "?"
        // Вызовы методов: java.nio.charset.Charset.newDecoder, java.nio.charset.CharsetDecoder.onMalformedInput, java.nio.charset.CharsetDecoder.onUnmappableCharacter, java.nio.charset.CharsetDecoder.replaceWith, org.apache.commons.io.output.WriterOutputStream.<init>
        // Доступ к полям: java.nio.charset.CodingErrorAction.REPLACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WriterOutputStream(java.io.Writer arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.output.WriterOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WriterOutputStream(java.io.Writer arg0, java.lang.String arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.charset.Charset.forName, org.apache.commons.io.output.WriterOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WriterOutputStream(java.io.Writer arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.output.WriterOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WriterOutputStream(java.io.Writer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.output.WriterOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: java.nio.ByteBuffer.remaining, java.lang.Math.min, java.nio.ByteBuffer.put, org.apache.commons.io.output.WriterOutputStream.processInput, org.apache.commons.io.output.WriterOutputStream.flushOutput
        // Доступ к полям: org.apache.commons.io.output.WriterOutputStream.decoderIn, org.apache.commons.io.output.WriterOutputStream.writeImmediately
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.output.WriterOutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.io.output.WriterOutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.output.WriterOutputStream.flushOutput, java.io.Writer.flush
        // Доступ к полям: org.apache.commons.io.output.WriterOutputStream.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.io.output.WriterOutputStream.processInput, org.apache.commons.io.output.WriterOutputStream.flushOutput, java.io.Writer.close
        // Доступ к полям: org.apache.commons.io.output.WriterOutputStream.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processInput(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Строковые константы: "Unexpected coder result"
        // Вызовы методов: java.nio.ByteBuffer.flip, java.nio.charset.CharsetDecoder.decode, java.nio.charset.CoderResult.isOverflow, org.apache.commons.io.output.WriterOutputStream.flushOutput, java.nio.charset.CoderResult.isUnderflow
        // Доступ к полям: org.apache.commons.io.output.WriterOutputStream.decoderIn, org.apache.commons.io.output.WriterOutputStream.decoder, org.apache.commons.io.output.WriterOutputStream.decoderOut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void flushOutput() throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: java.nio.CharBuffer.position, java.nio.CharBuffer.array, java.io.Writer.write, java.nio.CharBuffer.rewind
        // Доступ к полям: org.apache.commons.io.output.WriterOutputStream.decoderOut, org.apache.commons.io.output.WriterOutputStream.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkIbmJdkWithBrokenUTF16(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 88
        // Строковые константы: "UTF-16", "v?s", "v?s" и еще 4
        // Вызовы методов: java.nio.charset.Charset.name, java.lang.String.equals, java.lang.String.getBytes, java.nio.charset.Charset.newDecoder, java.nio.ByteBuffer.allocate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
