package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortAVLTreeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ShortAVLTreeSet extends it.unimi.dsi.fastutil.shorts.AbstractShortSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.shorts.ShortSortedSet {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry lastEntry;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.shorts.ShortComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353130;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public ShortAVLTreeSet() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortSortedSet.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortComparators.asShortComparator
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.storedComparator, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortAVLTreeSet(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortAVLTreeSet(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortAVLTreeSet(java.util.SortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.SortedSet.comparator, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortAVLTreeSet(it.unimi.dsi.fastutil.shorts.ShortCollection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortAVLTreeSet(it.unimi.dsi.fastutil.shorts.ShortSortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortSortedSet.comparator, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortAVLTreeSet(it.unimi.dsi.fastutil.shorts.ShortIterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortSortedSet.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.allocatePaths, it.unimi.dsi.fastutil.shorts.ShortIterator.hasNext, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortAVLTreeSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortIterators.asShortIterator, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortAVLTreeSet(short[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortArrays.ensureOffsetLength, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortAVLTreeSet(short[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortAVLTreeSet(short[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortAVLTreeSet(short[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(short arg0, short arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Short.compare, it.unimi.dsi.fastutil.shorts.ShortComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry findKey(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.compare, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry locateKey(short arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.compare, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(short arg0) {
        // Байткод инструкций: 462
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.compare, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.balance, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.count, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry parent(it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(short arg0) {
        // Байткод инструкций: 730
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.compare, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.next, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(short arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.count, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short firstShort() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short lastShort() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.shorts.ShortBidirectionalIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortBidirectionalIterator iterator(short arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet headSet(short arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet tailSet(short arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet subSet(short arg0, short arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.allocatePaths, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.count, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$SetIterator.nextShort, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry arg2, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 97
        // Вызовы методов: java.io.ObjectInputStream.readShort, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.pred, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.setActualComparator, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.allocatePaths, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.readTree, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.count, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.ShortIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortAVLTreeSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
