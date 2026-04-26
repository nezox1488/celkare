package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2DoubleRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Byte2DoubleRBTreeMap extends it.unimi.dsi.fastutil.bytes.AbstractByte2DoubleSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.bytes.ByteSortedSet keys;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.bytes.ByteComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Byte2DoubleRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2DoubleSortedMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteComparators.asByteComparator
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.storedComparator, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2DoubleRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2DoubleRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2DoubleRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2DoubleRBTreeMap(it.unimi.dsi.fastutil.bytes.Byte2DoubleMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2DoubleRBTreeMap(it.unimi.dsi.fastutil.bytes.Byte2DoubleSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleSortedMap.comparator, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2DoubleRBTreeMap(byte[] arg0, double[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2DoubleRBTreeMap(byte[] arg0, double[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(byte arg0, byte arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Byte.compare, it.unimi.dsi.fastutil.bytes.ByteComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry findKey(byte arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.left, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry locateKey(byte arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.left, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.dirPath, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double addTo(byte arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double put(byte arg0, double arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry add(byte arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.right, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.modified, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double remove(byte arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.right, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.left, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.next, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.modified, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.key, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$ValueIterator.nextDouble, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.entries, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.values, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(byte arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double get(byte arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public byte firstByteKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.firstEntry, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte lastByteKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.lastEntry, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet byte2DoubleEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2DoubleSortedMap headMap(byte arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2DoubleSortedMap tailMap(byte arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2DoubleSortedMap subMap(byte arg0, byte arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.keys, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.values, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.entries, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeByte, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.key, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readByte, java.io.ObjectInputStream.readDouble, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.right, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.key, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.readTree, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.firstEntry, it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.byte2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
