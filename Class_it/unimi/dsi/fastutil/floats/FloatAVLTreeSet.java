package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatAVLTreeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FloatAVLTreeSet extends it.unimi.dsi.fastutil.floats.AbstractFloatSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.floats.FloatSortedSet {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry lastEntry;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.floats.FloatComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353130;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public FloatAVLTreeSet() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatSortedSet.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatComparators.asFloatComparator
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.storedComparator, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatAVLTreeSet(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatAVLTreeSet(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatAVLTreeSet(java.util.SortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.SortedSet.comparator, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatAVLTreeSet(it.unimi.dsi.fastutil.floats.FloatCollection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatAVLTreeSet(it.unimi.dsi.fastutil.floats.FloatSortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatSortedSet.comparator, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatAVLTreeSet(it.unimi.dsi.fastutil.floats.FloatIterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatSortedSet.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.allocatePaths, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatAVLTreeSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIterators.asFloatIterator, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatAVLTreeSet(float[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatArrays.ensureOffsetLength, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatAVLTreeSet(float[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatAVLTreeSet(float[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatAVLTreeSet(float[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(float arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Float.compare, it.unimi.dsi.fastutil.floats.FloatComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry findKey(float arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.compare, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry locateKey(float arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.compare, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(float arg0) {
        // Байткод инструкций: 462
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.compare, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.balance, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.count, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry parent(it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(float arg0) {
        // Байткод инструкций: 730
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.compare, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.next, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.count, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float firstFloat() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float lastFloat() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public it.unimi.dsi.fastutil.floats.FloatBidirectionalIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatBidirectionalIterator iterator(float arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet headSet(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet tailSet(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet subSet(float arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.allocatePaths, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.count, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$SetIterator.nextFloat, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry arg2, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 97
        // Вызовы методов: java.io.ObjectInputStream.readFloat, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.pred, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.setActualComparator, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.allocatePaths, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.readTree, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.count, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.tree, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatAVLTreeSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
