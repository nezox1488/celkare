package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/Object2IntOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2IntOpenHashMap extends com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2IntMap implements java.io.Serializable, java.lang.Cloneable, com.viaversion.viaversion.libs.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient int[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap$FastEntrySet entries;
    protected transient com.viaversion.viaversion.libs.fastutil.objects.ObjectSet keys;
    protected transient com.viaversion.viaversion.libs.fastutil.ints.IntCollection values;

    // ========== МЕТОДЫ ==========

    public Object2IntOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2IntMap.<init>, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.minN, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.mask, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.<init>, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntOpenHashMap(com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.<init>, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntOpenHashMap(com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntOpenHashMap(java.lang.Object[] arg0, int[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntOpenHashMap(java.lang.Object[] arg0, int[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.shiftKeys, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.minN, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int removeNullEntry() {
        // Байткод инструкций: 46
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.ensureCapacity, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.tryCapacity, com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2IntMap.putAll
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, int arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int put(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.find, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.insert
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int addToValue(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int addTo(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 105
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.addToValue, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.mask, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.mask, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int removeInt(java.lang.Object arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.removeNullEntry, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.removeEntry и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(java.lang.Object arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getOrDefault(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int putIfAbsent(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.find, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.insert
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 89
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.removeNullEntry, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, java.lang.Object.equals, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.removeEntry и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.find
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int replace(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.find
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsent(java.lang.Object arg0, java.util.function.ToIntFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.find, java.util.function.ToIntFunction.applyAsInt, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.insert
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIfAbsent(java.lang.Object arg0, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.find, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.containsKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.insert
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIntIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.find, java.lang.Integer.valueOf, java.util.function.BiFunction.apply, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.removeNullEntry
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.defRetValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeInt(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.find, java.lang.Integer.valueOf, java.util.function.BiFunction.apply, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int merge(java.lang.Object arg0, int arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.find, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.insert, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap$FastEntrySet object2IntEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$KeySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$1.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.trim
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Math.ceil, com.viaversion.viaversion.libs.fastutil.HashCommon.nextPowerOfTwo, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.rehash
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 104
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.realSize, java.lang.Object.hashCode, com.viaversion.viaversion.libs.fastutil.HashCommon.mix, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.mask, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [I.clone
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.keys, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.values, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.entries, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 63
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.realSize, java.lang.Object.hashCode и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.containsNullKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$EntryIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap$EntryIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 95
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.viaversion.viaversion.libs.fastutil.HashCommon.arraySize, com.viaversion.viaversion.libs.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readInt и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.f, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.n, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.maxFill, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSet object2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.object2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.realSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$400(com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$500(com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
