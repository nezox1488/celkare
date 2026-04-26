package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleOpenHashBigSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DoubleOpenHashBigSet extends it.unimi.dsi.fastutil.doubles.AbstractDoubleSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash, it.unimi.dsi.fastutil.Size64 {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient double[][] key;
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
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.mask, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet(long arg0, float arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.newBigArray и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.f, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.minN, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.maxFill, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet(long arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet() {
        // Байткод инструкций: 5
        // Числовые константы: 16, 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet(java.util.Collection arg0, float arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0, float arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.size, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet(it.unimi.dsi.fastutil.doubles.DoubleIterator arg0, float arg1) {
        // Байткод инструкций: 16
        // Числовые константы: 16
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet(it.unimi.dsi.fastutil.doubles.DoubleIterator arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet(java.util.Iterator arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleIterators.asDoubleIterator, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleIterators.asDoubleIterator, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet(double[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureOffsetLength, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet(double[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet(double[] arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenHashBigSet(double[] arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void ensureCapacity(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.f, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 35
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.Size64.size64, java.util.Collection.size, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.ensureCapacity, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.size64, it.unimi.dsi.fastutil.doubles.AbstractDoubleSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0) {
        // Байткод инструкций: 35
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.Size64.size64, it.unimi.dsi.fastutil.doubles.DoubleCollection.size, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.ensureCapacity, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.size64, it.unimi.dsi.fastutil.doubles.AbstractDoubleSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(double arg0) {
        // Байткод инструкций: 125
        // Числовые константы: 2
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.mask, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(long arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.set, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Числовые константы: 134217728, 4, 16, 2
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.shiftKeys, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.size, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.minN, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 37
        // Числовые константы: 4, 16, 2
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.size, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.minN, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(double arg0) {
        // Байткод инструкций: 108
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.removeNullEntry, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.mask, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(double arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.mask, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.size, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.DoubleIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 35
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.size, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.f, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(long arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.f, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(long arg0) {
        // Байткод инструкций: 170
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.newBigArray, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.realSize, java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.f, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long size64() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet clone() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.HashCommon.double2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.segmentMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 119
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.newBigArray, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.initMasks и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.size, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.f, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.maxFill, it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.key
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
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenHashBigSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
