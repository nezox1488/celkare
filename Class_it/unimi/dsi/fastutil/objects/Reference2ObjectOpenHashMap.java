package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/Reference2ObjectOpenHashMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Reference2ObjectOpenHashMap extends it.unimi.dsi.fastutil.objects.AbstractReference2ObjectMap implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient java.lang.Object[] value;
    protected transient int mask;
    protected transient boolean containsNullKey;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;
    protected transient it.unimi.dsi.fastutil.objects.Reference2ObjectMap$FastEntrySet entries;
    protected transient it.unimi.dsi.fastutil.objects.ReferenceSet keys;
    protected transient it.unimi.dsi.fastutil.objects.ObjectCollection values;

    // ========== МЕТОДЫ ==========

    public Reference2ObjectOpenHashMap(int arg0, float arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReference2ObjectMap.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ObjectOpenHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ObjectOpenHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ObjectOpenHashMap(java.util.Map arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ObjectOpenHashMap(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ObjectOpenHashMap(it.unimi.dsi.fastutil.objects.Reference2ObjectMap arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectMap.size, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ObjectOpenHashMap(it.unimi.dsi.fastutil.objects.Reference2ObjectMap arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ObjectOpenHashMap(java.lang.Object[] arg0, java.lang.Object[] arg1, float arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "The key array and the value ar...", " and ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reference2ObjectOpenHashMap(java.lang.Object[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object removeEntry(int arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.shiftKeys, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.minN, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object removeNullEntry() {
        // Байткод инструкций: 52
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.ensureCapacity, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractReference2ObjectMap.putAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int find(java.lang.Object arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void insert(int arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.find, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.insert
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.defRetValue, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.Reference2ObjectMap$FastEntrySet reference2ObjectEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap$MapEntrySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap$KeySet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap$1.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 107
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.realSize, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.mask, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap clone() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.keys, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.values, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.entries, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 92
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.realSize, java.lang.System.identityHashCode, java.lang.Object.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap$MapIterator.<init>, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap$MapIterator.nextEntry, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.key, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.value, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 97
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.lang.System.identityHashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.size, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.f, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.n, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.maxFill, it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet reference2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.reference2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$300(it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.removeNullEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$400(it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap.removeEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
