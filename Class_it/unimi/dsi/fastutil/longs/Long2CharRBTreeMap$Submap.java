package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2CharRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Long2CharRBTreeMap$Submap extends it.unimi.dsi.fastutil.longs.AbstractLong2CharSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    long from;
    long field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.chars.CharCollection values;
    final it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Long2CharRBTreeMap$Submap(it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap arg0, long arg1, boolean arg2, long arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2CharSortedMap.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2CharEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(char arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char get(long arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.value, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char put(long arg0, char arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char remove(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2CharSortedMap headMap(long arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2CharSortedMap tailMap(long arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2CharSortedMap subMap(long arg0, long arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.locateKey, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.locateKey, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.lastEntry, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long firstLongKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2CharEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.long2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
