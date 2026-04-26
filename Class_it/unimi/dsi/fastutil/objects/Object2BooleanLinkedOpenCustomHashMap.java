package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2BooleanLinkedOpenCustomHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2BooleanLinkedOpenCustomHashMap extends it.unimi.dsi.fastutil.objects.AbstractObject2BooleanSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient boolean[] value;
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
    protected transient it.unimi.dsi.fastutil.objects.Object2BooleanSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;

    // ========== МЕТОДЫ ==========

    public Object2BooleanLinkedOpenCustomHashMap(int arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 79
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2BooleanSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenCustomHashMap(int arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenCustomHashMap(it.unimi.dsi.fastutil.Hash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenCustomHashMap(java.util.Map arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenCustomHashMap(java.util.Map arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenCustomHashMap(it.unimi.dsi.fastutil.objects.Object2BooleanMap arg0, float arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenCustomHashMap(it.unimi.dsi.fastutil.objects.Object2BooleanMap arg0, it.unimi.dsi.fastutil.Hash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenCustomHashMap(java.lang.Object[] arg0, boolean[] arg1, float arg2, it.unimi.dsi.fastutil.Hash$Strategy arg3) {
        // Байткод инструкций: 52
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenCustomHashMap(java.lang.Object[] arg0, boolean[] arg1, it.unimi.dsi.fastutil.Hash$Strategy arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.Hash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.minN, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractObject2BooleanSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean put(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.mask, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean removeBoolean(java.lang.Object arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean setValue(int arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeFirstBoolean() {
        // Байткод инструкций: 87
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.link, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeLastBoolean() {
        // Байткод инструкций: 89
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.link, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getAndMoveToFirst(java.lang.Object arg0) {
        // Байткод инструкций: 92
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getAndMoveToLast(java.lang.Object arg0) {
        // Байткод инструкций: 92
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.moveIndexToLast, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAndMoveToFirst(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 173
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.setValue, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAndMoveToLast(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 173
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.moveIndexToLast, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.setValue, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getBoolean(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getOrDefault(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putIfAbsent(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 99
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.removeNullEntry, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeBooleanIfAbsent(java.lang.Object arg0, java.util.function.Predicate arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.find, java.util.function.Predicate.test, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeBooleanIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.find, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.Hash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeBoolean(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.find, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.Hash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean mergeBoolean(java.lang.Object arg0, boolean arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.find, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.insert, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.last, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2BooleanSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2BooleanSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Object2BooleanSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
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

    public it.unimi.dsi.fastutil.objects.Object2BooleanSortedMap$FastSortedEntrySet object2BooleanEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 191
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.Hash$Strategy.equals, it.unimi.dsi.fastutil.Hash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.first, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.link, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap clone() {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [Z.clone, [J.clone и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.keys, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.values, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.entries, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 77
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.realSize, it.unimi.dsi.fastutil.Hash$Strategy.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 186
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readBoolean и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.f, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.maxFill, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet object2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.object2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.object2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$100(it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$200(it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenCustomHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
