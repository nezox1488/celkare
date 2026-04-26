package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2BooleanRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Short2BooleanRBTreeMap extends it.unimi.dsi.fastutil.shorts.AbstractShort2BooleanSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.shorts.ShortSortedSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.shorts.ShortComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Short2BooleanRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShort2BooleanSortedMap.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortComparators.asShortComparator
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.storedComparator, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanRBTreeMap(it.unimi.dsi.fastutil.shorts.Short2BooleanMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanRBTreeMap(it.unimi.dsi.fastutil.shorts.Short2BooleanSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanSortedMap.comparator, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanRBTreeMap(short[] arg0, boolean[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2BooleanRBTreeMap(short[] arg0, boolean[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(short arg0, short arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Short.compare, it.unimi.dsi.fastutil.shorts.ShortComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry findKey(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.left, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry locateKey(short arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.left, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.dirPath, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean put(short arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry add(short arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.right, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(short arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.compare, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.right, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.left, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.next, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.modified, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.key, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$ValueIterator.nextBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.entries, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.values, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean get(short arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short firstShortKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.firstEntry, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short lastShortKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.lastEntry, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet short2BooleanEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2BooleanSortedMap headMap(short arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2BooleanSortedMap tailMap(short arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2BooleanSortedMap subMap(short arg0, short arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.keys, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.values, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.entries, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeShort, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.key, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readShort, java.io.ObjectInputStream.readBoolean, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.right, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.key, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.readTree, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.count, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.tree, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.firstEntry, it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.ShortSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet short2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.short2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2BooleanRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
