package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2ReferenceAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Char2ReferenceAVLTreeMap$Submap extends it.unimi.dsi.fastutil.chars.AbstractChar2ReferenceSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    char from;
    char field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.chars.CharSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceCollection values;
    final it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Char2ReferenceAVLTreeMap$Submap(it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap arg0, char arg1, boolean arg2, char arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2ReferenceSortedMap.<init>, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(char arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet char2ReferenceEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(char arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(char arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.modified, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(char arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.modified, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.chars.CharComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ReferenceSortedMap headMap(char arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ReferenceSortedMap tailMap(char arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ReferenceSortedMap subMap(char arg0, char arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.locateKey, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.locateKey, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char firstCharKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char lastCharKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2ReferenceEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.char2ReferenceEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
