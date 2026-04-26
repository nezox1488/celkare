package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2ShortRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2ShortRBTreeMap extends it.unimi.dsi.fastutil.longs.AbstractLong2ShortSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.shorts.ShortCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.longs.LongComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Long2ShortRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2ShortSortedMap.<init>, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparators.asLongComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.storedComparator, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortRBTreeMap(it.unimi.dsi.fastutil.longs.Long2ShortMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortRBTreeMap(it.unimi.dsi.fastutil.longs.Long2ShortSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortSortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortRBTreeMap(long[] arg0, short[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2ShortRBTreeMap(long[] arg0, short[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(long arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Long.compare, it.unimi.dsi.fastutil.longs.LongComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry findKey(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry locateKey(long arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.dirPath, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short addTo(long arg0, short arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short put(long arg0, short arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry add(long arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short remove(long arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.next, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsValue(short arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$ValueIterator.nextShort
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.values, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short get(long arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long firstLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.lastEntry, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2ShortEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ShortSortedMap headMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ShortSortedMap tailMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ShortSortedMap subMap(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.keys, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.values, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readShort, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.readTree, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2ShortEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.long2ShortEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2ShortRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
