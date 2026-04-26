package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2IntRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Float2IntRBTreeMap extends it.unimi.dsi.fastutil.floats.AbstractFloat2IntSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSortedSet keys;
    protected transient it.unimi.dsi.fastutil.ints.IntCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.floats.FloatComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Float2IntRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2IntSortedMap.<init>, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatComparators.asFloatComparator
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.storedComparator, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntRBTreeMap(it.unimi.dsi.fastutil.floats.Float2IntMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntRBTreeMap(it.unimi.dsi.fastutil.floats.Float2IntSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntSortedMap.comparator, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntRBTreeMap(float[] arg0, int[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2IntRBTreeMap(float[] arg0, int[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(float arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Float.compare, it.unimi.dsi.fastutil.floats.FloatComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry findKey(float arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.left, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry locateKey(float arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.left, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.dirPath, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int addTo(float arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int put(float arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry add(float arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.right, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.modified, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int remove(float arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.right, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.left, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.next, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.modified, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.key, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$ValueIterator.nextInt
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.entries, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.values, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int get(float arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float firstFloatKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.firstEntry, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float lastFloatKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.lastEntry, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet float2IntEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2IntSortedMap headMap(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2IntSortedMap tailMap(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2IntSortedMap subMap(float arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.keys, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.values, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.entries, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeFloat, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.key, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readFloat, java.io.ObjectInputStream.readInt, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.right, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.key, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.readTree, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.firstEntry, it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.float2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2IntRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
