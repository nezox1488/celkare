package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2DoubleRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Long2DoubleRBTreeMap$Submap extends it.unimi.dsi.fastutil.longs.AbstractLong2DoubleSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    long from;
    long field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleCollection values;
    final it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Long2DoubleRBTreeMap$Submap(it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap arg0, long arg1, boolean arg2, long arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2DoubleSortedMap.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2DoubleEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$SubmapIterator.nextEntry, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double get(long arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.value, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double put(long arg0, double arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double remove(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2DoubleSortedMap headMap(long arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2DoubleSortedMap tailMap(long arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2DoubleSortedMap subMap(long arg0, long arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.locateKey, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.locateKey, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.lastEntry, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long firstLongKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.long2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
