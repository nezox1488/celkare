package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2LongRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Object2LongRBTreeMap$Submap extends it.unimi.dsi.fastutil.objects.AbstractObject2LongSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    java.lang.Object from;
    java.lang.Object field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;
    final it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Object2LongRBTreeMap$Submap(it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap arg0, java.lang.Object arg1, boolean arg2, java.lang.Object arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2LongSortedMap.<init>, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2LongEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getLong(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry.value, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long put(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long removeLong(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.removeLong
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.locateKey, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.locateKey, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap.lastEntry, it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.object2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongRBTreeMap$Submap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
