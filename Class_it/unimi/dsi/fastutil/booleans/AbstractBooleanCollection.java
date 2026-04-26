package it.unimi.dsi.fastutil.booleans;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/booleans/AbstractBooleanCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractBooleanCollection extends java.util.AbstractCollection implements it.unimi.dsi.fastutil.booleans.BooleanCollection {

    // ========== МЕТОДЫ ==========

    protected AbstractBooleanCollection() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.AbstractCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract it.unimi.dsi.fastutil.booleans.BooleanIterator iterator();

    public boolean add(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(boolean arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.iterator, it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean rem(boolean arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.iterator, it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean, it.unimi.dsi.fastutil.booleans.BooleanIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean[] toArray(boolean[] arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.size, it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.iterator, it.unimi.dsi.fastutil.booleans.BooleanIterators.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean[] toBooleanArray() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean[] toBooleanArray(boolean[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addAll(it.unimi.dsi.fastutil.booleans.BooleanCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.iterator, it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean, it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(it.unimi.dsi.fastutil.booleans.BooleanCollection arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.iterator, it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean, it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.booleans.BooleanCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.iterator, it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean, it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.rem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(it.unimi.dsi.fastutil.booleans.BooleanCollection arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.iterator, it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean, it.unimi.dsi.fastutil.booleans.BooleanCollection.contains, it.unimi.dsi.fastutil.booleans.BooleanIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 48
        // Строковые константы: "{", ", ", "}"
        // Вызовы методов: java.lang.StringBuilder.<init>, it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.iterator, it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.size, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
