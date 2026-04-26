package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2BooleanLinkedOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Reference2BooleanLinkedOpenHashMap extends it.unimi.dsi.fastutil.objects.AbstractReference2BooleanSortedMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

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
    protected transient it.unimi.dsi.fastutil.objects.Reference2BooleanSortedMap$FastSortedEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceSortedSet keys;
    protected transient it.unimi.dsi.fastutil.booleans.BooleanCollection values;

    // ========== МЕТОДЫ ==========

    public Reference2BooleanLinkedOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2BooleanSortedMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanLinkedOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanLinkedOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanLinkedOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanLinkedOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanLinkedOpenHashMap(it.unimi.dsi.fastutil.objects.Reference2BooleanMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanLinkedOpenHashMap(it.unimi.dsi.fastutil.objects.Reference2BooleanMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanLinkedOpenHashMap(java.lang.Object[] arg0, boolean[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2BooleanLinkedOpenHashMap(java.lang.Object[] arg0, boolean[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 50
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.fixPointers, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractReference2BooleanSortedMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 92
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean put(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean removeBoolean(java.lang.Object arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean setValue(int arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeFirstBoolean() {
        // Байткод инструкций: 87
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeLastBoolean() {
        // Байткод инструкций: 89
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getAndMoveToFirst(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.moveIndexToFirst, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getAndMoveToLast(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.moveIndexToLast, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAndMoveToFirst(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 164
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.moveIndexToFirst, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.setValue, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putAndMoveToLast(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 164
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.moveIndexToLast, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.setValue, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getBoolean(java.lang.Object arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 40
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getOrDefault(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putIfAbsent(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 90
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeBooleanIfAbsent(java.lang.Object arg0, java.util.function.Predicate arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.find, java.util.function.Predicate.test, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeBooleanIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.find, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.removeNullEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeBoolean(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.find, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean mergeBoolean(java.lang.Object arg0, boolean arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.insert, java.lang.Boolean.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.last, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object firstKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object lastKey() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Reference2BooleanSortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Reference2BooleanSortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.Reference2BooleanSortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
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

    public it.unimi.dsi.fastutil.objects.Reference2BooleanSortedMap$FastSortedEntrySet reference2BooleanEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSortedSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 187
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.first, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.link, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap clone() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [Z.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.keys, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.values, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.entries, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 76
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.realSize, java.lang.System.identityHashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 182
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readBoolean и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.maxFill, it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSortedSet reference2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.reference2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSet keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet reference2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.reference2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap tailMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.tailMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap headMap(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.headMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap subMap(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.subMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$100(it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$200(it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2BooleanLinkedOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
