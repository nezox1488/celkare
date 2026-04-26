package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/Int2ObjectOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Int2ObjectOpenHashMap extends com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2ObjectMap implements java.io.Serializable, java.lang.Cloneable, com.viaversion.viaversion.libs.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient int[] key;
    protected transient java.lang.Object[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap$FastEntrySet entries;
    protected transient com.viaversion.viaversion.libs.fastutil.ints.IntSet keys;
    protected transient com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection values;

    // ========== МЕТОДЫ ==========

    public Int2ObjectOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2ObjectMap.<init>, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.minN, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.mask, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ObjectOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ObjectOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ObjectOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ObjectOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ObjectOpenHashMap(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ObjectOpenHashMap(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ObjectOpenHashMap(int[] arg0, java.lang.Object[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ObjectOpenHashMap(int[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object removeEntry(int arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.shiftKeys, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.minN, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object removeNullEntry() {
        // Байткод инструкций: 46
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.ensureCapacity, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.tryCapacity, com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2ObjectMap.putAll
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(int arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.find, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.insert
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.mask, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(int arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.removeNullEntry, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.removeEntry и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getOrDefault(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putIfAbsent(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.find, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.insert
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 89
        // Вызовы методов: java.util.Objects.equals, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.removeNullEntry, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.removeEntry и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(int arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.find, java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.find
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(int arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.find, java.util.function.IntFunction.apply, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.insert
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(int arg0, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.find, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction.containsKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction.get, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.insert
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.find, java.lang.Integer.valueOf, java.util.function.BiFunction.apply, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.removeNullEntry
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.find, java.lang.Integer.valueOf, java.util.function.BiFunction.apply, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(int arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 65
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.find, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.insert, java.util.function.BiFunction.apply, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap$FastEntrySet int2ObjectEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$KeySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$1.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.trim
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 103
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.realSize, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.mask, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [I.clone, [Ljava.lang.Object;.clone
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.keys, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.values, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.entries, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 83
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.realSize, java.lang.Object.hashCode и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 94
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readObject и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.maxFill, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSet int2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.int2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.realSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.Object access$400(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$500(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
