package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/AbstractFloatCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractFloatCollection extends java.util.AbstractCollection implements it.unimi.dsi.fastutil.floats.FloatCollection {

    // ========== МЕТОДЫ ==========

    protected AbstractFloatCollection() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.AbstractCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract it.unimi.dsi.fastutil.floats.FloatIterator iterator();

    public boolean add(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatCollection.iterator, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean rem(float arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatCollection.iterator, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, it.unimi.dsi.fastutil.floats.FloatIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float[] toArray(float[] arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatCollection.size, it.unimi.dsi.fastutil.floats.AbstractFloatCollection.iterator, it.unimi.dsi.fastutil.floats.FloatIterators.unwrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float[] toFloatArray() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatCollection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float[] toFloatArray(float[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatCollection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean addAll(it.unimi.dsi.fastutil.floats.FloatCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.iterator, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, it.unimi.dsi.fastutil.floats.AbstractFloatCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(it.unimi.dsi.fastutil.floats.FloatCollection arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.iterator, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, it.unimi.dsi.fastutil.floats.AbstractFloatCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(it.unimi.dsi.fastutil.floats.FloatCollection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.iterator, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, it.unimi.dsi.fastutil.floats.AbstractFloatCollection.rem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(it.unimi.dsi.fastutil.floats.FloatCollection arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatCollection.iterator, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, it.unimi.dsi.fastutil.floats.FloatCollection.contains, it.unimi.dsi.fastutil.floats.FloatIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 48
        // Строковые константы: "{", ", ", "}"
        // Вызовы методов: java.lang.StringBuilder.<init>, it.unimi.dsi.fastutil.floats.AbstractFloatCollection.iterator, it.unimi.dsi.fastutil.floats.AbstractFloatCollection.size, java.lang.StringBuilder.append, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatCollection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
