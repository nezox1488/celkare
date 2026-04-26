package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ShortCollection implements java.util.Collection, it.unimi.dsi.fastutil.shorts.ShortIterable {

    // ========== МЕТОДЫ ==========

    public abstract it.unimi.dsi.fastutil.shorts.ShortIterator iterator();

    public abstract boolean add(short arg0);

    public abstract boolean contains(short arg0);

    public abstract boolean rem(short arg0);

    public boolean add(java.lang.Short arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Short.shortValue, it.unimi.dsi.fastutil.shorts.ShortCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Short.shortValue, it.unimi.dsi.fastutil.shorts.ShortCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Short.shortValue, it.unimi.dsi.fastutil.shorts.ShortCollection.rem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract short[] toShortArray();

    public abstract short[] toShortArray(short[] arg0);

    public abstract short[] toArray(short[] arg0);

    public abstract boolean addAll(it.unimi.dsi.fastutil.shorts.ShortCollection arg0);

    public abstract boolean containsAll(it.unimi.dsi.fastutil.shorts.ShortCollection arg0);

    public abstract boolean removeAll(it.unimi.dsi.fastutil.shorts.ShortCollection arg0);

    public boolean removeIf(java.util.function.Predicate arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortCollection.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeIf(java.util.function.IntPredicate arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.ShortCollection.iterator, it.unimi.dsi.fastutil.shorts.ShortIterator.hasNext, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort, java.util.function.IntPredicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean retainAll(it.unimi.dsi.fastutil.shorts.ShortCollection arg0);

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortCollection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$removeIf$0(java.util.function.Predicate arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.SafeMath.safeIntToShort, java.lang.Short.valueOf, java.util.function.Predicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
