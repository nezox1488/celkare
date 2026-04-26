package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2FloatOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Reference2FloatOpenHashMap extends it.unimi.dsi.fastutil.objects.AbstractReference2FloatMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient float[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.objects.Reference2FloatMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceSet keys;
    protected transient it.unimi.dsi.fastutil.floats.FloatCollection values;

    // ========== МЕТОДЫ ==========

    public Reference2FloatOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2FloatMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2FloatOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2FloatOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2FloatOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2FloatOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2FloatOpenHashMap(it.unimi.dsi.fastutil.objects.Reference2FloatMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatMap.size, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2FloatOpenHashMap(it.unimi.dsi.fastutil.objects.Reference2FloatMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2FloatOpenHashMap(java.lang.Object[] arg0, float[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2FloatOpenHashMap(java.lang.Object[] arg0, float[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private float removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float removeNullEntry() {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractReference2FloatMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, float arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float put(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float addToValue(int arg0, float arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float addTo(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 106
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.addToValue, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float removeFloat(java.lang.Object arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getFloat(java.lang.Object arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getOrDefault(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float putIfAbsent(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean remove(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, float arg1, float arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.find, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float replace(java.lang.Object arg0, float arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeFloatIfAbsent(java.lang.Object arg0, java.util.function.ToDoubleFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.find, java.util.function.ToDoubleFunction.applyAsDouble, it.unimi.dsi.fastutil.SafeMath.safeDoubleToFloat, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeFloatIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.find, java.lang.Float.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.removeNullEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float computeFloat(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.find, java.lang.Float.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float mergeFloat(java.lang.Object arg0, float arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.insert, java.lang.Float.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.Reference2FloatMap$FastEntrySet reference2FloatEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 107
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.realSize, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [F.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.keys, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.values, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.entries, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.realSize, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.float2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 97
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readFloat и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.maxFill, it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet reference2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.reference2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float access$300(it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static float access$400(it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
