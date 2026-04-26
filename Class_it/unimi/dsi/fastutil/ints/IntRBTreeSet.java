package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/IntRBTreeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntRBTreeSet extends it.unimi.dsi.fastutil.ints.AbstractIntSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.ints.IntSortedSet {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry lastEntry;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.ints.IntComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353130;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public IntRBTreeSet() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntSortedSet.<init>, it.unimi.dsi.fastutil.ints.IntRBTreeSet.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.tree, it.unimi.dsi.fastutil.ints.IntRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntComparators.asIntComparator
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.storedComparator, it.unimi.dsi.fastutil.ints.IntRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntRBTreeSet(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet.<init>, it.unimi.dsi.fastutil.ints.IntRBTreeSet.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntRBTreeSet(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet.<init>, it.unimi.dsi.fastutil.ints.IntRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntRBTreeSet(java.util.SortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.SortedSet.comparator, it.unimi.dsi.fastutil.ints.IntRBTreeSet.<init>, it.unimi.dsi.fastutil.ints.IntRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntRBTreeSet(it.unimi.dsi.fastutil.ints.IntCollection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet.<init>, it.unimi.dsi.fastutil.ints.IntRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntRBTreeSet(it.unimi.dsi.fastutil.ints.IntSortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntSortedSet.comparator, it.unimi.dsi.fastutil.ints.IntRBTreeSet.<init>, it.unimi.dsi.fastutil.ints.IntRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntRBTreeSet(it.unimi.dsi.fastutil.ints.IntIterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntSortedSet.<init>, it.unimi.dsi.fastutil.ints.IntRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.ints.IntIterator.hasNext, it.unimi.dsi.fastutil.ints.IntIterator.nextInt, it.unimi.dsi.fastutil.ints.IntRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntRBTreeSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntIterators.asIntIterator, it.unimi.dsi.fastutil.ints.IntRBTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntRBTreeSet(int[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet.<init>, it.unimi.dsi.fastutil.ints.IntArrays.ensureOffsetLength, it.unimi.dsi.fastutil.ints.IntRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntRBTreeSet(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntRBTreeSet(int[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet.<init>, it.unimi.dsi.fastutil.ints.IntRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntRBTreeSet(int[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet.<init>, it.unimi.dsi.fastutil.ints.IntRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Integer.compare, it.unimi.dsi.fastutil.ints.IntComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry findKey(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet.compare, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.left, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.tree, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry locateKey(int arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet.compare, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.left, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.tree, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.dirPath, it.unimi.dsi.fastutil.ints.IntRBTreeSet.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(int arg0) {
        // Байткод инструкций: 486
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.ints.IntRBTreeSet.compare, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.succ, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.right, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.tree, it.unimi.dsi.fastutil.ints.IntRBTreeSet.count, it.unimi.dsi.fastutil.ints.IntRBTreeSet.firstEntry, it.unimi.dsi.fastutil.ints.IntRBTreeSet.lastEntry, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(int arg0) {
        // Байткод инструкций: 1015
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet.compare, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.right, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.left, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.next, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.tree, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.key, it.unimi.dsi.fastutil.ints.IntRBTreeSet.dirPath, it.unimi.dsi.fastutil.ints.IntRBTreeSet.nodePath, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.count, it.unimi.dsi.fastutil.ints.IntRBTreeSet.tree, it.unimi.dsi.fastutil.ints.IntRBTreeSet.lastEntry, it.unimi.dsi.fastutil.ints.IntRBTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int firstInt() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.tree, it.unimi.dsi.fastutil.ints.IntRBTreeSet.firstEntry, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastInt() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.tree, it.unimi.dsi.fastutil.ints.IntRBTreeSet.lastEntry, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.ints.IntBidirectionalIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntBidirectionalIterator iterator(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSortedSet headSet(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSortedSet tailSet(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntSortedSet subSet(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.ints.IntRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.count, it.unimi.dsi.fastutil.ints.IntRBTreeSet.tree, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.left, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.right, it.unimi.dsi.fastutil.ints.IntRBTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet$SetIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.ints.IntRBTreeSet$SetIterator.nextInt, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry arg2, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 110
        // Вызовы методов: java.io.ObjectInputStream.readInt, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.pred, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.succ, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.black и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.right, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.ints.IntRBTreeSet.setActualComparator, it.unimi.dsi.fastutil.ints.IntRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.ints.IntRBTreeSet.readTree, it.unimi.dsi.fastutil.ints.IntRBTreeSet$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntRBTreeSet.count, it.unimi.dsi.fastutil.ints.IntRBTreeSet.tree, it.unimi.dsi.fastutil.ints.IntRBTreeSet.firstEntry, it.unimi.dsi.fastutil.ints.IntRBTreeSet.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.IntIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntRBTreeSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
