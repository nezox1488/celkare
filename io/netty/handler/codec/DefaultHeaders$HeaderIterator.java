package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/DefaultHeaders$HeaderIterator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultHeaders$HeaderIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private io.netty.handler.codec.DefaultHeaders$HeaderEntry current;
    final io.netty.handler.codec.DefaultHeaders this$0;

    // ========== МЕТОДЫ ==========

    private DefaultHeaders$HeaderIterator(io.netty.handler.codec.DefaultHeaders arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderIterator.this$0, io.netty.handler.codec.DefaultHeaders.head, io.netty.handler.codec.DefaultHeaders$HeaderIterator.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 13
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderIterator.current, io.netty.handler.codec.DefaultHeaders$HeaderEntry.after, io.netty.handler.codec.DefaultHeaders$HeaderIterator.this$0, io.netty.handler.codec.DefaultHeaders.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map$Entry next() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderIterator.current, io.netty.handler.codec.DefaultHeaders$HeaderEntry.after, io.netty.handler.codec.DefaultHeaders$HeaderIterator.this$0, io.netty.handler.codec.DefaultHeaders.head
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

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.DefaultHeaders$HeaderIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    DefaultHeaders$HeaderIterator(io.netty.handler.codec.DefaultHeaders arg0, io.netty.handler.codec.DefaultHeaders$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.DefaultHeaders$HeaderIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
