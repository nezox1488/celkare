package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2FloatRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2FloatRBTreeMap extends it.unimi.dsi.fastutil.objects.AbstractObject2FloatSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient java.util.Comparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Object2FloatRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2FloatSortedMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.storedComparator, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatRBTreeMap(it.unimi.dsi.fastutil.objects.Object2FloatMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatRBTreeMap(it.unimi.dsi.fastutil.objects.Object2FloatSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatSortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatRBTreeMap(java.lang.Object[] arg0, float[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatRBTreeMap(java.lang.Object[] arg0, float[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Comparable.compareTo, java.util.Comparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry findKey(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry locateKey(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.dirPath, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float addTo(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float put(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry add(java.lang.Object arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float removeFloat(java.lang.Object arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.next, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$ValueIterator.nextFloat, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.values, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getFloat(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.lastEntry, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2FloatEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.keys, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.values, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readFloat, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.readTree, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.count, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.object2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
