package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface CharCollection implements java.util.Collection, it.unimi.dsi.fastutil.chars.CharIterable {

    // ========== МЕТОДЫ ==========

    public abstract it.unimi.dsi.fastutil.chars.CharIterator iterator();

    public abstract boolean add(char arg0);

    public abstract boolean contains(char arg0);

    public abstract boolean rem(char arg0);

    public boolean add(java.lang.Character arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Character.charValue, it.unimi.dsi.fastutil.chars.CharCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Character.charValue, it.unimi.dsi.fastutil.chars.CharCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Character.charValue, it.unimi.dsi.fastutil.chars.CharCollection.rem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract char[] toCharArray();

    public abstract char[] toCharArray(char[] arg0);

    public abstract char[] toArray(char[] arg0);

    public abstract boolean addAll(it.unimi.dsi.fastutil.chars.CharCollection arg0);

    public abstract boolean containsAll(it.unimi.dsi.fastutil.chars.CharCollection arg0);

    public abstract boolean removeAll(it.unimi.dsi.fastutil.chars.CharCollection arg0);

    public boolean removeIf(java.util.function.Predicate arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharCollection.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeIf(java.util.function.IntPredicate arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.CharCollection.iterator, it.unimi.dsi.fastutil.chars.CharIterator.hasNext, it.unimi.dsi.fastutil.chars.CharIterator.nextChar, java.util.function.IntPredicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean retainAll(it.unimi.dsi.fastutil.chars.CharCollection arg0);

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharCollection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharCollection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$removeIf$0(java.util.function.Predicate arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.SafeMath.safeIntToChar, java.lang.Character.valueOf, java.util.function.Predicate.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
