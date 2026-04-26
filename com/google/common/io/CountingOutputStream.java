package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/CountingOutputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class CountingOutputStream extends java.io.FilterOutputStream {

    // ========== ПОЛЯ ==========
    private long count;

    // ========== МЕТОДЫ ==========

    public CountingOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.FilterOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.io.CountingOutputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.OutputStream.write
        // Доступ к полям: com.google.common.io.CountingOutputStream.out, com.google.common.io.CountingOutputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.OutputStream.write
        // Доступ к полям: com.google.common.io.CountingOutputStream.out, com.google.common.io.CountingOutputStream.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.OutputStream.close
        // Доступ к полям: com.google.common.io.CountingOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
