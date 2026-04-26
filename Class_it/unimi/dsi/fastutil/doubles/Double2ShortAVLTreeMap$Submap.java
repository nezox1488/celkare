package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2ShortAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Double2ShortAVLTreeMap$Submap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2ShortSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    double from;
    double field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.shorts.ShortCollection values;
    final it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Double2ShortAVLTreeMap$Submap(it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap arg0, double arg1, boolean arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2ShortSortedMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2ShortEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(short arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short get(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short put(double arg0, short arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short remove(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ShortSortedMap headMap(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ShortSortedMap tailMap(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ShortSortedMap subMap(double arg0, double arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.double2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ShortAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
