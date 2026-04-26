package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2LongAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Short2LongAVLTreeMap$Submap extends it.unimi.dsi.fastutil.shorts.AbstractShort2LongSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    short from;
    short field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.shorts.ShortSortedSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;
    final it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Short2LongAVLTreeMap$Submap(it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap arg0, short arg1, boolean arg2, short arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShort2LongSortedMap.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet short2LongEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long get(short arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long put(short arg0, long arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long remove(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2LongSortedMap headMap(short arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2LongSortedMap tailMap(short arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2LongSortedMap subMap(short arg0, short arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.locateKey, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.locateKey, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short firstShortKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short lastShortKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet short2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.short2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
