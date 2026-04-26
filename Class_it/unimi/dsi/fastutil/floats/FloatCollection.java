package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface FloatCollection implements java.util.Collection, it.unimi.dsi.fastutil.floats.FloatIterable {

    // ========== МЕТОДЫ ==========

    public abstract it.unimi.dsi.fastutil.floats.FloatIterator iterator();

    public abstract boolean add(float arg0);

    public abstract boolean contains(float arg0);

    public abstract boolean rem(float arg0);

    public boolean add(java.lang.Float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Float.floatValue, it.unimi.dsi.fastutil.floats.FloatCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Float.floatValue, it.unimi.dsi.fastutil.floats.FloatCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Float.floatValue, it.unimi.dsi.fastutil.floats.FloatCollection.rem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract float[] toFloatArray();

    public abstract float[] toFloatArray(float[] arg0);

    public abstract float[] toArray(float[] arg0);

    public abstract boolean addAll(it.unimi.dsi.fastutil.floats.FloatCollection arg0);

    public abstract boolean containsAll(it.unimi.dsi.fastutil.floats.FloatCollection arg0);

    public abstract boolean removeAll(it.unimi.dsi.fastutil.floats.FloatCollection arg0);

    public boolean removeIf(java.util.function.Predicate arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeIf(java.util.function.DoublePredicate arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.FloatCollection.iterator, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, java.util.function.DoublePredicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean retainAll(it.unimi.dsi.fastutil.floats.FloatCollection arg0);

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$removeIf$0(java.util.function.Predicate arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.SafeMath.safeDoubleToFloat, java.lang.Float.valueOf, java.util.function.Predicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
