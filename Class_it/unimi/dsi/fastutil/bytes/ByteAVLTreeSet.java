package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteAVLTreeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ByteAVLTreeSet extends it.unimi.dsi.fastutil.bytes.AbstractByteSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.bytes.ByteSortedSet {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry lastEntry;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.bytes.ByteComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353130;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public ByteAVLTreeSet() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteSortedSet.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.tree, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteComparators.asByteComparator
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.storedComparator, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteAVLTreeSet(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteAVLTreeSet(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteAVLTreeSet(java.util.SortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.SortedSet.comparator, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteAVLTreeSet(it.unimi.dsi.fastutil.bytes.ByteCollection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteAVLTreeSet(it.unimi.dsi.fastutil.bytes.ByteSortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteSortedSet.comparator, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteAVLTreeSet(it.unimi.dsi.fastutil.bytes.ByteIterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteSortedSet.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.allocatePaths, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteAVLTreeSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterators.asByteIterator, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteAVLTreeSet(byte[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.<init>, it.unimi.dsi.fastutil.bytes.ByteArrays.ensureOffsetLength, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteAVLTreeSet(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteAVLTreeSet(byte[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteAVLTreeSet(byte[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(byte arg0, byte arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Byte.compare, it.unimi.dsi.fastutil.bytes.ByteComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry findKey(byte arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.compare, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.tree, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry locateKey(byte arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.compare, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.tree, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(byte arg0) {
        // Байткод инструкций: 462
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.compare, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.balance, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.tree, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.count, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry parent(it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.tree, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(byte arg0) {
        // Байткод инструкций: 730
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.compare, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.next, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.tree, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(byte arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.count, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.tree, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte firstByte() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.tree, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte lastByte() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.tree, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.bytes.ByteBidirectionalIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteBidirectionalIterator iterator(byte arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSortedSet headSet(byte arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSortedSet tailSet(byte arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSortedSet subSet(byte arg0, byte arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.allocatePaths, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.count, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.tree, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$SetIterator.nextByte, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry arg2, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 97
        // Вызовы методов: java.io.ObjectInputStream.readByte, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.pred, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.setActualComparator, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.allocatePaths, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.readTree, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.count, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.tree, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteAVLTreeSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
