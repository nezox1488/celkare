package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2IntRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Char2IntRBTreeMap$Submap extends it.unimi.dsi.fastutil.chars.AbstractChar2IntSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    char from;
    char field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.chars.CharSortedSet keys;
    protected transient it.unimi.dsi.fastutil.ints.IntCollection values;
    final it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Char2IntRBTreeMap$Submap(it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap arg0, char arg1, boolean arg2, char arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2IntSortedMap.<init>, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.from, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.to, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(char arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.from, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet char2IntEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(char arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.in, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int get(char arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.in, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Entry.value, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int put(char arg0, int arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.modified, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.from, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int remove(char arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.in, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.modified, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.chars.CharComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2IntSortedMap headMap(char arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.from, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2IntSortedMap tailMap(char arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.to, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2IntSortedMap subMap(char arg0, char arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.to, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.locateKey, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.firstEntry, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.locateKey, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap.lastEntry, it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char firstCharKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char lastCharKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.char2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2IntRBTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
