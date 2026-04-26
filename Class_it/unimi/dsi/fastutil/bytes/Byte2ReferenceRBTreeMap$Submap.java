package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2ReferenceRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Byte2ReferenceRBTreeMap$Submap extends it.unimi.dsi.fastutil.bytes.AbstractByte2ReferenceSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    byte from;
    byte field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.bytes.ByteSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceCollection values;
    final it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Byte2ReferenceRBTreeMap$Submap(it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap arg0, byte arg1, boolean arg2, byte arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2ReferenceSortedMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.from, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.to, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(byte arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.from, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet byte2ReferenceEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(byte arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.in, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(byte arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.in, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Entry.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(byte arg0, java.lang.Object arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.modified, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.from, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(byte arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.in, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.modified, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.bytes.ByteComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ReferenceSortedMap headMap(byte arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.from, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ReferenceSortedMap tailMap(byte arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.to, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ReferenceSortedMap subMap(byte arg0, byte arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.to, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.locateKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.firstEntry, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.locateKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.top, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap.lastEntry, it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte firstByteKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte lastByteKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2ReferenceEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.byte2ReferenceEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceRBTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
