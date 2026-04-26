package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2BooleanRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2BooleanRBTreeMap extends it.unimi.dsi.fastutil.longs.AbstractLong2BooleanSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.longs.LongComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Long2BooleanRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2BooleanSortedMap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparators.asLongComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.storedComparator, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2BooleanRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2BooleanRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2BooleanRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2BooleanRBTreeMap(it.unimi.dsi.fastutil.longs.Long2BooleanMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2BooleanRBTreeMap(it.unimi.dsi.fastutil.longs.Long2BooleanSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanSortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2BooleanRBTreeMap(long[] arg0, boolean[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2BooleanRBTreeMap(long[] arg0, boolean[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(long arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Long.compare, it.unimi.dsi.fastutil.longs.LongComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry findKey(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry locateKey(long arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.dirPath, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean put(long arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry add(long arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(long arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.next, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$ValueIterator.nextBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.values, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean get(long arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long firstLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.lastEntry, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2BooleanEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2BooleanSortedMap headMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2BooleanSortedMap tailMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2BooleanSortedMap subMap(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.keys, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.values, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readBoolean, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.readTree, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.long2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
