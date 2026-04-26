package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2ReferenceOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Char2ReferenceOpenHashMap extends it.unimi.dsi.fastutil.chars.AbstractChar2ReferenceMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient char[] key;
    protected transient java.lang.Object[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.chars.Char2ReferenceMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.chars.CharSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceCollection values;

    // ========== МЕТОДЫ ==========

    public Char2ReferenceOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2ReferenceMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.minN, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.mask, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ReferenceOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ReferenceOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ReferenceOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.<init>, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ReferenceOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ReferenceOpenHashMap(it.unimi.dsi.fastutil.chars.Char2ReferenceMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceMap.size, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.<init>, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ReferenceOpenHashMap(it.unimi.dsi.fastutil.chars.Char2ReferenceMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ReferenceOpenHashMap(char[] arg0, java.lang.Object[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ReferenceOpenHashMap(char[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object removeEntry(int arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.minN, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object removeNullEntry() {
        // Байткод инструкций: 46
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.chars.AbstractChar2ReferenceMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(char arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, char arg1, java.lang.Object arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.find, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.mask, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(char arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(char arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(char arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getOrDefault(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object putIfAbsent(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.find, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean remove(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean replace(char arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object replace(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.find
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfAbsent(char arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.find, java.util.function.IntFunction.apply, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object computeIfPresent(char arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.find, java.lang.Character.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.removeNullEntry
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object compute(char arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.find, java.lang.Character.valueOf, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object merge(char arg0, java.lang.Object arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 65
        // Вызовы методов: java.util.Objects.requireNonNull, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.find, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.insert, java.util.function.BiFunction.apply, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.removeNullEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.chars.Char2ReferenceMap$FastEntrySet char2ReferenceEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.realSize, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.mask, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [C.clone, [Ljava.lang.Object;.clone
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.keys, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.values, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.entries, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.realSize, java.lang.System.identityHashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeChar, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.key, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.value, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 94
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readChar, java.io.ObjectInputStream.readObject и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.size, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.f, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.n, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.maxFill, it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2ReferenceEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.char2ReferenceEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$300(it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$400(it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ReferenceOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
