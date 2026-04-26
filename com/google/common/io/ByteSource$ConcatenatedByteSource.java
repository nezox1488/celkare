package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/ByteSource$ConcatenatedByteSource.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ByteSource$ConcatenatedByteSource extends com.google.common.io.ByteSource {

    // ========== ПОЛЯ ==========
    final java.lang.Iterable sources;

    // ========== МЕТОДЫ ==========

    ByteSource$ConcatenatedByteSource(java.lang.Iterable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.io.ByteSource.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.io.ByteSource$ConcatenatedByteSource.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.InputStream openStream() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Iterable.iterator, com.google.common.io.MultiInputStream.<init>
        // Доступ к полям: com.google.common.io.ByteSource$ConcatenatedByteSource.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.io.ByteSource.isEmpty
        // Доступ к полям: com.google.common.io.ByteSource$ConcatenatedByteSource.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.base.Optional sizeIfKnown() {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.io.ByteSource.sizeIfKnown, com.google.common.base.Optional.isPresent
        // Доступ к полям: com.google.common.io.ByteSource$ConcatenatedByteSource.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long size() throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.io.ByteSource.size
        // Доступ к полям: com.google.common.io.ByteSource$ConcatenatedByteSource.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "ByteSource.concat(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.io.ByteSource$ConcatenatedByteSource.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
