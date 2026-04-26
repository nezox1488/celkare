package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2ReferenceOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Byte2ReferenceOpenCustomHashMap extends it.unimi.dsi.fastutil.bytes.AbstractByte2ReferenceMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient byte[] key;
    protected transient java.lang.Object[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected it.unimi.dsi.fastutil.bytes.ByteHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.bytes.Byte2ReferenceMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.bytes.ByteSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceCollection values;

    // ========== МЕТОДЫ ==========

    public Byte2ReferenceOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 66
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2ReferenceMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.minN, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ReferenceOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ReferenceOpenCustomHashMap(it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ReferenceOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ReferenceOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ReferenceOpenCustomHashMap(it.unimi.dsi.fastutil.bytes.Byte2ReferenceMap arg0, float arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceMap.size, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ReferenceOpenCustomHashMap(it.unimi.dsi.fastutil.bytes.Byte2ReferenceMap arg0, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ReferenceOpenCustomHashMap(byte[] arg0, java.lang.Object[] arg1, float arg2, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2ReferenceOpenCustomHashMap(byte[] arg0, java.lang.Object[] arg1, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.ByteHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object removeEntry(int arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.minN, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object removeNullEntry() {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.bytes.AbstractByte2ReferenceMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(byte arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, byte arg1, java.lang.Object arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(byte arg0, java.lang.Object arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(byte arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(byte arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(byte arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getOrDefault(byte arg0, java.lang.Object arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putIfAbsent(byte arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(byte arg0, java.lang.Object arg1) {
        // Байткод инструкций: 99
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(byte arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(byte arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(byte arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.find, java.util.function.IntFunction.apply, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.find, java.lang.Byte.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(byte arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.find, java.lang.Byte.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(byte arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.find, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.insert, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ReferenceMap$FastEntrySet byte2ReferenceEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 106
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap clone() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [B.clone, [Ljava.lang.Object;.clone
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.keys, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.values, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.entries, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 86
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, java.lang.System.identityHashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeByte, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.value, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 101
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readByte, java.io.ObjectInputStream.readObject и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.size, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.f, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2ReferenceEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.byte2ReferenceEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$300(it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$400(it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2ReferenceOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
