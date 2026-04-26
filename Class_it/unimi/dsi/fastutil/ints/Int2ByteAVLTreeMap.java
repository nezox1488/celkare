package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2ByteAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Int2ByteAVLTreeMap extends it.unimi.dsi.fastutil.ints.AbstractInt2ByteSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.ints.IntSortedSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.ints.IntComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Int2ByteAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractInt2ByteSortedMap.<init>, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntComparators.asIntComparator
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ByteAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ByteAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ByteAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ByteAVLTreeMap(it.unimi.dsi.fastutil.ints.Int2ByteMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ByteAVLTreeMap(it.unimi.dsi.fastutil.ints.Int2ByteSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteSortedMap.comparator, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ByteAVLTreeMap(int[] arg0, byte[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ByteAVLTreeMap(int[] arg0, byte[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Integer.compare, it.unimi.dsi.fastutil.ints.IntComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry findKey(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry locateKey(int arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte addTo(int arg0, byte arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte put(int arg0, byte arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry add(int arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.modified, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte remove(int arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.modified, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$ValueIterator.nextByte
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.entries, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.values, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte get(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int firstIntKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIntKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet int2ByteEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2ByteSortedMap headMap(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2ByteSortedMap tailMap(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2ByteSortedMap subMap(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.keys, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.values, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.entries, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readByte, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.readTree, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet int2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.int2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ByteAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
