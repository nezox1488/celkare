package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2IntAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2IntAVLTreeMap extends it.unimi.dsi.fastutil.objects.AbstractObject2IntSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.ints.IntCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient java.util.Comparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Object2IntAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2IntSortedMap.<init>, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntAVLTreeMap(it.unimi.dsi.fastutil.objects.Object2IntMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntAVLTreeMap(it.unimi.dsi.fastutil.objects.Object2IntSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntSortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntAVLTreeMap(java.lang.Object[] arg0, int[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntAVLTreeMap(java.lang.Object[] arg0, int[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Comparable.compareTo, java.util.Comparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry findKey(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry locateKey(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int addTo(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int put(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry add(java.lang.Object arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int removeInt(java.lang.Object arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$ValueIterator.nextInt
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.values, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getInt(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2IntEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2IntSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2IntSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2IntSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.keys, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.values, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readInt, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.readTree, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.object2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
