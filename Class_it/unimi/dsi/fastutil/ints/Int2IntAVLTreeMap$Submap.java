package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2IntAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Int2IntAVLTreeMap$Submap extends it.unimi.dsi.fastutil.ints.AbstractInt2IntSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    int from;
    int field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.ints.IntSortedSet keys;
    protected transient it.unimi.dsi.fastutil.ints.IntCollection values;
    final it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Int2IntAVLTreeMap$Submap(it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap arg0, int arg1, boolean arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractInt2IntSortedMap.<init>, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet int2IntEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int get(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int put(int arg0, int arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.modified, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int remove(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.modified, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.ints.IntComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2IntSortedMap headMap(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2IntSortedMap tailMap(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2IntSortedMap subMap(int arg0, int arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.locateKey, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.locateKey, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int firstIntKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIntKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet int2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.int2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2IntAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
