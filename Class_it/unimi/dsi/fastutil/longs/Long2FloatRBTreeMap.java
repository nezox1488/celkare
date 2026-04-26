package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2FloatRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2FloatRBTreeMap extends it.unimi.dsi.fastutil.longs.AbstractLong2FloatSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.longs.LongComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Long2FloatRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2FloatSortedMap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparators.asLongComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.storedComparator, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatRBTreeMap(it.unimi.dsi.fastutil.longs.Long2FloatMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatRBTreeMap(it.unimi.dsi.fastutil.longs.Long2FloatSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatSortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatRBTreeMap(long[] arg0, float[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2FloatRBTreeMap(long[] arg0, float[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(long arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Long.compare, it.unimi.dsi.fastutil.longs.LongComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry findKey(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry locateKey(long arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.dirPath, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float addTo(long arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float put(long arg0, float arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry add(long arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float remove(long arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.next, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$ValueIterator.nextFloat, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.values, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float get(long arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public long firstLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.lastEntry, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2FloatEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatSortedMap headMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatSortedMap tailMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatSortedMap subMap(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.keys, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.values, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readFloat, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.readTree, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.long2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2FloatRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
