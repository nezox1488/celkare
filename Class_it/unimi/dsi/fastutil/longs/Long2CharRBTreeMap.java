package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/Long2CharRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Long2CharRBTreeMap extends it.unimi.dsi.fastutil.longs.AbstractLong2CharSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.longs.LongSortedSet keys;
    protected transient it.unimi.dsi.fastutil.chars.CharCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.longs.LongComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Long2CharRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLong2CharSortedMap.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparators.asLongComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.storedComparator, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharRBTreeMap(it.unimi.dsi.fastutil.longs.Long2CharMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharRBTreeMap(it.unimi.dsi.fastutil.longs.Long2CharSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharSortedMap.comparator, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharRBTreeMap(long[] arg0, char[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Long2CharRBTreeMap(long[] arg0, char[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(long arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Long.compare, it.unimi.dsi.fastutil.longs.LongComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry findKey(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry locateKey(long arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.dirPath, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char addTo(long arg0, char arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char put(long arg0, char arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry add(long arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char remove(long arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.compare, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.left, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.next, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.modified, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean containsValue(char arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$ValueIterator.nextChar
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.values, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char get(long arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.defRetValue, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public long firstLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLongKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.lastEntry, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet long2CharEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2CharSortedMap headMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2CharSortedMap tailMap(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2CharSortedMap subMap(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.keys, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.values, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.entries, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeLong, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readLong, java.io.ObjectInputStream.readChar, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.right, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.key, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.readTree, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.count, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.tree, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.firstEntry, it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet long2CharEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.long2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2CharRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
