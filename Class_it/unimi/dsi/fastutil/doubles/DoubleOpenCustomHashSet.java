package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleOpenCustomHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DoubleOpenCustomHashSet extends it.unimi.dsi.fastutil.doubles.AbstractDoubleSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient double[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public DoubleOpenCustomHashSet(int arg0, float arg1, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg2) {
        // Байткод инструкций: 59
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.f, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.minN, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenCustomHashSet(int arg0, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenCustomHashSet(it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenCustomHashSet(java.util.Collection arg0, float arg1, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenCustomHashSet(java.util.Collection arg0, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenCustomHashSet(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0, float arg1, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.size, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenCustomHashSet(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenCustomHashSet(it.unimi.dsi.fastutil.doubles.DoubleIterator arg0, float arg1, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenCustomHashSet(it.unimi.dsi.fastutil.doubles.DoubleIterator arg0, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenCustomHashSet(java.util.Iterator arg0, float arg1, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleIterators.asDoubleIterator, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenCustomHashSet(java.util.Iterator arg0, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleIterators.asDoubleIterator, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenCustomHashSet(double[] arg0, int arg1, int arg2, float arg3, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureOffsetLength, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenCustomHashSet(double[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg3) {
        // Байткод инструкций: 8
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenCustomHashSet(double[] arg0, float arg1, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleOpenCustomHashSet(double[] arg0, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.f, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.f, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.size, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.size, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.doubles.AbstractDoubleSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.size, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.doubles.AbstractDoubleSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(double arg0) {
        // Байткод инструкций: 105
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.mask, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.size, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.minN, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.size, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(double arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.removeNullEntry, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(double arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.size, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.size, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.f, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.f, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 91
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.mask, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet clone() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [D.clone
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 38
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.realSize, java.lang.Double.doubleToLongBits, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.key, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 95
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readDouble, it.unimi.dsi.fastutil.doubles.DoubleHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.size, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.f, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.n, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.maxFill, it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.mask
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
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleOpenCustomHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
