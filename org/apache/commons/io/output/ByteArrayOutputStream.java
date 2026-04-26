package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/ByteArrayOutputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ByteArrayOutputStream extends java.io.OutputStream {

    // ========== ПОЛЯ ==========
    private static final byte[] EMPTY_BYTE_ARRAY;
    private final java.util.List buffers;
    private int currentBufferIndex;
    private int filledBufferSum;
    private byte[] currentBuffer;
    private int count;
    private boolean reuseBuffers;

    // ========== МЕТОДЫ ==========

    public ByteArrayOutputStream() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.output.ByteArrayOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteArrayOutputStream(int arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "Negative initial size: "
        // Вызовы методов: java.io.OutputStream.<init>, java.util.ArrayList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.io.output.ByteArrayOutputStream.buffers, org.apache.commons.io.output.ByteArrayOutputStream.reuseBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void needNewBuffer(int arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.Math.max, java.util.List.add и другие...
        // Доступ к полям: org.apache.commons.io.output.ByteArrayOutputStream.currentBufferIndex, org.apache.commons.io.output.ByteArrayOutputStream.buffers, org.apache.commons.io.output.ByteArrayOutputStream.filledBufferSum, org.apache.commons.io.output.ByteArrayOutputStream.currentBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 98
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>, java.lang.Math.min, java.lang.System.arraycopy, org.apache.commons.io.output.ByteArrayOutputStream.needNewBuffer и другие...
        // Доступ к полям: org.apache.commons.io.output.ByteArrayOutputStream.count, org.apache.commons.io.output.ByteArrayOutputStream.filledBufferSum, org.apache.commons.io.output.ByteArrayOutputStream.currentBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void write(int arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.commons.io.output.ByteArrayOutputStream.needNewBuffer
        // Доступ к полям: org.apache.commons.io.output.ByteArrayOutputStream.count, org.apache.commons.io.output.ByteArrayOutputStream.filledBufferSum, org.apache.commons.io.output.ByteArrayOutputStream.currentBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized int write(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 65
        // Вызовы методов: java.io.InputStream.read, org.apache.commons.io.output.ByteArrayOutputStream.needNewBuffer и другие...
        // Доступ к полям: org.apache.commons.io.output.ByteArrayOutputStream.count, org.apache.commons.io.output.ByteArrayOutputStream.filledBufferSum, org.apache.commons.io.output.ByteArrayOutputStream.currentBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized int size() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.output.ByteArrayOutputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void reset() {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.List.get, java.util.List.clear, org.apache.commons.io.output.ByteArrayOutputStream.needNewBuffer
        // Доступ к полям: org.apache.commons.io.output.ByteArrayOutputStream.count, org.apache.commons.io.output.ByteArrayOutputStream.filledBufferSum, org.apache.commons.io.output.ByteArrayOutputStream.currentBufferIndex, org.apache.commons.io.output.ByteArrayOutputStream.reuseBuffers, org.apache.commons.io.output.ByteArrayOutputStream.buffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Math.min, java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.io.output.ByteArrayOutputStream.count, org.apache.commons.io.output.ByteArrayOutputStream.buffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.io.InputStream toBufferedInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.output.ByteArrayOutputStream.toBufferedInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.InputStream toBufferedInputStream(java.io.InputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.io.output.ByteArrayOutputStream.<init>, org.apache.commons.io.output.ByteArrayOutputStream.write, org.apache.commons.io.output.ByteArrayOutputStream.toInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.io.InputStream toInputStream() {
        // Байткод инструкций: 62
        // Вызовы методов: org.apache.commons.io.input.ClosedInputStream.<init>, java.util.List.size, java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.commons.io.output.ByteArrayOutputStream.count, org.apache.commons.io.output.ByteArrayOutputStream.buffers, org.apache.commons.io.output.ByteArrayOutputStream.reuseBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized byte[] toByteArray() {
        // Байткод инструкций: 52
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Math.min, java.lang.System.arraycopy и другие...
        // Доступ к полям: org.apache.commons.io.output.ByteArrayOutputStream.count, org.apache.commons.io.output.ByteArrayOutputStream.EMPTY_BYTE_ARRAY, org.apache.commons.io.output.ByteArrayOutputStream.buffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.output.ByteArrayOutputStream.toByteArray, java.nio.charset.Charset.defaultCharset, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(java.lang.String arg0) throws java.io.UnsupportedEncodingException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.output.ByteArrayOutputStream.toByteArray, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.output.ByteArrayOutputStream.toByteArray, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
