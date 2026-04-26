package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2ObjectAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2ObjectAVLTreeMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2ObjectSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ObjectCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Double2ObjectAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2ObjectSortedMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleComparators.asDoubleComparator
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectAVLTreeMap(it.unimi.dsi.fastutil.doubles.Double2ObjectMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectAVLTreeMap(it.unimi.dsi.fastutil.doubles.Double2ObjectSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectSortedMap.comparator, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectAVLTreeMap(double[] arg0, java.lang.Object[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ObjectAVLTreeMap(double[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(double arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Double.compare, it.unimi.dsi.fastutil.doubles.DoubleComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry findKey(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry locateKey(double arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(double arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry add(double arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(double arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.modified, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$ValueIterator.next, java.util.Objects.equals
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.entries, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.values, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(double arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2ObjectEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ObjectSortedMap headMap(double arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ObjectSortedMap tailMap(double arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ObjectSortedMap subMap(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.keys, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.values, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.entries, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeDouble, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readDouble, java.io.ObjectInputStream.readObject, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.readTree, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.double2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ObjectAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
