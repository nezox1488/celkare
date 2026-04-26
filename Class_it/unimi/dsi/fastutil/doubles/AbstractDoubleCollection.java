package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/AbstractDoubleCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractDoubleCollection extends java.util.AbstractCollection implements it.unimi.dsi.fastutil.doubles.DoubleCollection {

    // ========== МЕТОДЫ ==========

    protected AbstractDoubleCollection() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.AbstractCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract it.unimi.dsi.fastutil.doubles.DoubleIterator iterator();

    public boolean add(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(double arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.iterator, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean rem(double arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.iterator, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, it.unimi.dsi.fastutil.doubles.DoubleIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double[] toArray(double[] arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.size, it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.iterator, it.unimi.dsi.fastutil.doubles.DoubleIterators.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double[] toDoubleArray() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double[] toDoubleArray(double[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addAll(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.iterator, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.iterator, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.iterator, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.rem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.iterator, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, it.unimi.dsi.fastutil.doubles.DoubleCollection.contains, it.unimi.dsi.fastutil.doubles.DoubleIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 48
        // Строковые константы: "{", ", ", "}"
        // Вызовы методов: java.lang.StringBuilder.<init>, it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.iterator, it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.size, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleCollection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
