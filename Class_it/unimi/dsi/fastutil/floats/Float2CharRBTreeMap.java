package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2CharRBTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Float2CharRBTreeMap extends it.unimi.dsi.fastutil.floats.AbstractFloat2CharSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSortedSet keys;
    protected transient it.unimi.dsi.fastutil.chars.CharCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.floats.FloatComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    private transient it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry[] nodePath;

    // ========== МЕТОДЫ ==========

    public Float2CharRBTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2CharSortedMap.<init>, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatComparators.asFloatComparator
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.storedComparator, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2CharRBTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2CharRBTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2CharRBTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2CharRBTreeMap(it.unimi.dsi.fastutil.floats.Float2CharMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2CharRBTreeMap(it.unimi.dsi.fastutil.floats.Float2CharSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharSortedMap.comparator, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2CharRBTreeMap(float[] arg0, char[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2CharRBTreeMap(float[] arg0, char[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(float arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Float.compare, it.unimi.dsi.fastutil.floats.FloatComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry findKey(float arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.left, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry locateKey(float arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.left, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.dirPath, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.nodePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char addTo(float arg0, char arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char put(float arg0, char arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry add(float arg0) {
        // Байткод инструкций: 500
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.succ, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.right, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.modified, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char remove(float arg0) {
        // Байткод инструкций: 1025
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.right, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.left, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.next, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.modified, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.key, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean containsValue(char arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$ValueIterator.nextChar
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.entries, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.values, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char get(float arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public float firstFloatKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.firstEntry, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float lastFloatKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.lastEntry, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet float2CharEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2CharSortedMap headMap(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2CharSortedMap tailMap(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2CharSortedMap subMap(float arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.keys, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.values, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.entries, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeFloat, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.key, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry arg2, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 120
        // Вызовы методов: java.io.ObjectInputStream.readFloat, java.io.ObjectInputStream.readChar, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.<init>, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.pred, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.right, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.key, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.setActualComparator, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.allocatePaths, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.readTree, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.count, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.firstEntry, it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2CharEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.float2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharRBTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
