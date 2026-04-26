package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2LongRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Double2LongRBTreeMap$Submap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2LongSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    double from;
    double field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;
    final it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Double2LongRBTreeMap$Submap(it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap arg0, double arg1, boolean arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2LongSortedMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2LongEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long get(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.value, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long put(double arg0, long arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long remove(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongSortedMap headMap(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongSortedMap tailMap(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongSortedMap subMap(double arg0, double arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.lastEntry, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.double2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
