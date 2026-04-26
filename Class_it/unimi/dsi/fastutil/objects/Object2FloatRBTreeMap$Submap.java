package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2FloatRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Object2FloatRBTreeMap$Submap extends it.unimi.dsi.fastutil.objects.AbstractObject2FloatSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    java.lang.Object from;
    java.lang.Object field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;
    final it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Object2FloatRBTreeMap$Submap(it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap arg0, java.lang.Object arg1, boolean arg2, java.lang.Object arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2FloatSortedMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2FloatEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$SubmapIterator.nextEntry, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getFloat(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.value, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float put(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float removeFloat(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.in, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.removeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.from, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.to, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.locateKey, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.locateKey, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.top, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.lastEntry, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.object2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
