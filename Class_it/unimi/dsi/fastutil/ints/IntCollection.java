package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/IntCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface IntCollection implements java.util.Collection, it.unimi.dsi.fastutil.ints.IntIterable {

    // ========== МЕТОДЫ ==========

    public abstract it.unimi.dsi.fastutil.ints.IntIterator iterator();

    public abstract boolean add(int arg0);

    public abstract boolean contains(int arg0);

    public abstract boolean rem(int arg0);

    public boolean add(java.lang.Integer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.intValue, it.unimi.dsi.fastutil.ints.IntCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Integer.intValue, it.unimi.dsi.fastutil.ints.IntCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Integer.intValue, it.unimi.dsi.fastutil.ints.IntCollection.rem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract int[] toIntArray();

    public abstract int[] toIntArray(int[] arg0);

    public abstract int[] toArray(int[] arg0);

    public abstract boolean addAll(it.unimi.dsi.fastutil.ints.IntCollection arg0);

    public abstract boolean containsAll(it.unimi.dsi.fastutil.ints.IntCollection arg0);

    public abstract boolean removeAll(it.unimi.dsi.fastutil.ints.IntCollection arg0);

    public boolean removeIf(java.util.function.Predicate arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntCollection.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeIf(java.util.function.IntPredicate arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.ints.IntCollection.iterator, it.unimi.dsi.fastutil.ints.IntIterator.hasNext, it.unimi.dsi.fastutil.ints.IntIterator.nextInt, java.util.function.IntPredicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean retainAll(it.unimi.dsi.fastutil.ints.IntCollection arg0);

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntCollection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$removeIf$0(java.util.function.Predicate arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.valueOf, java.util.function.Predicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
