package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2CharAVLTreeMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Float2CharAVLTreeMap extends it.unimi.dsi.fastutil.floats.AbstractFloat2CharSortedMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected transient it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry tree;
    protected int count;
    protected transient it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry firstEntry;
    protected transient it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry lastEntry;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSortedSet keys;
    protected transient it.unimi.dsi.fastutil.chars.CharCollection values;
    protected transient boolean modified;
    protected java.util.Comparator storedComparator;
    protected transient it.unimi.dsi.fastutil.floats.FloatComparator actualComparator;
    private static final long serialVersionUID = -7046029254386353129;
    private transient boolean[] dirPath;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Float2CharAVLTreeMap() {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2CharSortedMap.<init>, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.allocatePaths
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setActualComparator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatComparators.asFloatComparator
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.storedComparator, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2CharAVLTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.setActualComparator
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.storedComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2CharAVLTreeMap(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2CharAVLTreeMap(java.util.SortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.SortedMap.comparator, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2CharAVLTreeMap(it.unimi.dsi.fastutil.floats.Float2CharMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2CharAVLTreeMap(it.unimi.dsi.fastutil.floats.Float2CharSortedMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharSortedMap.comparator, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.<init>, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2CharAVLTreeMap(float[] arg0, char[] arg1, java.util.Comparator arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2CharAVLTreeMap(float[] arg0, char[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int compare(float arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Float.compare, it.unimi.dsi.fastutil.floats.FloatComparator.compare
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    final it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry findKey(float arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry locateKey(float arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.right
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void allocatePaths() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.dirPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char addTo(float arg0, char arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char put(float arg0, char arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.add
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry add(float arg0) {
        // Байткод инструкций: 482
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.balance, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.right и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.modified, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.count, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.firstEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry parent(it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.succ, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.pred и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char remove(float arg0) {
        // Байткод инструкций: 740
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.compare, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.left, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.next, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.prev и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.modified, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean containsValue(char arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$ValueIterator.<init>, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$ValueIterator.nextChar
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.count, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.entries, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.values, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char get(float arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public float firstFloatKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float lastFloatKey() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.lastEntry, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet float2CharEntrySet() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$2.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatComparator comparator() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.actualComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2CharSortedMap headMap(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2CharSortedMap tailMap(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2CharSortedMap subMap(float arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Submap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap clone() {
        // Байткод инструкций: 156
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.left и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.keys, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.values, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.entries, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.count, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeFloat, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.count, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry readTree(java.io.ObjectInputStream arg0, int arg1, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry arg2, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry arg3) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.ObjectInputStream.readFloat, java.io.ObjectInputStream.readChar, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.<init>, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.pred, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.succ и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.right, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.key, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.setActualComparator, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.allocatePaths, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.readTree, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap$Entry.left
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.count, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.tree, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.firstEntry, it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.lastEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2CharEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.float2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2CharAVLTreeMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
