package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2CharOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Reference2CharOpenHashMap extends it.unimi.dsi.fastutil.objects.AbstractReference2CharMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient char[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.objects.Reference2CharMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceSet keys;
    protected transient it.unimi.dsi.fastutil.chars.CharCollection values;

    // ========== МЕТОДЫ ==========

    public Reference2CharOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2CharMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharOpenHashMap(it.unimi.dsi.fastutil.objects.Reference2CharMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharMap.size, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharOpenHashMap(it.unimi.dsi.fastutil.objects.Reference2CharMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharOpenHashMap(java.lang.Object[] arg0, char[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2CharOpenHashMap(java.lang.Object[] arg0, char[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private char removeEntry(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private char removeNullEntry() {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractReference2CharMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, char arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char put(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char removeChar(java.lang.Object arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char getChar(java.lang.Object arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(char arg0) {
        // Байткод инструкций: 40
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char getOrDefault(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char putIfAbsent(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean remove(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 90
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(java.lang.Object arg0, char arg1, char arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char replace(java.lang.Object arg0, char arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeCharIfAbsent(java.lang.Object arg0, java.util.function.ToIntFunction arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.find, java.util.function.ToIntFunction.applyAsInt, it.unimi.dsi.fastutil.SafeMath.safeIntToChar, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeCharIfPresent(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.find, java.lang.Character.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.removeNullEntry
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char computeChar(java.lang.Object arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.find, java.lang.Character.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char mergeChar(java.lang.Object arg0, char arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 58
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.insert, java.lang.Character.valueOf, java.util.function.BiFunction.apply и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.Reference2CharMap$FastEntrySet reference2CharEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 107
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.realSize, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [C.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.keys, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.values, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.entries, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.realSize, java.lang.System.identityHashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 97
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readChar и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.maxFill, it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet reference2CharEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.reference2CharEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static char access$300(it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    static char access$400(it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2CharOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

}
