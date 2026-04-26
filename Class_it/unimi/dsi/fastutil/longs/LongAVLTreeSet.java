package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongAVLTreeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LongAVLTreeSet extends it.unimi.dsi.fastutil.longs.AbstractLongSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.longs.LongSortedSet {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry lastEntry;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.longs.LongComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353130;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public LongAVLTreeSet() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongSortedSet.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.tree, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongComparators.asLongComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.storedComparator, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongAVLTreeSet(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongAVLTreeSet(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongAVLTreeSet(java.util.SortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.SortedSet.comparator, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongAVLTreeSet(it.unimi.dsi.fastutil.longs.LongCollection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongAVLTreeSet(it.unimi.dsi.fastutil.longs.LongSortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongSortedSet.comparator, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongAVLTreeSet(it.unimi.dsi.fastutil.longs.LongIterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongSortedSet.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.allocatePaths, it.unimi.dsi.fastutil.longs.LongIterator.hasNext, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongAVLTreeSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterators.asLongIterator, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongAVLTreeSet(long[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongArrays.ensureOffsetLength, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongAVLTreeSet(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongAVLTreeSet(long[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongAVLTreeSet(long[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(long arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Long.compare, it.unimi.dsi.fastutil.longs.LongComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry findKey(long arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.compare, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.tree, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry locateKey(long arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.compare, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.tree, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(long arg0) {
        // Байткод инструкций: 462
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.compare, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.balance, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.tree, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.count, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry parent(it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.tree, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(long arg0) {
        // Байткод инструкций: 730
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.compare, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.next, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.tree, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.count, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.tree, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long firstLong() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.tree, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long lastLong() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.tree, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.longs.LongBidirectionalIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongBidirectionalIterator iterator(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet headSet(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet tailSet(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongSortedSet subSet(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.allocatePaths, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.count, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.tree, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$SetIterator.nextLong, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry arg2, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 97
        // Вызовы методов: java.io.ObjectInputStream.readLong, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.pred, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.setActualComparator, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.allocatePaths, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.readTree, it.unimi.dsi.fastutil.longs.LongAVLTreeSet$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.count, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.tree, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.longs.LongAVLTreeSet.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongAVLTreeSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
