package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/Float2ObjectOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Float2ObjectOpenCustomHashMap extends it.unimi.dsi.fastutil.floats.AbstractFloat2ObjectMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient float[] key;
    protected transient java.lang.Object[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.floats.FloatHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.floats.Float2ObjectMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.floats.FloatSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ObjectCollection values;

    // ========== МЕТОДЫ ==========

    public Float2ObjectOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloat2ObjectMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.minN, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ObjectOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ObjectOpenCustomHashMap(it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ObjectOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ObjectOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ObjectOpenCustomHashMap(it.unimi.dsi.fastutil.floats.Float2ObjectMap arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectMap.size, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ObjectOpenCustomHashMap(it.unimi.dsi.fastutil.floats.Float2ObjectMap arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ObjectOpenCustomHashMap(float[] arg0, java.lang.Object[] arg1, float arg2, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Float2ObjectOpenCustomHashMap(float[] arg0, java.lang.Object[] arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object removeEntry(int arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.minN, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object removeNullEntry() {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.floats.AbstractFloat2ObjectMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(float arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, float arg1, java.lang.Object arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(float arg0, java.lang.Object arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.find, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.mask, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(float arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(float arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(float arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.Objects.equals, java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getOrDefault(float arg0, java.lang.Object arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putIfAbsent(float arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.find, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(float arg0, java.lang.Object arg1) {
        // Байткод инструкций: 104
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, java.util.Objects.equals, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(float arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.find, java.util.Objects.equals
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(float arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(float arg0, java.util.function.DoubleFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.find, java.util.function.DoubleFunction.apply, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.find, java.lang.Float.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(float arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.find, java.lang.Float.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(float arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.find, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.insert, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.floats.Float2ObjectMap$FastEntrySet float2ObjectEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 109
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [F.clone, [Ljava.lang.Object;.clone
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.keys, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.values, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.entries, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 87
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, java.lang.Object.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeFloat, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.key, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.value, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 102
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readFloat, java.io.ObjectInputStream.readObject и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.size, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.f, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.n, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet float2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.float2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$300(it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$400(it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.floats.Float2ObjectOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
