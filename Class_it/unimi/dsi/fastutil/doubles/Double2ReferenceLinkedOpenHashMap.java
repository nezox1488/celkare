package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2ReferenceLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2ReferenceLinkedOpenHashMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2ReferenceSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient double[] key;
    protected transient java.lang.Object[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int first;
    protected transient int last;
    protected transient long[] link;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.doubles.Double2ReferenceSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleSortedSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceCollection values;

    // ========== МЕТОДЫ ==========

    public Double2ReferenceLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2ReferenceSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ReferenceLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ReferenceLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ReferenceLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ReferenceLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ReferenceLinkedOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2ReferenceMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ReferenceLinkedOpenHashMap(it.unimi.dsi.fastutil.doubles.Double2ReferenceMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ReferenceLinkedOpenHashMap(double[] arg0, java.lang.Object[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2ReferenceLinkedOpenHashMap(double[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object removeEntry(int arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object removeNullEntry() {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.doubles.AbstractDouble2ReferenceSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(double arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, double arg1, java.lang.Object arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(double arg0, java.lang.Object arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(double arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object setValue(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeFirst() {
        // Байткод инструкций: 87
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeLast() {
        // Байткод инструкций: 89
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getAndMoveToFirst(double arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.moveIndexToFirst, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getAndMoveToLast(double arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.moveIndexToLast, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putAndMoveToFirst(double arg0, java.lang.Object arg1) {
        // Байткод инструкций: 177
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.setValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putAndMoveToLast(double arg0, java.lang.Object arg1) {
        // Байткод инструкций: 177
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.setValue, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(double arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getOrDefault(double arg0, java.lang.Object arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putIfAbsent(double arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(double arg0, java.lang.Object arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(double arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(double arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(double arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.find, java.util.function.DoubleFunction.apply, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.find, java.lang.Double.valueOf, java.util.function.BiFunction.apply, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(double arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.find, java.lang.Double.valueOf, java.util.function.BiFunction.apply, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(double arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 68
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.find, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.insert, java.util.function.BiFunction.apply, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.last, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double firstDoubleKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double lastDoubleKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ReferenceSortedMap tailMap(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ReferenceSortedMap headMap(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ReferenceSortedMap subMap(double arg0, double arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2ReferenceSortedMap$FastSortedEntrySet double2ReferenceEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 192
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.first, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.link, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [D.clone, [Ljava.lang.Object;.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.values, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 87
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.HashCommon.double2int, java.lang.System.identityHashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeDouble, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.value, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 187
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readDouble, java.io.ObjectInputStream.readObject и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.size, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.f, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet double2ReferenceEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.double2ReferenceEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2ReferenceEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.double2ReferenceEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$100(it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$200(it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2ReferenceLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
