package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2ShortAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Int2ShortAVLTreeMap$Submap extends it.unimi.dsi.fastutil.ints.AbstractInt2ShortSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    int from;
    int field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.ints.IntSortedSet keys;
    protected transient it.unimi.dsi.fastutil.shorts.ShortCollection values;
    final it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Int2ShortAVLTreeMap$Submap(it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap arg0, int arg1, boolean arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractInt2ShortSortedMap.<init>, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet int2ShortEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(short arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short get(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short put(int arg0, short arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.modified, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short remove(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.modified, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.ints.IntComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2ShortSortedMap headMap(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2ShortSortedMap tailMap(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2ShortSortedMap subMap(int arg0, int arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.locateKey, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.locateKey, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int firstIntKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIntKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet int2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.int2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ShortAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
