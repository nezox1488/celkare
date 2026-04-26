package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2LongAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Short2LongAVLTreeMap extends it.unimi.dsi.fastutil.shorts.AbstractShort2LongSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.shorts.ShortSortedSet keys;
    protected transient it.unimi.dsi.fastutil.longs.LongCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.shorts.ShortComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Short2LongAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShort2LongSortedMap.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortComparators.asShortComparator
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2LongAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2LongAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2LongAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2LongAVLTreeMap(it.unimi.dsi.fastutil.shorts.Short2LongMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2LongAVLTreeMap(it.unimi.dsi.fastutil.shorts.Short2LongSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongSortedMap.comparator, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2LongAVLTreeMap(short[] arg0, long[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2LongAVLTreeMap(short[] arg0, long[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(short arg0, short arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Short.compare, it.unimi.dsi.fastutil.shorts.ShortComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry findKey(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry locateKey(short arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long addTo(short arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long put(short arg0, long arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry add(short arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long remove(short arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$ValueIterator.nextLong
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.entries, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.values, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long get(short arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public short firstShortKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short lastShortKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet short2LongEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2LongSortedMap headMap(short arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2LongSortedMap tailMap(short arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2LongSortedMap subMap(short arg0, short arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.keys, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.values, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.entries, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeShort, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readShort, java.io.ObjectInputStream.readLong, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.readTree, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.ShortSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet short2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.short2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2LongAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
