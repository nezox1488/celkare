package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/FastMultiByteArrayInputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FastMultiByteArrayInputStream extends it.unimi.dsi.fastutil.io.MeasurableInputStream implements it.unimi.dsi.fastutil.io.RepositionableStream {

    // ========== ПОЛЯ ==========
    public static final int SLICE_BITS = 10;
    public static final int SLICE_SIZE = 1024;
    public static final int SLICE_MASK = 1023;
    public byte[][] array;
    public byte[] current;
    public long length;
    private long position;

    // ========== МЕТОДЫ ==========

    public FastMultiByteArrayInputStream(it.unimi.dsi.fastutil.io.MeasurableInputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.io.MeasurableInputStream.length, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastMultiByteArrayInputStream(java.io.InputStream arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 79
        // Числовые константы: 1024, 1024, 1024
        // Вызовы методов: it.unimi.dsi.fastutil.io.MeasurableInputStream.<init>, it.unimi.dsi.fastutil.io.BinIO.loadBytes, java.io.EOFException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.length, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.array, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastMultiByteArrayInputStream(it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.io.MeasurableInputStream.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.array, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.length, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastMultiByteArrayInputStream(byte[] arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.io.MeasurableInputStream.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.array, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.length, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() {
        // Байткод инструкций: 9
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.length, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.updateCurrent
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.length, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int read() {
        // Байткод инструкций: 32
        // Числовые константы: 1023
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.updateCurrent
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.length, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.position, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 75
        // Числовые константы: 1023
        // Вызовы методов: java.lang.Math.min, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.updateCurrent, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.length, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.position, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void updateCurrent() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.array, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.position, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long position() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void position(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Math.min, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.updateCurrent
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.length, it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long length() throws java.io.IOException {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastMultiByteArrayInputStream.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void close() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean markSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void mark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
