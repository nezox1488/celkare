package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ReadOnlyHttpHeaders$ReadOnlyStringValueIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private final java.lang.CharSequence name;
    private final int nameHash;
    private int nextNameIndex;
    final io.netty.handler.codec.http.ReadOnlyHttpHeaders this$0;

    // ========== МЕТОДЫ ==========

    ReadOnlyHttpHeaders$ReadOnlyStringValueIterator(io.netty.handler.codec.http.ReadOnlyHttpHeaders arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.AsciiString.hashCode, io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.findNextValue
        // Доступ к полям: io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.this$0, io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.name, io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.nameHash, io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.nextNameIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.nextNameIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String next() {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.hasNext, java.util.NoSuchElementException.<init>, io.netty.handler.codec.http.ReadOnlyHttpHeaders.access$200, java.lang.CharSequence.toString, io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.findNextValue
        // Доступ к полям: io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.this$0, io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.nextNameIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findNextValue() {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders.access$200, io.netty.util.AsciiString.hashCode, io.netty.util.AsciiString.contentEqualsIgnoreCase
        // Доступ к полям: io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.nextNameIndex, io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.this$0, io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.nameHash, io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
