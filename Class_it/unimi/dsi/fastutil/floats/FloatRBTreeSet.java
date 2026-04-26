package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatRBTreeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FloatRBTreeSet extends it.unimi.dsi.fastutil.floats.AbstractFloatSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.floats.FloatSortedSet {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry lastEntry;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.floats.FloatComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353130;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public FloatRBTreeSet() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatSortedSet.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatComparators.asFloatComparator
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.storedComparator, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatRBTreeSet(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatRBTreeSet(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatRBTreeSet(java.util.SortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.SortedSet.comparator, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatRBTreeSet(it.unimi.dsi.fastutil.floats.FloatCollection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatRBTreeSet(it.unimi.dsi.fastutil.floats.FloatSortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatSortedSet.comparator, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatRBTreeSet(it.unimi.dsi.fastutil.floats.FloatIterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatSortedSet.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatRBTreeSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIterators.asFloatIterator, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatRBTreeSet(float[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatArrays.ensureOffsetLength, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatRBTreeSet(float[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatRBTreeSet(float[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatRBTreeSet(float[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(float arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Float.compare, it.unimi.dsi.fastutil.floats.FloatComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry findKey(float arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.compare, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.left, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry locateKey(float arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.compare, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.left, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.dirPath, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(float arg0) {
        // Байткод инструкций: 486
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.compare, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.succ, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.right, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.count, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.firstEntry, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.lastEntry, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(float arg0) {
        // Байткод инструкций: 1015
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.compare, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.right, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.left, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.next, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.key, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.dirPath, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.nodePath, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.count, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.lastEntry, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float firstFloat() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.firstEntry, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float lastFloat() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.lastEntry, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public it.unimi.dsi.fastutil.floats.FloatBidirectionalIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatBidirectionalIterator iterator(float arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet headSet(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet tailSet(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet subSet(float arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.count, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.left, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.right, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$SetIterator.nextFloat, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry arg2, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 110
        // Вызовы методов: java.io.ObjectInputStream.readFloat, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.pred, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.succ, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.black и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.right, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.setActualComparator, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.readTree, it.unimi.dsi.fastutil.floats.FloatRBTreeSet$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.count, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.firstEntry, it.unimi.dsi.fastutil.floats.FloatRBTreeSet.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatRBTreeSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
