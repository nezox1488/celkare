package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2ByteRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Byte2ByteRBTreeMap extends it.unimi.dsi.fastutil.bytes.AbstractByte2ByteSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.bytes.ByteSortedSet keys;
    protected transient it.unimi.dsi.fastutil.bytes.ByteCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.bytes.ByteComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Byte2ByteRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2ByteSortedMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteComparators.asByteComparator
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.storedComparator, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteRBTreeMap(it.unimi.dsi.fastutil.bytes.Byte2ByteMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteRBTreeMap(it.unimi.dsi.fastutil.bytes.Byte2ByteSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteSortedMap.comparator, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteRBTreeMap(byte[] arg0, byte[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ByteRBTreeMap(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(byte arg0, byte arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Byte.compare, it.unimi.dsi.fastutil.bytes.ByteComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry findKey(byte arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.left, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry locateKey(byte arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.left, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.dirPath, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte addTo(byte arg0, byte arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte put(byte arg0, byte arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry add(byte arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.right, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.modified, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte remove(byte arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.right, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.left, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.next, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.modified, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.key, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$ValueIterator.nextByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.entries, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.values, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(byte arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte get(byte arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte firstByteKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.firstEntry, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte lastByteKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.lastEntry, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet byte2ByteEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ByteSortedMap headMap(byte arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ByteSortedMap tailMap(byte arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ByteSortedMap subMap(byte arg0, byte arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.keys, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.values, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.entries, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.key, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readByte, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.black и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.right, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.key, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.readTree, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.firstEntry, it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.byte2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ByteRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
