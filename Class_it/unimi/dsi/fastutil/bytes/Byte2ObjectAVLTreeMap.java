package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2ObjectAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Byte2ObjectAVLTreeMap extends it.unimi.dsi.fastutil.bytes.AbstractByte2ObjectSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.bytes.ByteSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ObjectCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.bytes.ByteComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Byte2ObjectAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2ObjectSortedMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteComparators.asByteComparator
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ObjectAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ObjectAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ObjectAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ObjectAVLTreeMap(it.unimi.dsi.fastutil.bytes.Byte2ObjectMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ObjectAVLTreeMap(it.unimi.dsi.fastutil.bytes.Byte2ObjectSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectSortedMap.comparator, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ObjectAVLTreeMap(byte[] arg0, java.lang.Object[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ObjectAVLTreeMap(byte[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(byte arg0, byte arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Byte.compare, it.unimi.dsi.fastutil.bytes.ByteComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry findKey(byte arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry locateKey(byte arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(byte arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry add(byte arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.modified, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(byte arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.compare, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.modified, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$ValueIterator.next, java.util.Objects.equals
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.entries, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.values, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(byte arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(byte arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte firstByteKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte lastByteKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet byte2ObjectEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ObjectSortedMap headMap(byte arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ObjectSortedMap tailMap(byte arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ObjectSortedMap subMap(byte arg0, byte arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.keys, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.values, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.entries, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeByte, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readByte, java.io.ObjectInputStream.readObject, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.readTree, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.count, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.tree, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.byte2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ObjectAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
