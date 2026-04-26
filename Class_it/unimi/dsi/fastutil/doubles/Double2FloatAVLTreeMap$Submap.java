package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2FloatAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Double2FloatAVLTreeMap$Submap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2FloatSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    double from;
    double field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;
    final it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Double2FloatAVLTreeMap$Submap(it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap arg0, double arg1, boolean arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2FloatSortedMap.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2FloatEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$SubmapIterator.nextEntry, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float get(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float put(double arg0, float arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float remove(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2FloatSortedMap headMap(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2FloatSortedMap tailMap(double arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2FloatSortedMap subMap(double arg0, double arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.locateKey, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.double2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2FloatAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
