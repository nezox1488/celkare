package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Object2BooleanLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2BooleanLinkedOpenHashMap extends it.unimi.dsi.fastutil.objects.AbstractObject2BooleanSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient boolean[] value;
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
    protected transient it.unimi.dsi.fastutil.objects.Object2BooleanSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ObjectSortedSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;

    // ========== МЕТОДЫ ==========

    public Object2BooleanLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObject2BooleanSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenHashMap(it.unimi.dsi.fastutil.objects.Object2BooleanMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenHashMap(it.unimi.dsi.fastutil.objects.Object2BooleanMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenHashMap(java.lang.Object[] arg0, boolean[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2BooleanLinkedOpenHashMap(java.lang.Object[] arg0, boolean[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractObject2BooleanSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean put(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.find, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean removeBoolean(java.lang.Object arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.removeNullEntry, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean setValue(int arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeFirstBoolean() {
        // Байткод инструкций: 87
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeLastBoolean() {
        // Байткод инструкций: 89
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getAndMoveToFirst(java.lang.Object arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.moveIndexToFirst, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getAndMoveToLast(java.lang.Object arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.moveIndexToLast, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAndMoveToFirst(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 163
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.setValue, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAndMoveToLast(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 163
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.setValue, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getBoolean(java.lang.Object arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getOrDefault(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putIfAbsent(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.find, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 89
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.removeNullEntry, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeBooleanIfAbsent(java.lang.Object arg0, java.util.function.Predicate arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.find, java.util.function.Predicate.test, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeBooleanIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.find, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.removeNullEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeBoolean(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.find, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean mergeBoolean(java.lang.Object arg0, boolean arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.find, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.insert, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.last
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 185
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [Z.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.values, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.realSize, java.lang.Object.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 180
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readBoolean и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.mask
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.object2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet object2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.object2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$100(it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$200(it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
