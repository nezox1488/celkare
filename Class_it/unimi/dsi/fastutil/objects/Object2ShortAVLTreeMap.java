package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2ShortAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2ShortAVLTreeMap extends it.unimi.dsi.fastutil.objects.AbstractObject2ShortSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.shorts.ShortCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient java.util.Comparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Object2ShortAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2ShortSortedMap.<init>, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ShortAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ShortAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ShortAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ShortAVLTreeMap(it.unimi.dsi.fastutil.objects.Object2ShortMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ShortAVLTreeMap(it.unimi.dsi.fastutil.objects.Object2ShortSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortSortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ShortAVLTreeMap(java.lang.Object[] arg0, short[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ShortAVLTreeMap(java.lang.Object[] arg0, short[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Comparable.compareTo, java.util.Comparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry findKey(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry locateKey(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short addTo(java.lang.Object arg0, short arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short put(java.lang.Object arg0, short arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry add(java.lang.Object arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short removeShort(java.lang.Object arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsValue(short arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$ValueIterator.nextShort
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.values, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short getShort(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2ShortEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ShortSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ShortSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ShortSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.keys, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.values, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readShort, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.readTree, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.object2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ShortAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
