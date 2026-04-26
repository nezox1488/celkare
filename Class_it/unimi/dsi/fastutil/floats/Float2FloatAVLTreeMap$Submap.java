package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2FloatAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Float2FloatAVLTreeMap$Submap extends it.unimi.dsi.fastutil.floats.AbstractFloat2FloatSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    float from;
    float field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSortedSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;
    final it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Float2FloatAVLTreeMap$Submap(it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap arg0, float arg1, boolean arg2, float arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2FloatSortedMap.<init>, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(float arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet float2FloatEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$SubmapIterator.nextEntry, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float get(float arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float put(float arg0, float arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.modified, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float remove(float arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.modified, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.floats.FloatComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2FloatSortedMap headMap(float arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2FloatSortedMap tailMap(float arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2FloatSortedMap subMap(float arg0, float arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.locateKey, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.locateKey, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float firstFloatKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float lastFloatKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.float2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2FloatAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
