package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2FloatLinkedOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2FloatLinkedOpenCustomHashMap extends it.unimi.dsi.fastutil.objects.AbstractObject2FloatSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient float[] value;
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
    protected transient it.unimi.dsi.fastutil.objects.Object2FloatSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;

    // ========== МЕТОДЫ ==========

    public Object2FloatLinkedOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 79
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2FloatSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatLinkedOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatLinkedOpenCustomHashMap(it.unimi.dsi.fastutil.Hash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatLinkedOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatLinkedOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatLinkedOpenCustomHashMap(it.unimi.dsi.fastutil.objects.Object2FloatMap arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatMap.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatLinkedOpenCustomHashMap(it.unimi.dsi.fastutil.objects.Object2FloatMap arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatLinkedOpenCustomHashMap(java.lang.Object[] arg0, float[] arg1, float arg2, it.unimi.dsi.fastutil.Hash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2FloatLinkedOpenCustomHashMap(java.lang.Object[] arg0, float[] arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.Hash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private float removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.minN, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float removeNullEntry() {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractObject2FloatSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, float arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float put(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float addToValue(int arg0, float arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float addTo(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 168
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.addToValue, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.mask, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float removeFloat(java.lang.Object arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float setValue(int arg0, float arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float removeFirstFloat() {
        // Байткод инструкций: 87
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.link, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float removeLastFloat() {
        // Байткод инструкций: 89
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.link, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAndMoveToFirst(java.lang.Object arg0) {
        // Байткод инструкций: 92
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getAndMoveToLast(java.lang.Object arg0) {
        // Байткод инструкций: 92
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.moveIndexToLast, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float putAndMoveToFirst(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 173
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.setValue, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float putAndMoveToLast(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 173
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.moveIndexToLast, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.setValue, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getFloat(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getOrDefault(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float putIfAbsent(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean remove(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 105
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, float arg1, float arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.find, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float replace(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeFloatIfAbsent(java.lang.Object arg0, java.util.function.ToDoubleFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.find, java.util.function.ToDoubleFunction.applyAsDouble, it.unimi.dsi.fastutil.SafeMath.safeDoubleToFloat, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeFloatIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.find, java.lang.Float.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.Hash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeFloat(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.find, java.lang.Float.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.Hash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float mergeFloat(java.lang.Object arg0, float arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.insert, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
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

    public it.unimi.dsi.fastutil.objects.Object2FloatSortedMap$FastSortedEntrySet object2FloatEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 191
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.link, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap clone() {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [F.clone, [J.clone и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.keys, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.values, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.entries, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.float2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 186
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readFloat и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.object2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.object2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float access$100(it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static float access$200(it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2FloatLinkedOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
