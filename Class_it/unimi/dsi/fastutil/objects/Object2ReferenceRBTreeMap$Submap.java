package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2ReferenceRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Object2ReferenceRBTreeMap$Submap extends it.unimi.dsi.fastutil.objects.AbstractObject2ReferenceSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    java.lang.Object from;
    java.lang.Object field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceCollection values;
    final it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Object2ReferenceRBTreeMap$Submap(it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap arg0, java.lang.Object arg1, boolean arg2, java.lang.Object arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2ReferenceSortedMap.<init>, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2ReferenceEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Entry.value, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ReferenceSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ReferenceSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ReferenceSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.locateKey, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.locateKey, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap.lastEntry, it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2ReferenceEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.object2ReferenceEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ReferenceRBTreeMap$Submap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
