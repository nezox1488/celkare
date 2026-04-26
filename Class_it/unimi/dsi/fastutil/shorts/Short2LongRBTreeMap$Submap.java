package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2LongRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Short2LongRBTreeMap$Submap extends it.unimi.dsi.fastutil.shorts.AbstractShort2LongSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    short from;
    short field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.shorts.ShortSortedSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;
    final it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Short2LongRBTreeMap$Submap(it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap arg0, short arg1, boolean arg2, short arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShort2LongSortedMap.<init>, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet short2LongEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long get(short arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Entry.value, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long put(short arg0, long arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long remove(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2LongSortedMap headMap(short arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2LongSortedMap tailMap(short arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2LongSortedMap subMap(short arg0, short arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.locateKey, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.firstEntry, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.locateKey, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap.lastEntry, it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short firstShortKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short lastShortKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet short2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.short2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongRBTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
