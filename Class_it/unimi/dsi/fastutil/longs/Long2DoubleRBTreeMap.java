package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2DoubleRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2DoubleRBTreeMap extends it.unimi.dsi.fastutil.longs.AbstractLong2DoubleSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.longs.LongComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Long2DoubleRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2DoubleSortedMap.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparators.asLongComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.storedComparator, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2DoubleRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2DoubleRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2DoubleRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2DoubleRBTreeMap(it.unimi.dsi.fastutil.longs.Long2DoubleMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2DoubleRBTreeMap(it.unimi.dsi.fastutil.longs.Long2DoubleSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleSortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2DoubleRBTreeMap(long[] arg0, double[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2DoubleRBTreeMap(long[] arg0, double[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(long arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Long.compare, it.unimi.dsi.fastutil.longs.LongComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry findKey(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry locateKey(long arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.dirPath, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double addTo(long arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double put(long arg0, double arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry add(long arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double remove(long arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.next, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$ValueIterator.nextDouble, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.values, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double get(long arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long firstLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.lastEntry, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2DoubleEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2DoubleSortedMap headMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2DoubleSortedMap tailMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2DoubleSortedMap subMap(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.keys, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.values, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readDouble, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.readTree, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.long2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
