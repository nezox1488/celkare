package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2ShortRBTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Byte2ShortRBTreeMap$Submap extends it.unimi.dsi.fastutil.bytes.AbstractByte2ShortSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    byte from;
    byte field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.bytes.ByteSortedSet keys;
    protected transient it.unimi.dsi.fastutil.shorts.ShortCollection values;
    final it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Byte2ShortRBTreeMap$Submap(it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap arg0, byte arg1, boolean arg2, byte arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2ShortSortedMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.from, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.to, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(byte arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.from, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.top, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet byte2ShortEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(byte arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.in, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(short arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short get(byte arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.in, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Entry.value, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short put(byte arg0, short arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.modified, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.from, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short remove(byte arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.in, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.modified, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.bytes.ByteComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ShortSortedMap headMap(byte arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.top, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.from, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ShortSortedMap tailMap(byte arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.to, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.top, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ShortSortedMap subMap(byte arg0, byte arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.top, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.to, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.locateKey, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.bottom, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.firstEntry, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.locateKey, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.this$0, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.top, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap.lastEntry, it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte firstByteKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte lastByteKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.byte2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ShortRBTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
