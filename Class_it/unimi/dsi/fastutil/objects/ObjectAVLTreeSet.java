package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectAVLTreeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjectAVLTreeSet extends it.unimi.dsi.fastutil.objects.AbstractObjectSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.objects.ObjectSortedSet {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry lastEntry;
    protected java.util.Comparator storedComparator;
    protected transient java.util.Comparator actualComparator;
    private static final long serialVersionUID = -7046029254386353130;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public ObjectAVLTreeSet() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectSortedSet.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.storedComparator, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectAVLTreeSet(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectAVLTreeSet(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectAVLTreeSet(java.util.SortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.SortedSet.comparator, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectAVLTreeSet(it.unimi.dsi.fastutil.objects.ObjectCollection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectAVLTreeSet(it.unimi.dsi.fastutil.objects.ObjectSortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectSortedSet.comparator, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectAVLTreeSet(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectSortedSet.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.allocatePaths, java.util.Iterator.hasNext, java.util.Iterator.next, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectAVLTreeSet(java.lang.Object[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectAVLTreeSet(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectAVLTreeSet(java.lang.Object[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectAVLTreeSet(java.lang.Object[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Comparable.compareTo, java.util.Comparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry findKey(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.compare, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry locateKey(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.compare, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 462
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.compare, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.balance, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.count, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry parent(it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 730
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.compare, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.next, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.key, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.count, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object first() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object last() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.lastEntry, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator iterator(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.allocatePaths, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.count, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.left, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$SetIterator.next, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry arg2, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 97
        // Вызовы методов: java.io.ObjectInputStream.readObject, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.<init>, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.pred, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.succ, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.right, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.setActualComparator, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.allocatePaths, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.readTree, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.count, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.firstEntry, it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectAVLTreeSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
