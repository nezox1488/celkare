package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/CharSource$ConcatenatedCharSource.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharSource$ConcatenatedCharSource extends com.google.common.io.CharSource {

    // ========== ПОЛЯ ==========
    private final java.lang.Iterable sources;

    // ========== МЕТОДЫ ==========

    CharSource$ConcatenatedCharSource(java.lang.Iterable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.io.CharSource.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.io.CharSource$ConcatenatedCharSource.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.Reader openStream() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.io.MultiReader.<init>
        // Доступ к полям: com.google.common.io.CharSource$ConcatenatedCharSource.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.io.CharSource.isEmpty
        // Доступ к полям: com.google.common.io.CharSource$ConcatenatedCharSource.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.base.Optional lengthIfKnown() {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.io.CharSource.lengthIfKnown, com.google.common.base.Optional.isPresent
        // Доступ к полям: com.google.common.io.CharSource$ConcatenatedCharSource.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long length() throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.io.CharSource.length
        // Доступ к полям: com.google.common.io.CharSource$ConcatenatedCharSource.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "CharSource.concat(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.io.CharSource$ConcatenatedCharSource.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
