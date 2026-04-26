package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2ShortAVLTreeMap$Submap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Char2ShortAVLTreeMap$Submap extends it.unimi.dsi.fastutil.chars.AbstractChar2ShortSortedMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7046029254386353129;
    char from;
    char field8;
    boolean bottom;
    boolean top;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.chars.CharSortedSet keys;
    protected transient it.unimi.dsi.fastutil.shorts.ShortCollection values;
    final it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap this$0;

    // ========== МЕТОДЫ ==========

    public Char2ShortAVLTreeMap$Submap(it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap arg0, char arg1, boolean arg2, char arg3, boolean arg4) {
        // Байткод инструкций: 50
        // Строковые константы: "Start key (", ") is larger than end key (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2ShortSortedMap.<init>, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$SubmapIterator.nextEntry, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$SubmapIterator.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean method3(char arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet char2ShortEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(char arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.containsKey
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(short arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$SubmapIterator.nextEntry
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short get(char arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Entry.value, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short put(char arg0, short arg1) {
        // Байткод инструкций: 66
        // Строковые константы: "Key (", ") out of range [", "-" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.in, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.modified, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short remove(char arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.in, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.remove
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.modified, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$SubmapIterator.hasNext, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$SubmapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$SubmapIterator.<init>, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap$SubmapIterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.chars.CharComparator comparator() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ShortSortedMap headMap(char arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.from, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ShortSortedMap tailMap(char arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ShortSortedMap subMap(char arg0, char arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.<init>, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.compare и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.to, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Entry firstEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.locateKey, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Entry.next и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.bottom, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Entry lastEntry() {
        // Байткод инструкций: 53
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.locateKey, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.this$0, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.top, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.to
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char firstCharKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.firstEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char lastCharKey() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.lastEntry, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.char2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ShortAVLTreeMap$Submap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
