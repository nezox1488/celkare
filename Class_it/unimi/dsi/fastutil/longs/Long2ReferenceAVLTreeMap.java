package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2ReferenceAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2ReferenceAVLTreeMap extends it.unimi.dsi.fastutil.longs.AbstractLong2ReferenceSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.longs.LongComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Long2ReferenceAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2ReferenceSortedMap.<init>, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparators.asLongComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ReferenceAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ReferenceAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ReferenceAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ReferenceAVLTreeMap(it.unimi.dsi.fastutil.longs.Long2ReferenceMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ReferenceAVLTreeMap(it.unimi.dsi.fastutil.longs.Long2ReferenceSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceSortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ReferenceAVLTreeMap(long[] arg0, java.lang.Object[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ReferenceAVLTreeMap(long[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(long arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Long.compare, it.unimi.dsi.fastutil.longs.LongComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry findKey(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry locateKey(long arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(long arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry add(long arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(long arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$ValueIterator.next
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.values, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(long arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long firstLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2ReferenceEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ReferenceSortedMap headMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ReferenceSortedMap tailMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ReferenceSortedMap subMap(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.keys, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.values, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readObject, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.readTree, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2ReferenceEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.long2ReferenceEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ReferenceAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
