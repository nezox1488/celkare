package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2IntOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Reference2IntOpenHashMap extends it.unimi.dsi.fastutil.objects.AbstractReference2IntMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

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
    protected transient it.unimi.dsi.fastutil.objects.Reference2IntMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceSet keys;
    protected transient it.unimi.dsi.fastutil.ints.IntCollection values;

    // ========== МЕТОДЫ ==========

    public Reference2IntOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2IntMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2IntOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2IntOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2IntOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2IntOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2IntOpenHashMap(it.unimi.dsi.fastutil.objects.Reference2IntMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntMap.size, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2IntOpenHashMap(it.unimi.dsi.fastutil.objects.Reference2IntMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2IntOpenHashMap(java.lang.Object[] arg0, int[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2IntOpenHashMap(java.lang.Object[] arg0, int[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int removeNullEntry() {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractReference2IntMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, int arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int put(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int addToValue(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int addTo(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 106
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.addToValue, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int removeInt(java.lang.Object arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(java.lang.Object arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 40
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getOrDefault(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int putIfAbsent(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 90
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int replace(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIntIfAbsent(java.lang.Object arg0, java.util.function.ToIntFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.find, java.util.function.ToIntFunction.applyAsInt, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeIntIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.find, java.lang.Integer.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.removeNullEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int computeInt(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.find, java.lang.Integer.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int mergeInt(java.lang.Object arg0, int arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.insert, java.lang.Integer.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.Reference2IntMap$FastEntrySet reference2IntEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 107
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.realSize, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [I.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.keys, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.values, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.entries, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.realSize, java.lang.System.identityHashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 97
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readInt и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.maxFill, it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet reference2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.reference2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$300(it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$400(it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
