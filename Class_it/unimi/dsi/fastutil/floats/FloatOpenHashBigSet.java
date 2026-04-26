package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatOpenHashBigSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FloatOpenHashBigSet extends it.unimi.dsi.fastutil.floats.AbstractFloatSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash, it.unimi.dsi.fastutil.Size64 {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient float[][] key;
    protected transient long mask;
    protected transient int segmentMask;
    protected transient int baseMask;
    protected transient boolean containsNull;
    protected transient long n;
    protected transient long maxFill;
    protected final transient long minN;
    protected final float field11;
    protected long size;

    // ========== МЕТОДЫ ==========

    private void initMasks() {
        // Байткод инструкций: 23
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.n, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.mask, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.key, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet(long arg0, float arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.FloatBigArrays.newBigArray и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.n, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.f, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.minN, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.maxFill, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet(long arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet() {
        // Байткод инструкций: 5
        // Числовые константы: 16, 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet(java.util.Collection arg0, float arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.<init>, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet(it.unimi.dsi.fastutil.floats.FloatCollection arg0, float arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.size, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.<init>, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet(it.unimi.dsi.fastutil.floats.FloatCollection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet(it.unimi.dsi.fastutil.floats.FloatIterator arg0, float arg1) {
        // Байткод инструкций: 16
        // Числовые константы: 16
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.<init>, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet(it.unimi.dsi.fastutil.floats.FloatIterator arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet(java.util.Iterator arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIterators.asFloatIterator, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIterators.asFloatIterator, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet(float[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.<init>, it.unimi.dsi.fastutil.floats.FloatArrays.ensureOffsetLength, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet(float[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet(float[] arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenHashBigSet(float[] arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void ensureCapacity(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.f, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 35
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.Size64.size64, java.util.Collection.size, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.ensureCapacity, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.size64, it.unimi.dsi.fastutil.floats.AbstractFloatSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(it.unimi.dsi.fastutil.floats.FloatCollection arg0) {
        // Байткод инструкций: 35
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.Size64.size64, it.unimi.dsi.fastutil.floats.FloatCollection.size, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.ensureCapacity, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.size64, it.unimi.dsi.fastutil.floats.AbstractFloatSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(float arg0) {
        // Байткод инструкций: 118
        // Числовые константы: 2
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.key, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.mask, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(long arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.get, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatBigArrays.set, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.key, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Числовые константы: 134217728, 4, 16, 2
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.shiftKeys, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.size, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.n, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.minN, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 37
        // Числовые константы: 4, 16, 2
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.size, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.n, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.minN, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(float arg0) {
        // Байткод инструкций: 101
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.key, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.mask, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0) {
        // Байткод инструкций: 89
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.key, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.mask, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.size, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 35
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.size, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.f, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(long arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.f, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(long arg0) {
        // Байткод инструкций: 165
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.newBigArray, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.key, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.n, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.f, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long size64() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet clone() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.floats.FloatBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.key, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 78
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.float2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.key, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.segmentMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 114
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.FloatBigArrays.newBigArray, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.initMasks и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.size, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.f, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.n, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.maxFill, it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenHashBigSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
