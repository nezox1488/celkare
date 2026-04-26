package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2ByteAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2ByteAVLTreeMap extends it.unimi.dsi.fastutil.longs.AbstractLong2ByteSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.longs.LongComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Long2ByteAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2ByteSortedMap.<init>, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparators.asLongComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteAVLTreeMap(it.unimi.dsi.fastutil.longs.Long2ByteMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteAVLTreeMap(it.unimi.dsi.fastutil.longs.Long2ByteSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteSortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteAVLTreeMap(long[] arg0, byte[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ByteAVLTreeMap(long[] arg0, byte[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(long arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Long.compare, it.unimi.dsi.fastutil.longs.LongComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry findKey(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry locateKey(long arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte addTo(long arg0, byte arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte put(long arg0, byte arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry add(long arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte remove(long arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$ValueIterator.nextByte
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.values, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte get(long arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long firstLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2ByteEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ByteSortedMap headMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ByteSortedMap tailMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ByteSortedMap subMap(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.keys, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.values, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readByte, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.readTree, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.long2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ByteAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
