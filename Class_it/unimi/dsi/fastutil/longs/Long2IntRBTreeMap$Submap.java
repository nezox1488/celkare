package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2IntRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Long2IntRBTreeMap$Submap extends it.unimi.dsi.fastutil.longs.AbstractLong2IntSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    long from;
    long field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.ints.IntCollection values;
    final it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Long2IntRBTreeMap$Submap(it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap arg0, long arg1, boolean arg2, long arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2IntSortedMap.<init>, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2IntEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int get(long arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Entry.value, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int put(long arg0, int arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int remove(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2IntSortedMap headMap(long arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2IntSortedMap tailMap(long arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2IntSortedMap subMap(long arg0, long arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.locateKey, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.locateKey, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap.lastEntry, it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long firstLongKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.long2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2IntRBTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
