package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2DoubleAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Double2DoubleAVLTreeMap$Submap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2DoubleSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    double from;
    double field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleCollection values;
    final it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Double2DoubleAVLTreeMap$Submap(it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap arg0, double arg1, boolean arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2DoubleSortedMap.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2DoubleEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$SubmapIterator.nextEntry, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double get(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double put(double arg0, double arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double remove(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2DoubleSortedMap headMap(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2DoubleSortedMap tailMap(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2DoubleSortedMap subMap(double arg0, double arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.double2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2DoubleAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
