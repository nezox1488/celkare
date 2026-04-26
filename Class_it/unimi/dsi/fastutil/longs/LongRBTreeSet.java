package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongRBTreeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LongRBTreeSet extends it.unimi.dsi.fastutil.longs.AbstractLongSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.longs.LongSortedSet {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry lastEntry;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.longs.LongComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353130;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public LongRBTreeSet() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongSortedSet.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.tree, it.unimi.dsi.fastutil.longs.LongRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparators.asLongComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.storedComparator, it.unimi.dsi.fastutil.longs.LongRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongRBTreeSet(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongRBTreeSet(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongRBTreeSet(java.util.SortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.SortedSet.comparator, it.unimi.dsi.fastutil.longs.LongRBTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongRBTreeSet(it.unimi.dsi.fastutil.longs.LongCollection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongRBTreeSet(it.unimi.dsi.fastutil.longs.LongSortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongSortedSet.comparator, it.unimi.dsi.fastutil.longs.LongRBTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongRBTreeSet(it.unimi.dsi.fastutil.longs.LongIterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongSortedSet.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.longs.LongIterator.hasNext, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, it.unimi.dsi.fastutil.longs.LongRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongRBTreeSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterators.asLongIterator, it.unimi.dsi.fastutil.longs.LongRBTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongRBTreeSet(long[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongArrays.ensureOffsetLength, it.unimi.dsi.fastutil.longs.LongRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongRBTreeSet(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongRBTreeSet(long[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongRBTreeSet(long[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(long arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Long.compare, it.unimi.dsi.fastutil.longs.LongComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry findKey(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet.compare, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.left, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.tree, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry locateKey(long arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet.compare, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.left, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.tree, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.dirPath, it.unimi.dsi.fastutil.longs.LongRBTreeSet.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(long arg0) {
        // Байткод инструкций: 486
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet.compare, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.succ, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.right, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.tree, it.unimi.dsi.fastutil.longs.LongRBTreeSet.count, it.unimi.dsi.fastutil.longs.LongRBTreeSet.firstEntry, it.unimi.dsi.fastutil.longs.LongRBTreeSet.lastEntry, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(long arg0) {
        // Байткод инструкций: 1015
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet.compare, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.right, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.left, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.next, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.tree, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.key, it.unimi.dsi.fastutil.longs.LongRBTreeSet.dirPath, it.unimi.dsi.fastutil.longs.LongRBTreeSet.nodePath, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.count, it.unimi.dsi.fastutil.longs.LongRBTreeSet.tree, it.unimi.dsi.fastutil.longs.LongRBTreeSet.lastEntry, it.unimi.dsi.fastutil.longs.LongRBTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long firstLong() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.tree, it.unimi.dsi.fastutil.longs.LongRBTreeSet.firstEntry, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLong() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.tree, it.unimi.dsi.fastutil.longs.LongRBTreeSet.lastEntry, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.longs.LongBidirectionalIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongBidirectionalIterator iterator(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet headSet(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet tailSet(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet subSet(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.count, it.unimi.dsi.fastutil.longs.LongRBTreeSet.tree, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.left, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.right, it.unimi.dsi.fastutil.longs.LongRBTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.LongRBTreeSet$SetIterator.nextLong, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry arg2, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 110
        // Вызовы методов: java.io.ObjectInputStream.readLong, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.pred, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.succ, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.black и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.right, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.longs.LongRBTreeSet.setActualComparator, it.unimi.dsi.fastutil.longs.LongRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.longs.LongRBTreeSet.readTree, it.unimi.dsi.fastutil.longs.LongRBTreeSet$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongRBTreeSet.count, it.unimi.dsi.fastutil.longs.LongRBTreeSet.tree, it.unimi.dsi.fastutil.longs.LongRBTreeSet.firstEntry, it.unimi.dsi.fastutil.longs.LongRBTreeSet.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongRBTreeSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
