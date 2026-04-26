package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2LongRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2LongRBTreeMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2LongSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Double2LongRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2LongSortedMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleComparators.asDoubleComparator
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.storedComparator, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongRBTreeMap(it.unimi.dsi.fastutil.doubles.Double2LongMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongRBTreeMap(it.unimi.dsi.fastutil.doubles.Double2LongSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongSortedMap.comparator, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongRBTreeMap(double[] arg0, long[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongRBTreeMap(double[] arg0, long[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(double arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Double.compare, it.unimi.dsi.fastutil.doubles.DoubleComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry findKey(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.left, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry locateKey(double arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.left, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.dirPath, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long addTo(double arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long put(double arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry add(double arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.right, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long remove(double arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.right, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.left, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.next, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$ValueIterator.nextLong
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.entries, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.values, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long get(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.lastEntry, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2LongEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongSortedMap headMap(double arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongSortedMap tailMap(double arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongSortedMap subMap(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.keys, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.values, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.entries, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeDouble, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readDouble, java.io.ObjectInputStream.readLong, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.right, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.readTree, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.double2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
