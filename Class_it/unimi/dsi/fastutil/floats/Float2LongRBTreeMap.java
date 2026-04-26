package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2LongRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Float2LongRBTreeMap extends it.unimi.dsi.fastutil.floats.AbstractFloat2LongSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSortedSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.floats.FloatComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Float2LongRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2LongSortedMap.<init>, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatComparators.asFloatComparator
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.storedComparator, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongRBTreeMap(it.unimi.dsi.fastutil.floats.Float2LongMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongRBTreeMap(it.unimi.dsi.fastutil.floats.Float2LongSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongSortedMap.comparator, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongRBTreeMap(float[] arg0, long[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2LongRBTreeMap(float[] arg0, long[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(float arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Float.compare, it.unimi.dsi.fastutil.floats.FloatComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry findKey(float arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.left, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry locateKey(float arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.left, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.dirPath, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long addTo(float arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long put(float arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry add(float arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.right, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.modified, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long remove(float arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.right, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.left, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.next, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.modified, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.key, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$ValueIterator.nextLong
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.entries, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.values, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long get(float arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float firstFloatKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.firstEntry, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float lastFloatKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.lastEntry, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet float2LongEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2LongSortedMap headMap(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2LongSortedMap tailMap(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2LongSortedMap subMap(float arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.keys, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.values, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.entries, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeFloat, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.key, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readFloat, java.io.ObjectInputStream.readLong, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.right, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.key, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.readTree, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.firstEntry, it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.float2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2LongRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
