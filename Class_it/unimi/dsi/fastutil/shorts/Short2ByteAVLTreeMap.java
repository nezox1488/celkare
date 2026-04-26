package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2ByteAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Short2ByteAVLTreeMap extends it.unimi.dsi.fastutil.shorts.AbstractShort2ByteSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.shorts.ShortSortedSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.shorts.ShortComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Short2ByteAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShort2ByteSortedMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortComparators.asShortComparator
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ByteAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ByteAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ByteAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ByteAVLTreeMap(it.unimi.dsi.fastutil.shorts.Short2ByteMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ByteAVLTreeMap(it.unimi.dsi.fastutil.shorts.Short2ByteSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteSortedMap.comparator, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ByteAVLTreeMap(short[] arg0, byte[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ByteAVLTreeMap(short[] arg0, byte[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(short arg0, short arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Short.compare, it.unimi.dsi.fastutil.shorts.ShortComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry findKey(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry locateKey(short arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte addTo(short arg0, byte arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte put(short arg0, byte arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry add(short arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte remove(short arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$ValueIterator.nextByte
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.entries, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.values, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte get(short arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short firstShortKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short lastShortKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet short2ByteEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ByteSortedMap headMap(short arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ByteSortedMap tailMap(short arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ByteSortedMap subMap(short arg0, short arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.keys, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.values, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.entries, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeShort, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readShort, java.io.ObjectInputStream.readByte, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.readTree, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.ShortSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet short2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.short2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ByteAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
