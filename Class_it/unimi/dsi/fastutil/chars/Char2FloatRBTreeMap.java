package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2FloatRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Char2FloatRBTreeMap extends it.unimi.dsi.fastutil.chars.AbstractChar2FloatSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.chars.CharSortedSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.chars.CharComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Char2FloatRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2FloatSortedMap.<init>, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharComparators.asCharComparator
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.storedComparator, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2FloatRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2FloatRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2FloatRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2FloatRBTreeMap(it.unimi.dsi.fastutil.chars.Char2FloatMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2FloatRBTreeMap(it.unimi.dsi.fastutil.chars.Char2FloatSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatSortedMap.comparator, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.<init>, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2FloatRBTreeMap(char[] arg0, float[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2FloatRBTreeMap(char[] arg0, float[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(char arg0, char arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Character.compare, it.unimi.dsi.fastutil.chars.CharComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry findKey(char arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.left, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry locateKey(char arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.left, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.dirPath, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float addTo(char arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float put(char arg0, float arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry add(char arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.right, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.modified, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.count, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float remove(char arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.compare, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.right, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.left, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.next, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.modified, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.key, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$ValueIterator.nextFloat, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.count, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.entries, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.values, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(char arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float get(char arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public char firstCharKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.firstEntry, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char lastCharKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.lastEntry, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet char2FloatEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2FloatSortedMap headMap(char arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2FloatSortedMap tailMap(char arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2FloatSortedMap subMap(char arg0, char arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.keys, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.values, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.entries, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.count, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeChar, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.count, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.key, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readChar, java.io.ObjectInputStream.readFloat, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.right, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.key, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.readTree, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.count, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.tree, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.firstEntry, it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.char2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
