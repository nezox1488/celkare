package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2DoubleRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2DoubleRBTreeMap extends it.unimi.dsi.fastutil.objects.AbstractObject2DoubleSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient java.util.Comparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Object2DoubleRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2DoubleSortedMap.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.storedComparator, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleRBTreeMap(it.unimi.dsi.fastutil.objects.Object2DoubleMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleRBTreeMap(it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleRBTreeMap(java.lang.Object[] arg0, double[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleRBTreeMap(java.lang.Object[] arg0, double[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Comparable.compareTo, java.util.Comparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry findKey(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry locateKey(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.dirPath, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double addTo(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double put(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry add(java.lang.Object arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double removeDouble(java.lang.Object arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.next, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$ValueIterator.nextDouble, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.values, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double getDouble(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.lastEntry, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2DoubleEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.keys, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.values, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readDouble, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.readTree, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.object2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
