package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2ObjectAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2ObjectAVLTreeMap extends it.unimi.dsi.fastutil.objects.AbstractObject2ObjectSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ObjectCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient java.util.Comparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Object2ObjectAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2ObjectSortedMap.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectAVLTreeMap(it.unimi.dsi.fastutil.objects.Object2ObjectMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectAVLTreeMap(it.unimi.dsi.fastutil.objects.Object2ObjectSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectSortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectAVLTreeMap(java.lang.Object[] arg0, java.lang.Object[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectAVLTreeMap(java.lang.Object[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Comparable.compareTo, java.util.Comparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry findKey(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry locateKey(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry add(java.lang.Object arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$ValueIterator.next, java.util.Objects.equals
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.values, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2ObjectEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ObjectSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ObjectSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ObjectSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.keys, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.values, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readObject, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.readTree, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.object2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2ObjectAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
