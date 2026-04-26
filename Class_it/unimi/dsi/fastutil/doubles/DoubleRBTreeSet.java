package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleRBTreeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DoubleRBTreeSet extends it.unimi.dsi.fastutil.doubles.AbstractDoubleSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.doubles.DoubleSortedSet {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry lastEntry;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353130;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public DoubleRBTreeSet() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleSortedSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.tree, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleComparators.asDoubleComparator
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.storedComparator, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleRBTreeSet(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleRBTreeSet(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleRBTreeSet(java.util.SortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.SortedSet.comparator, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleRBTreeSet(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleRBTreeSet(it.unimi.dsi.fastutil.doubles.DoubleSortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleSortedSet.comparator, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleRBTreeSet(it.unimi.dsi.fastutil.doubles.DoubleIterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleSortedSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleRBTreeSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleIterators.asDoubleIterator, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleRBTreeSet(double[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureOffsetLength, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleRBTreeSet(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleRBTreeSet(double[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleRBTreeSet(double[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(double arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Double.compare, it.unimi.dsi.fastutil.doubles.DoubleComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry findKey(double arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.compare, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.left, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.tree, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry locateKey(double arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.compare, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.left, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.tree, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.dirPath, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(double arg0) {
        // Байткод инструкций: 486
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.compare, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.succ, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.right, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.tree, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.count, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.firstEntry, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.lastEntry, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(double arg0) {
        // Байткод инструкций: 1015
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.compare, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.right, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.left, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.next, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.tree, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.key, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.dirPath, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.nodePath, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(double arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.count, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.tree, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.lastEntry, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double firstDouble() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.tree, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.firstEntry, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDouble() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.tree, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.lastEntry, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleBidirectionalIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleBidirectionalIterator iterator(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet headSet(double arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet tailSet(double arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet subSet(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.count, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.tree, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.left, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.right, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$SetIterator.nextDouble, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry arg2, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 110
        // Вызовы методов: java.io.ObjectInputStream.readDouble, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.pred, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.succ, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.black и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.right, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.setActualComparator, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.readTree, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.count, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.tree, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.firstEntry, it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.DoubleIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleRBTreeSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
