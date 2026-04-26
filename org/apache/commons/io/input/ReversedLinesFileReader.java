package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/ReversedLinesFileReader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ReversedLinesFileReader implements java.io.Closeable {

    // ========== ПОЛЯ ==========
    private final int blockSize;
    private final java.nio.charset.Charset encoding;
    private final java.io.RandomAccessFile randomAccessFile;
    private final long totalByteLength;
    private final long totalBlockCount;
    private final byte[][] newLineSequences;
    private final int avoidNewlineSplitBufferSize;
    private final int byteDecrement;
    private org.apache.commons.io.input.ReversedLinesFileReader$FilePart currentFilePart;
    private boolean trailingNewlineOfFileSkipped;

    // ========== МЕТОДЫ ==========

    public ReversedLinesFileReader(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.input.ReversedLinesFileReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReversedLinesFileReader(java.io.File arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.input.ReversedLinesFileReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReversedLinesFileReader(java.io.File arg0, int arg1, java.nio.charset.Charset arg2) throws java.io.IOException {
        // Байткод инструкций: 189
        // Строковые константы: "Shift_JIS", "windows-31j", "x-windows-949" и еще 10
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.io.Charsets.toCharset, java.nio.charset.Charset.newEncoder, java.nio.charset.CharsetEncoder.maxBytesPerChar, java.nio.charset.Charset.forName и другие...
        // Доступ к полям: org.apache.commons.io.input.ReversedLinesFileReader.trailingNewlineOfFileSkipped, org.apache.commons.io.input.ReversedLinesFileReader.blockSize, org.apache.commons.io.input.ReversedLinesFileReader.encoding, org.apache.commons.io.input.ReversedLinesFileReader.byteDecrement, org.apache.commons.io.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReversedLinesFileReader(java.io.File arg0, int arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.input.ReversedLinesFileReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String readLine() throws java.io.IOException {
        // Байткод инструкций: 37
        // Строковые константы: ""
        // Вызовы методов: org.apache.commons.io.input.ReversedLinesFileReader$FilePart.access$100, org.apache.commons.io.input.ReversedLinesFileReader$FilePart.access$200, java.lang.String.equals, org.apache.commons.io.input.ReversedLinesFileReader.readLine
        // Доступ к полям: org.apache.commons.io.input.ReversedLinesFileReader.currentFilePart, org.apache.commons.io.input.ReversedLinesFileReader.trailingNewlineOfFileSkipped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.RandomAccessFile.close
        // Доступ к полям: org.apache.commons.io.input.ReversedLinesFileReader.randomAccessFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$300(org.apache.commons.io.input.ReversedLinesFileReader arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.ReversedLinesFileReader.blockSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.io.RandomAccessFile access$400(org.apache.commons.io.input.ReversedLinesFileReader arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.ReversedLinesFileReader.randomAccessFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.nio.charset.Charset access$500(org.apache.commons.io.input.ReversedLinesFileReader arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.ReversedLinesFileReader.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$600(org.apache.commons.io.input.ReversedLinesFileReader arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.ReversedLinesFileReader.avoidNewlineSplitBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$700(org.apache.commons.io.input.ReversedLinesFileReader arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.ReversedLinesFileReader.byteDecrement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte[][] access$800(org.apache.commons.io.input.ReversedLinesFileReader arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.ReversedLinesFileReader.newLineSequences
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
