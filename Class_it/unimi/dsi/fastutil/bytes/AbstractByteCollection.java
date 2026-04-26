package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/AbstractByteCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractByteCollection extends java.util.AbstractCollection implements it.unimi.dsi.fastutil.bytes.ByteCollection {

    // ========== МЕТОДЫ ==========

    protected AbstractByteCollection() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.AbstractCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract it.unimi.dsi.fastutil.bytes.ByteIterator iterator();

    public boolean add(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(byte arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteCollection.iterator, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean rem(byte arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteCollection.iterator, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, it.unimi.dsi.fastutil.bytes.ByteIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteCollection.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte[] toArray(byte[] arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteCollection.size, it.unimi.dsi.fastutil.bytes.AbstractByteCollection.iterator, it.unimi.dsi.fastutil.bytes.ByteIterators.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] toByteArray() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteCollection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] toByteArray(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteCollection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addAll(it.unimi.dsi.fastutil.bytes.ByteCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteCollection.iterator, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, it.unimi.dsi.fastutil.bytes.AbstractByteCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(it.unimi.dsi.fastutil.bytes.ByteCollection arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteCollection.iterator, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, it.unimi.dsi.fastutil.bytes.AbstractByteCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.bytes.ByteCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteCollection.iterator, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, it.unimi.dsi.fastutil.bytes.AbstractByteCollection.rem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(it.unimi.dsi.fastutil.bytes.ByteCollection arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteCollection.iterator, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, it.unimi.dsi.fastutil.bytes.ByteCollection.contains, it.unimi.dsi.fastutil.bytes.ByteIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 48
        // Строковые константы: "{", ", ", "}"
        // Вызовы методов: java.lang.StringBuilder.<init>, it.unimi.dsi.fastutil.bytes.AbstractByteCollection.iterator, it.unimi.dsi.fastutil.bytes.AbstractByteCollection.size, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteCollection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
