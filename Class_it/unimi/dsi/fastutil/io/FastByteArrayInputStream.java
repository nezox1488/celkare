package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/FastByteArrayInputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FastByteArrayInputStream extends it.unimi.dsi.fastutil.io.MeasurableInputStream implements it.unimi.dsi.fastutil.io.RepositionableStream {

    // ========== ПОЛЯ ==========
    public byte[] array;
    public int offset;
    public int length;
    private int position;
    private int mark;

    // ========== МЕТОДЫ ==========

    public FastByteArrayInputStream(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.MeasurableInputStream.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayInputStream.array, it.unimi.dsi.fastutil.io.FastByteArrayInputStream.offset, it.unimi.dsi.fastutil.io.FastByteArrayInputStream.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastByteArrayInputStream(byte[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastByteArrayInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean markSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void reset() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayInputStream.mark, it.unimi.dsi.fastutil.io.FastByteArrayInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mark(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayInputStream.position, it.unimi.dsi.fastutil.io.FastByteArrayInputStream.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() {
        // Байткод инструкций: 6
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayInputStream.length, it.unimi.dsi.fastutil.io.FastByteArrayInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) {
        // Байткод инструкций: 32
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayInputStream.length, it.unimi.dsi.fastutil.io.FastByteArrayInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int read() {
        // Байткод инструкций: 24
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayInputStream.length, it.unimi.dsi.fastutil.io.FastByteArrayInputStream.position, it.unimi.dsi.fastutil.io.FastByteArrayInputStream.array, it.unimi.dsi.fastutil.io.FastByteArrayInputStream.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Math.min, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayInputStream.length, it.unimi.dsi.fastutil.io.FastByteArrayInputStream.position, it.unimi.dsi.fastutil.io.FastByteArrayInputStream.array, it.unimi.dsi.fastutil.io.FastByteArrayInputStream.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long position() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void position(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayInputStream.length, it.unimi.dsi.fastutil.io.FastByteArrayInputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long length() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayInputStream.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
