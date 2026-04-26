package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/CharSource$CharSequenceCharSource.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class CharSource$CharSequenceCharSource extends com.google.common.io.CharSource {

    // ========== ПОЛЯ ==========
    private static final com.google.common.base.Splitter LINE_SPLITTER;
    private final java.lang.CharSequence seq;

    // ========== МЕТОДЫ ==========

    protected CharSource$CharSequenceCharSource(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.io.CharSource.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.io.CharSource$CharSequenceCharSource.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.Reader openStream() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.CharSequenceReader.<init>
        // Доступ к полям: com.google.common.io.CharSource$CharSequenceCharSource.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String read() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.CharSequence.toString
        // Доступ к полям: com.google.common.io.CharSource$CharSequenceCharSource.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.length
        // Доступ к полям: com.google.common.io.CharSource$CharSequenceCharSource.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long length() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.CharSequence.length
        // Доступ к полям: com.google.common.io.CharSource$CharSequenceCharSource.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.google.common.base.Optional lengthIfKnown() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.length, java.lang.Long.valueOf, com.google.common.base.Optional.of
        // Доступ к полям: com.google.common.io.CharSource$CharSequenceCharSource.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Iterable lines() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.CharSource$CharSequenceCharSource$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String readFirstLine() {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.io.CharSource$CharSequenceCharSource.lines, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableList readLines() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.CharSource$CharSequenceCharSource.lines, com.google.common.collect.ImmutableList.copyOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object readLines(com.google.common.io.LineProcessor arg0) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: com.google.common.io.CharSource$CharSequenceCharSource.lines, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.io.LineProcessor.processLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: "CharSource.wrap(", "...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.base.Ascii.truncate, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.io.CharSource$CharSequenceCharSource.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.CharSequence access$100(com.google.common.io.CharSource$CharSequenceCharSource arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.io.CharSource$CharSequenceCharSource.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Splitter access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.io.CharSource$CharSequenceCharSource.LINE_SPLITTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
