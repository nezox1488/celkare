package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2ByteRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Object2ByteRBTreeMap$Submap extends it.unimi.dsi.fastutil.objects.AbstractObject2ByteSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    java.lang.Object from;
    java.lang.Object field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;
    final it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Object2ByteRBTreeMap$Submap(it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap arg0, java.lang.Object arg1, boolean arg2, java.lang.Object arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2ByteSortedMap.<init>, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2ByteEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte getByte(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Entry.value, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte put(java.lang.Object arg0, byte arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte removeByte(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.removeByte
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ByteSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ByteSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ByteSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.locateKey, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.locateKey, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap.lastEntry, it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.object2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ByteRBTreeMap$Submap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
