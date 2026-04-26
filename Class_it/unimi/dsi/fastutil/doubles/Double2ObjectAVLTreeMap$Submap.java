package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2ObjectAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Double2ObjectAVLTreeMap$Submap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2ObjectSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    double from;
    double field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ObjectCollection values;
    final it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Double2ObjectAVLTreeMap$Submap(it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap arg0, double arg1, boolean arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2ObjectSortedMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2ObjectEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$SubmapIterator.nextEntry, java.util.Objects.equals
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(double arg0, java.lang.Object arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ObjectSortedMap headMap(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ObjectSortedMap tailMap(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ObjectSortedMap subMap(double arg0, double arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.double2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
