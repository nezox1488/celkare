package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharRBTreeSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CharRBTreeSet extends it.unimi.dsi.fastutil.chars.AbstractCharSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.chars.CharSortedSet {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry lastEntry;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.chars.CharComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353130;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public CharRBTreeSet() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractCharSortedSet.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.tree, it.unimi.dsi.fastutil.chars.CharRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharComparators.asCharComparator
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.storedComparator, it.unimi.dsi.fastutil.chars.CharRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharRBTreeSet(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharRBTreeSet(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharRBTreeSet(java.util.SortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.SortedSet.comparator, it.unimi.dsi.fastutil.chars.CharRBTreeSet.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharRBTreeSet(it.unimi.dsi.fastutil.chars.CharCollection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharRBTreeSet(it.unimi.dsi.fastutil.chars.CharSortedSet arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharSortedSet.comparator, it.unimi.dsi.fastutil.chars.CharRBTreeSet.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharRBTreeSet(it.unimi.dsi.fastutil.chars.CharIterator arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractCharSortedSet.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.chars.CharIterator.hasNext, it.unimi.dsi.fastutil.chars.CharIterator.nextChar, it.unimi.dsi.fastutil.chars.CharRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharRBTreeSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterators.asCharIterator, it.unimi.dsi.fastutil.chars.CharRBTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharRBTreeSet(char[] arg0, int arg1, int arg2, java.util.Comparator arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.<init>, it.unimi.dsi.fastutil.chars.CharArrays.ensureOffsetLength, it.unimi.dsi.fastutil.chars.CharRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharRBTreeSet(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharRBTreeSet(char[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharRBTreeSet(char[] arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(char arg0, char arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Character.compare, it.unimi.dsi.fastutil.chars.CharComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry findKey(char arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.compare, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.left, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.tree, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry locateKey(char arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.compare, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.left, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.tree, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.dirPath, it.unimi.dsi.fastutil.chars.CharRBTreeSet.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(char arg0) {
        // Байткод инструкций: 486
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.compare, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.succ, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.right, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.tree, it.unimi.dsi.fastutil.chars.CharRBTreeSet.count, it.unimi.dsi.fastutil.chars.CharRBTreeSet.firstEntry, it.unimi.dsi.fastutil.chars.CharRBTreeSet.lastEntry, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(char arg0) {
        // Байткод инструкций: 1015
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.compare, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.right, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.left, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.next, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.tree, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.key, it.unimi.dsi.fastutil.chars.CharRBTreeSet.dirPath, it.unimi.dsi.fastutil.chars.CharRBTreeSet.nodePath, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(char arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.count, it.unimi.dsi.fastutil.chars.CharRBTreeSet.tree, it.unimi.dsi.fastutil.chars.CharRBTreeSet.lastEntry, it.unimi.dsi.fastutil.chars.CharRBTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char firstChar() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.tree, it.unimi.dsi.fastutil.chars.CharRBTreeSet.firstEntry, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char lastChar() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.tree, it.unimi.dsi.fastutil.chars.CharRBTreeSet.lastEntry, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public it.unimi.dsi.fastutil.chars.CharBidirectionalIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharBidirectionalIterator iterator(char arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet headSet(char arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet tailSet(char arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet subSet(char arg0, char arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Subset.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.count, it.unimi.dsi.fastutil.chars.CharRBTreeSet.tree, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.left, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.right, it.unimi.dsi.fastutil.chars.CharRBTreeSet.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.chars.CharRBTreeSet$SetIterator.nextChar, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry arg2, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 110
        // Вызовы методов: java.io.ObjectInputStream.readChar, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.<init>, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.pred, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.succ, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.black и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.right, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.chars.CharRBTreeSet.setActualComparator, it.unimi.dsi.fastutil.chars.CharRBTreeSet.allocatePaths, it.unimi.dsi.fastutil.chars.CharRBTreeSet.readTree, it.unimi.dsi.fastutil.chars.CharRBTreeSet$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharRBTreeSet.count, it.unimi.dsi.fastutil.chars.CharRBTreeSet.tree, it.unimi.dsi.fastutil.chars.CharRBTreeSet.firstEntry, it.unimi.dsi.fastutil.chars.CharRBTreeSet.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.CharIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharRBTreeSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
