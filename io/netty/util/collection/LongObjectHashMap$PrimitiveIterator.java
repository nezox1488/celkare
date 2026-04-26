package io.netty.util.collection;

// Декомпилировано с демаппингом из: io/netty/util/collection/LongObjectHashMap$PrimitiveIterator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class LongObjectHashMap$PrimitiveIterator implements java.util.Iterator, io.netty.util.collection.LongObjectMap$PrimitiveEntry {

    // ========== ПОЛЯ ==========
    private int prevIndex;
    private int nextIndex;
    private int entryIndex;
    final io.netty.util.collection.LongObjectHashMap this$0;

    // ========== МЕТОДЫ ==========

    private LongObjectHashMap$PrimitiveIterator(io.netty.util.collection.LongObjectHashMap arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.this$0, io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.prevIndex, io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.nextIndex, io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.entryIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scanNext() {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.util.collection.LongObjectHashMap.access$600
        // Доступ к полям: io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.nextIndex, io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.scanNext, io.netty.util.collection.LongObjectHashMap.access$600
        // Доступ к полям: io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.nextIndex, io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.collection.LongObjectMap$PrimitiveEntry next() {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.hasNext, java.util.NoSuchElementException.<init>, io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.scanNext
        // Доступ к полям: io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.nextIndex, io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.prevIndex, io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.entryIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 25
        // Строковые константы: "next must be called before eac..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, io.netty.util.collection.LongObjectHashMap.access$700
        // Доступ к полям: io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.prevIndex, io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.this$0, io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long key() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.collection.LongObjectHashMap.access$800
        // Доступ к полям: io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.this$0, io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.entryIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object value() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.collection.LongObjectHashMap.access$600, io.netty.util.collection.LongObjectHashMap.access$900
        // Доступ к полям: io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.this$0, io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.entryIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setValue(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.collection.LongObjectHashMap.access$600, io.netty.util.collection.LongObjectHashMap.access$1000
        // Доступ к полям: io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.this$0, io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.entryIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    LongObjectHashMap$PrimitiveIterator(io.netty.util.collection.LongObjectHashMap arg0, io.netty.util.collection.LongObjectHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$1100(io.netty.util.collection.LongObjectHashMap$PrimitiveIterator arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.LongObjectHashMap$PrimitiveIterator.entryIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
