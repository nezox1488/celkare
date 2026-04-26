package io.netty.util.collection;

// Декомпилировано с демаппингом из: io/netty/util/collection/ByteObjectHashMap$PrimitiveIterator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ByteObjectHashMap$PrimitiveIterator implements java.util.Iterator, io.netty.util.collection.ByteObjectMap$PrimitiveEntry {

    // ========== ПОЛЯ ==========
    private int prevIndex;
    private int nextIndex;
    private int entryIndex;
    final io.netty.util.collection.ByteObjectHashMap this$0;

    // ========== МЕТОДЫ ==========

    private ByteObjectHashMap$PrimitiveIterator(io.netty.util.collection.ByteObjectHashMap arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.this$0, io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.prevIndex, io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.nextIndex, io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.entryIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scanNext() {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.util.collection.ByteObjectHashMap.access$600
        // Доступ к полям: io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.nextIndex, io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.scanNext, io.netty.util.collection.ByteObjectHashMap.access$600
        // Доступ к полям: io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.nextIndex, io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.collection.ByteObjectMap$PrimitiveEntry next() {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.hasNext, java.util.NoSuchElementException.<init>, io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.scanNext
        // Доступ к полям: io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.nextIndex, io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.prevIndex, io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.entryIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 25
        // Строковые константы: "next must be called before eac..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, io.netty.util.collection.ByteObjectHashMap.access$700
        // Доступ к полям: io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.prevIndex, io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.this$0, io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte key() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.collection.ByteObjectHashMap.access$800
        // Доступ к полям: io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.this$0, io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.entryIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object value() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.collection.ByteObjectHashMap.access$600, io.netty.util.collection.ByteObjectHashMap.access$900
        // Доступ к полям: io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.this$0, io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.entryIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setValue(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.util.collection.ByteObjectHashMap.access$600, io.netty.util.collection.ByteObjectHashMap.access$1000
        // Доступ к полям: io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.this$0, io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.entryIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ByteObjectHashMap$PrimitiveIterator(io.netty.util.collection.ByteObjectHashMap arg0, io.netty.util.collection.ByteObjectHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$1100(io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.ByteObjectHashMap$PrimitiveIterator.entryIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
