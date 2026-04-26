package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2DoubleLinkedOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2DoubleLinkedOpenCustomHashMap extends it.unimi.dsi.fastutil.objects.AbstractObject2DoubleSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient double[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.Hash$Strategy strategy;
    protected transient int first;
    protected transient int last;
    protected transient long[] link;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.doubles.DoubleCollection values;

    // ========== МЕТОДЫ ==========

    public Object2DoubleLinkedOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 79
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2DoubleSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleLinkedOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleLinkedOpenCustomHashMap(it.unimi.dsi.fastutil.Hash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleLinkedOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleLinkedOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleLinkedOpenCustomHashMap(it.unimi.dsi.fastutil.objects.Object2DoubleMap arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleMap.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleLinkedOpenCustomHashMap(it.unimi.dsi.fastutil.objects.Object2DoubleMap arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleLinkedOpenCustomHashMap(java.lang.Object[] arg0, double[] arg1, float arg2, it.unimi.dsi.fastutil.Hash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2DoubleLinkedOpenCustomHashMap(java.lang.Object[] arg0, double[] arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.Hash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.minN, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double removeNullEntry() {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractObject2DoubleSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, double arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double put(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double addToValue(int arg0, double arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double addTo(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 168
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.addToValue, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.mask, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double removeDouble(java.lang.Object arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double setValue(int arg0, double arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double removeFirstDouble() {
        // Байткод инструкций: 87
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.link, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double removeLastDouble() {
        // Байткод инструкций: 89
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.link, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getAndMoveToFirst(java.lang.Object arg0) {
        // Байткод инструкций: 92
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getAndMoveToLast(java.lang.Object arg0) {
        // Байткод инструкций: 92
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.moveIndexToLast, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double putAndMoveToFirst(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 173
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.setValue, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double putAndMoveToLast(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 173
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.moveIndexToLast, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.setValue, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getDouble(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double getOrDefault(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double putIfAbsent(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean remove(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 108
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, double arg1, double arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.find, java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double replace(java.lang.Object arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeDoubleIfAbsent(java.lang.Object arg0, java.util.function.ToDoubleFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.find, java.util.function.ToDoubleFunction.applyAsDouble, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeDoubleIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.find, java.lang.Double.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.Hash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double computeDouble(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.find, java.lang.Double.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.Hash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double mergeDouble(java.lang.Object arg0, double arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.insert, java.lang.Double.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2DoubleSortedMap$FastSortedEntrySet object2DoubleEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 191
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.link, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap clone() {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [D.clone, [J.clone и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.keys, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.values, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.entries, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.double2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 186
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readDouble и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.object2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.object2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static double access$100(it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double access$200(it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2DoubleLinkedOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
