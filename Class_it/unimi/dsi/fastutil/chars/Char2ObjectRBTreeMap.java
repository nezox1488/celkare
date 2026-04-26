package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2ObjectRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Char2ObjectRBTreeMap extends it.unimi.dsi.fastutil.chars.AbstractChar2ObjectSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.chars.CharSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ObjectCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.chars.CharComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Char2ObjectRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2ObjectSortedMap.<init>, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharComparators.asCharComparator
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.storedComparator, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ObjectRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ObjectRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ObjectRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ObjectRBTreeMap(it.unimi.dsi.fastutil.chars.Char2ObjectMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ObjectRBTreeMap(it.unimi.dsi.fastutil.chars.Char2ObjectSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectSortedMap.comparator, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ObjectRBTreeMap(char[] arg0, java.lang.Object[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ObjectRBTreeMap(char[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(char arg0, char arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Character.compare, it.unimi.dsi.fastutil.chars.CharComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry findKey(char arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.left, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry locateKey(char arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.left, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.dirPath, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry add(char arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.right, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.modified, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.count, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(char arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.right, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.left, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.next, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.modified, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.key, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$ValueIterator.next, java.util.Objects.equals
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.count, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.entries, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.values, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(char arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(char arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char firstCharKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.firstEntry, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char lastCharKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.lastEntry, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet char2ObjectEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ObjectSortedMap headMap(char arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ObjectSortedMap tailMap(char arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ObjectSortedMap subMap(char arg0, char arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.keys, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.values, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.entries, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.count, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeChar, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.count, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.key, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readChar, java.io.ObjectInputStream.readObject, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.right, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.key, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.readTree, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.count, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.firstEntry, it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.char2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ObjectRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
