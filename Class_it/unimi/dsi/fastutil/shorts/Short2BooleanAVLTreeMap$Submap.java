package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2BooleanAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Short2BooleanAVLTreeMap$Submap extends it.unimi.dsi.fastutil.shorts.AbstractShort2BooleanSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    short from;
    short field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.shorts.ShortSortedSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;
    final it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Short2BooleanAVLTreeMap$Submap(it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap arg0, short arg1, boolean arg2, short arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShort2BooleanSortedMap.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet short2BooleanEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean get(short arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean put(short arg0, boolean arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2BooleanSortedMap headMap(short arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2BooleanSortedMap tailMap(short arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2BooleanSortedMap subMap(short arg0, short arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.locateKey, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.locateKey, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short firstShortKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short lastShortKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet short2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.short2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
