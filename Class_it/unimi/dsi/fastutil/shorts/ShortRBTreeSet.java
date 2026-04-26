package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortRBTreeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ShortRBTreeSet extends it.unimi.dsi.fastutil.shorts.AbstractShortSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.shorts.ShortSortedSet {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry lastEntry;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.shorts.ShortComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353130;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public ShortRBTreeSet() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortSortedSet.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortComparators.asShortComparator
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.storedComparator, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortRBTreeSet(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortRBTreeSet(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortRBTreeSet(java.util.SortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.SortedSet.comparator, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortRBTreeSet(it.unimi.dsi.fastutil.shorts.ShortCollection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortRBTreeSet(it.unimi.dsi.fastutil.shorts.ShortSortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortSortedSet.comparator, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortRBTreeSet(it.unimi.dsi.fastutil.shorts.ShortIterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShortSortedSet.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.shorts.ShortIterator.hasNext, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortRBTreeSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortIterators.asShortIterator, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortRBTreeSet(short[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortArrays.ensureOffsetLength, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortRBTreeSet(short[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortRBTreeSet(short[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortRBTreeSet(short[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(short arg0, short arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Short.compare, it.unimi.dsi.fastutil.shorts.ShortComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry findKey(short arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.compare, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.left, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry locateKey(short arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.compare, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.left, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.dirPath, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(short arg0) {
        // Байткод инструкций: 486
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.compare, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.succ, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.right, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.count, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.firstEntry, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.lastEntry, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(short arg0) {
        // Байткод инструкций: 1015
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.compare, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.right, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.left, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.next, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.key, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.dirPath, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.nodePath, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(short arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.count, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.lastEntry, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public short firstShort() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.firstEntry, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short lastShort() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.lastEntry, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.shorts.ShortBidirectionalIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortBidirectionalIterator iterator(short arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet headSet(short arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet tailSet(short arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSortedSet subSet(short arg0, short arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.count, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.left, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.right, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$SetIterator.nextShort, java.io.ObjectOutputStream.writeShort
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry arg2, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 110
        // Вызовы методов: java.io.ObjectInputStream.readShort, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.pred, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.succ, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.black и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.right, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.setActualComparator, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.readTree, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.count, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.tree, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.firstEntry, it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.ShortIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortRBTreeSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
