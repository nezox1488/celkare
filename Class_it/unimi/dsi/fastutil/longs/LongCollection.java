package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface LongCollection implements java.util.Collection, it.unimi.dsi.fastutil.longs.LongIterable {

    // ========== МЕТОДЫ ==========

    public abstract it.unimi.dsi.fastutil.longs.LongIterator iterator();

    public abstract boolean add(long arg0);

    public abstract boolean contains(long arg0);

    public abstract boolean rem(long arg0);

    public boolean add(java.lang.Long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Long.longValue, it.unimi.dsi.fastutil.longs.LongCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Long.longValue, it.unimi.dsi.fastutil.longs.LongCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Long.longValue, it.unimi.dsi.fastutil.longs.LongCollection.rem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract long[] toLongArray();

    public abstract long[] toLongArray(long[] arg0);

    public abstract long[] toArray(long[] arg0);

    public abstract boolean addAll(it.unimi.dsi.fastutil.longs.LongCollection arg0);

    public abstract boolean containsAll(it.unimi.dsi.fastutil.longs.LongCollection arg0);

    public abstract boolean removeAll(it.unimi.dsi.fastutil.longs.LongCollection arg0);

    public boolean removeIf(java.util.function.Predicate arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongCollection.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeIf(java.util.function.LongPredicate arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.longs.LongCollection.iterator, it.unimi.dsi.fastutil.longs.LongIterator.hasNext, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, java.util.function.LongPredicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean retainAll(it.unimi.dsi.fastutil.longs.LongCollection arg0);

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongCollection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$removeIf$0(java.util.function.Predicate arg0, long arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Long.valueOf, java.util.function.Predicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
