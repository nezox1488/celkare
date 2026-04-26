package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class CompositeByteBuf$CompositeByteBufIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private final int size;
    private int index;
    final io.netty.buffer.CompositeByteBuf this$0;

    // ========== МЕТОДЫ ==========

    private CompositeByteBuf$CompositeByteBufIterator(io.netty.buffer.CompositeByteBuf arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, io.netty.buffer.CompositeByteBuf.access$100, io.netty.buffer.CompositeByteBuf$ComponentList.size
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$CompositeByteBufIterator.this$0, io.netty.buffer.CompositeByteBuf$CompositeByteBufIterator.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$CompositeByteBufIterator.size, io.netty.buffer.CompositeByteBuf$CompositeByteBufIterator.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.buffer.ByteBuf next() {
        // Байткод инструкций: 41
        // Вызовы методов: io.netty.buffer.CompositeByteBuf.access$100, io.netty.buffer.CompositeByteBuf$ComponentList.size, java.util.ConcurrentModificationException.<init>, io.netty.buffer.CompositeByteBuf$CompositeByteBufIterator.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: io.netty.buffer.CompositeByteBuf$CompositeByteBufIterator.size, io.netty.buffer.CompositeByteBuf$CompositeByteBufIterator.this$0, io.netty.buffer.CompositeByteBuf$CompositeByteBufIterator.index, io.netty.buffer.CompositeByteBuf$Component.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 5
        // Строковые константы: "Read-Only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$CompositeByteBufIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    CompositeByteBuf$CompositeByteBufIterator(io.netty.buffer.CompositeByteBuf arg0, io.netty.buffer.CompositeByteBuf$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.CompositeByteBuf$CompositeByteBufIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
