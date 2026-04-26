package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2CharAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Int2CharAVLTreeMap extends it.unimi.dsi.fastutil.ints.AbstractInt2CharSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.ints.IntSortedSet keys;
    protected transient it.unimi.dsi.fastutil.chars.CharCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.ints.IntComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Int2CharAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractInt2CharSortedMap.<init>, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntComparators.asIntComparator
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2CharAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2CharAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2CharAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2CharAVLTreeMap(it.unimi.dsi.fastutil.ints.Int2CharMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2CharAVLTreeMap(it.unimi.dsi.fastutil.ints.Int2CharSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharSortedMap.comparator, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.<init>, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2CharAVLTreeMap(int[] arg0, char[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2CharAVLTreeMap(int[] arg0, char[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Integer.compare, it.unimi.dsi.fastutil.ints.IntComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry findKey(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry locateKey(int arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char addTo(int arg0, char arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char put(int arg0, char arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry add(int arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.modified, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char remove(int arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.compare, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.modified, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean containsValue(char arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$ValueIterator.nextChar
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.entries, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.values, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char get(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int firstIntKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIntKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet int2CharEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2CharSortedMap headMap(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2CharSortedMap tailMap(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2CharSortedMap subMap(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.keys, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.values, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.entries, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readChar, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.readTree, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.count, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet int2CharEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.int2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2CharAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
