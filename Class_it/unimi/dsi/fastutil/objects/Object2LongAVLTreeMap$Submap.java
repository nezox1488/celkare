package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2LongAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Object2LongAVLTreeMap$Submap extends it.unimi.dsi.fastutil.objects.AbstractObject2LongSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    java.lang.Object from;
    java.lang.Object field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;
    final it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Object2LongAVLTreeMap$Submap(it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap arg0, java.lang.Object arg1, boolean arg2, java.lang.Object arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2LongSortedMap.<init>, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2LongEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getLong(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long put(java.lang.Object arg0, long arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long removeLong(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.removeLong
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.locateKey, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.locateKey, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.object2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2LongAVLTreeMap$Submap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
