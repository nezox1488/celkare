package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2BooleanRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Double2BooleanRBTreeMap$Submap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    double from;
    double field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;
    final it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Double2BooleanRBTreeMap$Submap(it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap arg0, double arg1, boolean arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2BooleanSortedMap.<init>, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2BooleanEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean get(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Entry.value, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean put(double arg0, boolean arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2BooleanSortedMap headMap(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2BooleanSortedMap tailMap(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2BooleanSortedMap subMap(double arg0, double arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap.lastEntry, it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.double2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2BooleanRBTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
