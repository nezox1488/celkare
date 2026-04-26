package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/DefaultHeaders$ValueIterator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultHeaders$ValueIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private final java.lang.Object name;
    private final int hash;
    private io.netty.handler.codec.DefaultHeaders$HeaderEntry next;
    final io.netty.handler.codec.DefaultHeaders this$0;

    // ========== МЕТОДЫ ==========

    DefaultHeaders$ValueIterator(io.netty.handler.codec.DefaultHeaders arg0, java.lang.Object arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "name"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.DefaultHeaders.access$100, io.netty.util.HashingStrategy.hashCode, io.netty.handler.codec.DefaultHeaders.access$200
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$ValueIterator.this$0, io.netty.handler.codec.DefaultHeaders$ValueIterator.name, io.netty.handler.codec.DefaultHeaders$ValueIterator.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$ValueIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.DefaultHeaders$ValueIterator.hasNext, java.util.NoSuchElementException.<init>, io.netty.handler.codec.DefaultHeaders$ValueIterator.calculateNext
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$ValueIterator.next, io.netty.handler.codec.DefaultHeaders$HeaderEntry.next, io.netty.handler.codec.DefaultHeaders$HeaderEntry.value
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

    private void calculateNext(io.netty.handler.codec.DefaultHeaders$HeaderEntry arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.handler.codec.DefaultHeaders.access$100, io.netty.util.HashingStrategy.equals
        // Доступ к полям: io.netty.handler.codec.DefaultHeaders$HeaderEntry.hash, io.netty.handler.codec.DefaultHeaders$ValueIterator.hash, io.netty.handler.codec.DefaultHeaders$ValueIterator.this$0, io.netty.handler.codec.DefaultHeaders$ValueIterator.name, io.netty.handler.codec.DefaultHeaders$HeaderEntry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
