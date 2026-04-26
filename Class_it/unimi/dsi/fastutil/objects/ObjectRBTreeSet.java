package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectRBTreeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjectRBTreeSet extends it.unimi.dsi.fastutil.objects.AbstractObjectSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.objects.ObjectSortedSet {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry lastEntry;
    protected java.util.Comparator storedComparator;
    protected transient java.util.Comparator actualComparator;
    private static final long serialVersionUID = -7046029254386353130;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public ObjectRBTreeSet() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectSortedSet.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.storedComparator, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectRBTreeSet(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectRBTreeSet(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectRBTreeSet(java.util.SortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.SortedSet.comparator, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectRBTreeSet(it.unimi.dsi.fastutil.objects.ObjectCollection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectRBTreeSet(it.unimi.dsi.fastutil.objects.ObjectSortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectSortedSet.comparator, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectRBTreeSet(java.util.Iterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectSortedSet.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.allocatePaths, java.util.Iterator.hasNext, java.util.Iterator.next, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectRBTreeSet(java.lang.Object[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectRBTreeSet(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectRBTreeSet(java.lang.Object[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectRBTreeSet(java.lang.Object[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Comparable.compareTo, java.util.Comparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry findKey(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.compare, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.left, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry locateKey(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.compare, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.left, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.dirPath, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 486
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.compare, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.succ, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.right, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.count, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.firstEntry, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.lastEntry, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 1015
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.compare, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.right, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.left, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.next, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.key, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.dirPath, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.nodePath, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.count, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.lastEntry, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object first() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.firstEntry, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object last() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.lastEntry, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator iterator(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.count, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.left, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.right, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$SetIterator.next, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry arg2, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 110
        // Вызовы методов: java.io.ObjectInputStream.readObject, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.pred, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.succ, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.black и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.right, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.setActualComparator, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.readTree, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.count, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.tree, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.firstEntry, it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet tailSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.tailSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet headSet(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.headSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedSet subSet(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectRBTreeSet.subSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
