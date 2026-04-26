package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2ObjectAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Float2ObjectAVLTreeMap$Submap extends it.unimi.dsi.fastutil.floats.AbstractFloat2ObjectSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    float from;
    float field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ObjectCollection values;
    final it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Float2ObjectAVLTreeMap$Submap(it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap arg0, float arg1, boolean arg2, float arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2ObjectSortedMap.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(float arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet float2ObjectEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$SubmapIterator.nextEntry, java.util.Objects.equals
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(float arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(float arg0, java.lang.Object arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.modified, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(float arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.modified, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.floats.FloatComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2ObjectSortedMap headMap(float arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2ObjectSortedMap tailMap(float arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2ObjectSortedMap subMap(float arg0, float arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.locateKey, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.locateKey, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float firstFloatKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float lastFloatKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.float2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
