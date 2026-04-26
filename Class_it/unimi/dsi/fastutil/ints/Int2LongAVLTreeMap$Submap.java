package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2LongAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Int2LongAVLTreeMap$Submap extends it.unimi.dsi.fastutil.ints.AbstractInt2LongSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    int from;
    int field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.ints.IntSortedSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;
    final it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Int2LongAVLTreeMap$Submap(it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap arg0, int arg1, boolean arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractInt2LongSortedMap.<init>, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet int2LongEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long get(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long put(int arg0, long arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.modified, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long remove(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.modified, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.ints.IntComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2LongSortedMap headMap(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2LongSortedMap tailMap(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2LongSortedMap subMap(int arg0, int arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.locateKey, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.locateKey, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int firstIntKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIntKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet int2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.int2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
