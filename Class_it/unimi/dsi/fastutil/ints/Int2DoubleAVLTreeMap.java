package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2DoubleAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Int2DoubleAVLTreeMap extends it.unimi.dsi.fastutil.ints.AbstractInt2DoubleSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.ints.IntSortedSet keys;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.ints.IntComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Int2DoubleAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractInt2DoubleSortedMap.<init>, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntComparators.asIntComparator
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2DoubleAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2DoubleAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2DoubleAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2DoubleAVLTreeMap(it.unimi.dsi.fastutil.ints.Int2DoubleMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2DoubleAVLTreeMap(it.unimi.dsi.fastutil.ints.Int2DoubleSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleSortedMap.comparator, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2DoubleAVLTreeMap(int[] arg0, double[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2DoubleAVLTreeMap(int[] arg0, double[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Integer.compare, it.unimi.dsi.fastutil.ints.IntComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry findKey(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry locateKey(int arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double addTo(int arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double put(int arg0, double arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry add(int arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.modified, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double remove(int arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.modified, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$ValueIterator.nextDouble, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.entries, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.values, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double get(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int firstIntKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIntKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet int2DoubleEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2DoubleSortedMap headMap(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2DoubleSortedMap tailMap(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2DoubleSortedMap subMap(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.keys, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.values, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.entries, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readDouble, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.readTree, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet int2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.int2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2DoubleAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
