package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/FastByteArrayOutputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FastByteArrayOutputStream extends it.unimi.dsi.fastutil.io.MeasurableOutputStream implements it.unimi.dsi.fastutil.io.RepositionableStream {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_INITIAL_CAPACITY = 16;
    public byte[] array;
    public int length;
    private int position;

    // ========== МЕТОДЫ ==========

    public FastByteArrayOutputStream() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastByteArrayOutputStream(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.io.MeasurableOutputStream.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FastByteArrayOutputStream(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.io.MeasurableOutputStream.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 7
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.length, it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trim() {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrays.trim
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.array, it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrays.grow
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.position, it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.array, it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrays.ensureOffsetLength, it.unimi.dsi.fastutil.bytes.ByteArrays.grow, java.lang.System.arraycopy
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.position, it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.array, it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void position(long arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Position too large: "
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long position() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long length() throws java.io.IOException {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.io.FastByteArrayOutputStream.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
