package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2BooleanAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2BooleanAVLTreeMap extends it.unimi.dsi.fastutil.longs.AbstractLong2BooleanSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.longs.LongComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Long2BooleanAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2BooleanSortedMap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparators.asLongComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2BooleanAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2BooleanAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2BooleanAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2BooleanAVLTreeMap(it.unimi.dsi.fastutil.longs.Long2BooleanMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2BooleanAVLTreeMap(it.unimi.dsi.fastutil.longs.Long2BooleanSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanSortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2BooleanAVLTreeMap(long[] arg0, boolean[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2BooleanAVLTreeMap(long[] arg0, boolean[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(long arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Long.compare, it.unimi.dsi.fastutil.longs.LongComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry findKey(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry locateKey(long arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean put(long arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry add(long arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(long arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$ValueIterator.nextBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.values, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean get(long arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long firstLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2BooleanEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2BooleanSortedMap headMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2BooleanSortedMap tailMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2BooleanSortedMap subMap(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.keys, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.values, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readBoolean, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.readTree, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.long2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2BooleanAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
