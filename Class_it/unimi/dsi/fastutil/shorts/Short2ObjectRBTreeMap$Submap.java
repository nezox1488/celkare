package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2ObjectRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Short2ObjectRBTreeMap$Submap extends it.unimi.dsi.fastutil.shorts.AbstractShort2ObjectSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    short from;
    short field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.shorts.ShortSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ObjectCollection values;
    final it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Short2ObjectRBTreeMap$Submap(it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap arg0, short arg1, boolean arg2, short arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShort2ObjectSortedMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet short2ObjectEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$SubmapIterator.nextEntry, java.util.Objects.equals
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(short arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Entry.value, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(short arg0, java.lang.Object arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ObjectSortedMap headMap(short arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ObjectSortedMap tailMap(short arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ObjectSortedMap subMap(short arg0, short arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.locateKey, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.firstEntry, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.locateKey, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap.lastEntry, it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short firstShortKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short lastShortKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet short2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.short2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ObjectRBTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
