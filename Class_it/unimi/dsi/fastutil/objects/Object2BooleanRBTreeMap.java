package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2BooleanRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2BooleanRBTreeMap extends it.unimi.dsi.fastutil.objects.AbstractObject2BooleanSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient java.util.Comparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Object2BooleanRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2BooleanSortedMap.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.storedComparator, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanRBTreeMap(it.unimi.dsi.fastutil.objects.Object2BooleanMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanRBTreeMap(it.unimi.dsi.fastutil.objects.Object2BooleanSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanSortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanRBTreeMap(java.lang.Object[] arg0, boolean[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanRBTreeMap(java.lang.Object[] arg0, boolean[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Comparable.compareTo, java.util.Comparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry findKey(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry locateKey(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.dirPath, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean put(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry add(java.lang.Object arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean removeBoolean(java.lang.Object arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.next, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$ValueIterator.nextBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.values, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getBoolean(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.lastEntry, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2BooleanEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2BooleanSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2BooleanSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2BooleanSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.keys, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.values, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readBoolean, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.readTree, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.object2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
