package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2ByteAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Float2ByteAVLTreeMap$Submap extends it.unimi.dsi.fastutil.floats.AbstractFloat2ByteSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    float from;
    float field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSortedSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;
    final it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Float2ByteAVLTreeMap$Submap(it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap arg0, float arg1, boolean arg2, float arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2ByteSortedMap.<init>, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(float arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet float2ByteEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte get(float arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte put(float arg0, byte arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.modified, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte remove(float arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.modified, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.floats.FloatComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2ByteSortedMap headMap(float arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2ByteSortedMap tailMap(float arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2ByteSortedMap subMap(float arg0, float arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.locateKey, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.locateKey, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float firstFloatKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float lastFloatKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.float2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ByteAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
