package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2DoubleAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2DoubleAVLTreeMap extends it.unimi.dsi.fastutil.objects.AbstractObject2DoubleSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient java.util.Comparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Object2DoubleAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2DoubleSortedMap.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleAVLTreeMap(it.unimi.dsi.fastutil.objects.Object2DoubleMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleAVLTreeMap(it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleAVLTreeMap(java.lang.Object[] arg0, double[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleAVLTreeMap(java.lang.Object[] arg0, double[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Comparable.compareTo, java.util.Comparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry findKey(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry locateKey(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double addTo(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double put(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry add(java.lang.Object arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double removeDouble(java.lang.Object arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$ValueIterator.nextDouble, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.values, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double getDouble(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2DoubleEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.keys, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.values, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readDouble, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.readTree, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.object2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
