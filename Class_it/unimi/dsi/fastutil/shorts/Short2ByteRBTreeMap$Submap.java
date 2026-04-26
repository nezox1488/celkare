package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2ByteRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Short2ByteRBTreeMap$Submap extends it.unimi.dsi.fastutil.shorts.AbstractShort2ByteSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    short from;
    short field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.shorts.ShortSortedSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;
    final it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Short2ByteRBTreeMap$Submap(it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap arg0, short arg1, boolean arg2, short arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShort2ByteSortedMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet short2ByteEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte get(short arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Entry.value, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte put(short arg0, byte arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte remove(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ByteSortedMap headMap(short arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ByteSortedMap tailMap(short arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ByteSortedMap subMap(short arg0, short arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.locateKey, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.firstEntry, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.locateKey, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap.lastEntry, it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short firstShortKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short lastShortKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet short2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.short2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteRBTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
