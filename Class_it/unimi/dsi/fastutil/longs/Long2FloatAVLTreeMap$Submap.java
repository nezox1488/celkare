package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2FloatAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Long2FloatAVLTreeMap$Submap extends it.unimi.dsi.fastutil.longs.AbstractLong2FloatSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    long from;
    long field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;
    final it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Long2FloatAVLTreeMap$Submap(it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap arg0, long arg1, boolean arg2, long arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2FloatSortedMap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2FloatEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$SubmapIterator.nextEntry, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float get(long arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float put(long arg0, float arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float remove(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatSortedMap headMap(long arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatSortedMap tailMap(long arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatSortedMap subMap(long arg0, long arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.locateKey, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.locateKey, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long firstLongKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.long2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
