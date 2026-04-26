package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharRBTreeSet$Subset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharRBTreeSet$Subset extends it.unimi.dsi.fastutil.chars.AbstractCharSortedSet implements java.io.Serializable, it.unimi.dsi.fastutil.chars.CharSortedSet {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    char from;
    char field8;
    boolean bottom;
    boolean top;
    final it.unimi.dsi.fastutil.chars.CharRBTreeSet this$0;

    // ========== МЕТОДЫ ==========

    public CharRBTreeSet$Subset(it.unimi.dsi.fastutil.chars.CharRBTreeSet arg0, char arg1, boolean arg2, char arg3, boolean arg4) {
        // Байткод инструкций: 46
        // Строковые константы: "Start element (", ") is larger than end element (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractCharSortedSet.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.this$0, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.from, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.bottom, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.to, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset$SubsetIterator.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset$SubsetIterator.hasNext, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset$SubsetIterator.nextChar, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset$SubsetIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(char arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.bottom, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.this$0, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.from, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.top, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(char arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.in, it.unimi.dsi.fastutil.chars.CharRBTreeSet.contains
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(char arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "Element (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.bottom, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.from, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.top, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.to, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(char arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.in, it.unimi.dsi.fastutil.chars.CharRBTreeSet.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset$SubsetIterator.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset$SubsetIterator.hasNext, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset$SubsetIterator.nextChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset$SubsetIterator.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset$SubsetIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.chars.CharComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.this$0, it.unimi.dsi.fastutil.chars.CharRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharBidirectionalIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset$SubsetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharBidirectionalIterator iterator(char arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset$SubsetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet headSet(char arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.top, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.this$0, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.from, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.bottom, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet tailSet(char arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.bottom, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.this$0, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.to, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.top, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet subSet(char arg0, char arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.top, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.bottom, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.this$0, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.to, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.locateKey, it.unimi.dsi.fastutil.chars.CharRBTreeSet.compare, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.this$0, it.unimi.dsi.fastutil.chars.CharRBTreeSet.tree, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.bottom, it.unimi.dsi.fastutil.chars.CharRBTreeSet.firstEntry, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.locateKey, it.unimi.dsi.fastutil.chars.CharRBTreeSet.compare, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.this$0, it.unimi.dsi.fastutil.chars.CharRBTreeSet.tree, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.top, it.unimi.dsi.fastutil.chars.CharRBTreeSet.lastEntry, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char firstChar() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char lastChar() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public it.unimi.dsi.fastutil.chars.CharIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
