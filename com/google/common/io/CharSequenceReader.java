package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/CharSequenceReader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharSequenceReader extends java.io.Reader {

    // ========== ПОЛЯ ==========
    private java.lang.CharSequence seq;
    private int pos;
    private int mark;

    // ========== МЕТОДЫ ==========

    public CharSequenceReader(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.Reader.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.io.CharSequenceReader.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkOpen() throws java.io.IOException {
        // Байткод инструкций: 10
        // Строковые константы: "reader closed"
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: com.google.common.io.CharSequenceReader.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean hasRemaining() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.io.CharSequenceReader.remaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int remaining() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.length
        // Доступ к полям: com.google.common.io.CharSequenceReader.seq, com.google.common.io.CharSequenceReader.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized int read(java.nio.CharBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 41
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.CharSequenceReader.checkOpen, com.google.common.io.CharSequenceReader.hasRemaining, java.nio.CharBuffer.remaining, com.google.common.io.CharSequenceReader.remaining
        // Доступ к полям: com.google.common.io.CharSequenceReader.seq, com.google.common.io.CharSequenceReader.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized int read() throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.common.io.CharSequenceReader.checkOpen, com.google.common.io.CharSequenceReader.hasRemaining, java.lang.CharSequence.charAt
        // Доступ к полям: com.google.common.io.CharSequenceReader.seq, com.google.common.io.CharSequenceReader.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized int read(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 46
        // Вызовы методов: com.google.common.base.Preconditions.checkPositionIndexes, com.google.common.io.CharSequenceReader.checkOpen, com.google.common.io.CharSequenceReader.hasRemaining, com.google.common.io.CharSequenceReader.remaining, java.lang.Math.min
        // Доступ к полям: com.google.common.io.CharSequenceReader.seq, com.google.common.io.CharSequenceReader.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 30
        // Строковые константы: "n (%s) may not be negative"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.io.CharSequenceReader.checkOpen, com.google.common.io.CharSequenceReader.remaining, java.lang.Math.min
        // Доступ к полям: com.google.common.io.CharSequenceReader.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized boolean ready() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.CharSequenceReader.checkOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean markSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void mark(int arg0) throws java.io.IOException {
        // Байткод инструкций: 17
        // Строковые константы: "readAheadLimit (%s) may not be..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.io.CharSequenceReader.checkOpen
        // Доступ к полям: com.google.common.io.CharSequenceReader.pos, com.google.common.io.CharSequenceReader.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void reset() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.io.CharSequenceReader.checkOpen
        // Доступ к полям: com.google.common.io.CharSequenceReader.mark, com.google.common.io.CharSequenceReader.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.io.CharSequenceReader.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
