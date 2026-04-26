package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2ByteAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Char2ByteAVLTreeMap extends it.unimi.dsi.fastutil.chars.AbstractChar2ByteSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.chars.CharSortedSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.chars.CharComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Char2ByteAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2ByteSortedMap.<init>, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharComparators.asCharComparator
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ByteAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ByteAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ByteAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ByteAVLTreeMap(it.unimi.dsi.fastutil.chars.Char2ByteMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ByteAVLTreeMap(it.unimi.dsi.fastutil.chars.Char2ByteSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteSortedMap.comparator, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ByteAVLTreeMap(char[] arg0, byte[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ByteAVLTreeMap(char[] arg0, byte[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(char arg0, char arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Character.compare, it.unimi.dsi.fastutil.chars.CharComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry findKey(char arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry locateKey(char arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte addTo(char arg0, byte arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte put(char arg0, byte arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry add(char arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.modified, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte remove(char arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.modified, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$ValueIterator.nextByte
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.entries, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.values, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(char arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte get(char arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char firstCharKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char lastCharKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet char2ByteEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ByteSortedMap headMap(char arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ByteSortedMap tailMap(char arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ByteSortedMap subMap(char arg0, char arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.keys, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.values, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.entries, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeChar, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readChar, java.io.ObjectInputStream.readByte, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.readTree, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.count, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.char2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
