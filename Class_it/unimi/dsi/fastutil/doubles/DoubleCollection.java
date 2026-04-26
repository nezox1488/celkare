package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface DoubleCollection implements java.util.Collection, it.unimi.dsi.fastutil.doubles.DoubleIterable {

    // ========== МЕТОДЫ ==========

    public abstract it.unimi.dsi.fastutil.doubles.DoubleIterator iterator();

    public abstract boolean add(double arg0);

    public abstract boolean contains(double arg0);

    public abstract boolean rem(double arg0);

    public boolean add(java.lang.Double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Double.doubleValue, it.unimi.dsi.fastutil.doubles.DoubleCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Double.doubleValue, it.unimi.dsi.fastutil.doubles.DoubleCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Double.doubleValue, it.unimi.dsi.fastutil.doubles.DoubleCollection.rem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract double[] toDoubleArray();

    public abstract double[] toDoubleArray(double[] arg0);

    public abstract double[] toArray(double[] arg0);

    public abstract boolean addAll(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0);

    public abstract boolean containsAll(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0);

    public abstract boolean removeAll(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0);

    public boolean removeIf(java.util.function.Predicate arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeIf(java.util.function.DoublePredicate arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.DoubleCollection.iterator, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, java.util.function.DoublePredicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean retainAll(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0);

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$removeIf$0(java.util.function.Predicate arg0, double arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Double.valueOf, java.util.function.Predicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
