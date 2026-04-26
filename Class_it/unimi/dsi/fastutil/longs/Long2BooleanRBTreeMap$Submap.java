package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2BooleanRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Long2BooleanRBTreeMap$Submap extends it.unimi.dsi.fastutil.longs.AbstractLong2BooleanSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    long from;
    long field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;
    final it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Long2BooleanRBTreeMap$Submap(it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap arg0, long arg1, boolean arg2, long arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2BooleanSortedMap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2BooleanEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean get(long arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.value, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean put(long arg0, boolean arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2BooleanSortedMap headMap(long arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2BooleanSortedMap tailMap(long arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2BooleanSortedMap subMap(long arg0, long arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.locateKey, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.locateKey, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.lastEntry, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long firstLongKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.long2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
