package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2FloatAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2FloatAVLTreeMap extends it.unimi.dsi.fastutil.objects.AbstractObject2FloatSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient java.util.Comparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Object2FloatAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2FloatSortedMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatAVLTreeMap(it.unimi.dsi.fastutil.objects.Object2FloatMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatAVLTreeMap(it.unimi.dsi.fastutil.objects.Object2FloatSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatSortedMap.comparator, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatAVLTreeMap(java.lang.Object[] arg0, float[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatAVLTreeMap(java.lang.Object[] arg0, float[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Comparable.compareTo, java.util.Comparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry findKey(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry locateKey(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float addTo(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float put(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry add(java.lang.Object arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float removeFloat(java.lang.Object arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.compare, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.modified, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$ValueIterator.nextFloat, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.values, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getFloat(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2FloatEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.keys, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.values, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.entries, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readFloat, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.readTree, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.count, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.tree, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.object2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
