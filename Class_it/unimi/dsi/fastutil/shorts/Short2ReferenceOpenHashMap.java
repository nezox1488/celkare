package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/Short2ReferenceOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Short2ReferenceOpenHashMap extends it.unimi.dsi.fastutil.shorts.AbstractShort2ReferenceMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient short[] key;
    protected transient java.lang.Object[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.shorts.Short2ReferenceMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.shorts.ShortSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceCollection values;

    // ========== МЕТОДЫ ==========

    public Short2ReferenceOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.AbstractShort2ReferenceMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.minN, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceOpenHashMap(it.unimi.dsi.fastutil.shorts.Short2ReferenceMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceMap.size, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.<init>, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceOpenHashMap(it.unimi.dsi.fastutil.shorts.Short2ReferenceMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceOpenHashMap(short[] arg0, java.lang.Object[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Short2ReferenceOpenHashMap(short[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object removeEntry(int arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.minN, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object removeNullEntry() {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.shorts.AbstractShort2ReferenceMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(short arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, short arg1, java.lang.Object arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(short arg0, java.lang.Object arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(short arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(short arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getOrDefault(short arg0, java.lang.Object arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putIfAbsent(short arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(short arg0, java.lang.Object arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(short arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(short arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(short arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.find, java.util.function.IntFunction.apply, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(short arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.find, java.lang.Short.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.removeNullEntry
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.defRetValue, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(short arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.find, java.lang.Short.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(short arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 65
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.find, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.insert, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.shorts.Short2ReferenceMap$FastEntrySet short2ReferenceEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.realSize, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.mask, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [S.clone, [Ljava.lang.Object;.clone
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.keys, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.values, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.entries, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.realSize, java.lang.System.identityHashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeShort, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 94
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readShort, java.io.ObjectInputStream.readObject и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.size, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.f, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.maxFill, it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet short2ReferenceEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.short2ReferenceEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$300(it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$400(it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.Short2ReferenceOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
