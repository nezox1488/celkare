package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2LongAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2LongAVLTreeMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2LongSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Double2LongAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2LongSortedMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleComparators.asDoubleComparator
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongAVLTreeMap(it.unimi.dsi.fastutil.doubles.Double2LongMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongAVLTreeMap(it.unimi.dsi.fastutil.doubles.Double2LongSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongSortedMap.comparator, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongAVLTreeMap(double[] arg0, long[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongAVLTreeMap(double[] arg0, long[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(double arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Double.compare, it.unimi.dsi.fastutil.doubles.DoubleComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry findKey(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry locateKey(double arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long addTo(double arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long put(double arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry add(double arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long remove(double arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$ValueIterator.nextLong
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.entries, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.values, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long get(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2LongEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongSortedMap headMap(double arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongSortedMap tailMap(double arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongSortedMap subMap(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.keys, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.values, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.entries, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeDouble, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readDouble, java.io.ObjectInputStream.readLong, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.readTree, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.double2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
