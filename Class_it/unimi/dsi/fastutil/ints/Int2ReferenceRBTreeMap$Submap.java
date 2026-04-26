package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2ReferenceRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Int2ReferenceRBTreeMap$Submap extends it.unimi.dsi.fastutil.ints.AbstractInt2ReferenceSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    int from;
    int field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.ints.IntSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceCollection values;
    final it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Int2ReferenceRBTreeMap$Submap(it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap arg0, int arg1, boolean arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractInt2ReferenceSortedMap.<init>, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.to, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet int2ReferenceEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.in, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.in, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Entry.value, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.modified, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.in, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.modified, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.ints.IntComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2ReferenceSortedMap headMap(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2ReferenceSortedMap tailMap(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.to, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2ReferenceSortedMap subMap(int arg0, int arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.to, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.locateKey, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.firstEntry, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.locateKey, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap.lastEntry, it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int firstIntKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIntKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet int2ReferenceEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.int2ReferenceEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ReferenceRBTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
