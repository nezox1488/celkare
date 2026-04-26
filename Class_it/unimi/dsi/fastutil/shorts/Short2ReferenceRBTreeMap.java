package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2ReferenceRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Short2ReferenceRBTreeMap extends it.unimi.dsi.fastutil.shorts.AbstractShort2ReferenceSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.shorts.ShortSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.shorts.ShortComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Short2ReferenceRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShort2ReferenceSortedMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortComparators.asShortComparator
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.storedComparator, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceRBTreeMap(it.unimi.dsi.fastutil.shorts.Short2ReferenceMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceRBTreeMap(it.unimi.dsi.fastutil.shorts.Short2ReferenceSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceSortedMap.comparator, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceRBTreeMap(short[] arg0, java.lang.Object[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceRBTreeMap(short[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(short arg0, short arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Short.compare, it.unimi.dsi.fastutil.shorts.ShortComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry findKey(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.left, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry locateKey(short arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.left, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.dirPath, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(short arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry add(short arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.right, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(short arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.right, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.left, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.next, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$ValueIterator.next
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.entries, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.values, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(short arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short firstShortKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.firstEntry, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short lastShortKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.lastEntry, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet short2ReferenceEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ReferenceSortedMap headMap(short arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ReferenceSortedMap tailMap(short arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ReferenceSortedMap subMap(short arg0, short arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.keys, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.values, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.entries, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeShort, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readShort, java.io.ObjectInputStream.readObject, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.right, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.readTree, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.firstEntry, it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.ShortSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet short2ReferenceEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.short2ReferenceEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
