package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2ByteAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Double2ByteAVLTreeMap$Submap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2ByteSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    double from;
    double field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;
    final it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Double2ByteAVLTreeMap$Submap(it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap arg0, double arg1, boolean arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2ByteSortedMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2ByteEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte get(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte put(double arg0, byte arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte remove(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ByteSortedMap headMap(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ByteSortedMap tailMap(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ByteSortedMap subMap(double arg0, double arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.double2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ByteAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
