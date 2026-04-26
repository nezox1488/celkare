package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatOpenCustomHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FloatOpenCustomHashSet extends it.unimi.dsi.fastutil.floats.AbstractFloatSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient float[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected it.unimi.dsi.fastutil.floats.FloatHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public FloatOpenCustomHashSet(int arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 59
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.f, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.minN, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenCustomHashSet(int arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenCustomHashSet(it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenCustomHashSet(java.util.Collection arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenCustomHashSet(java.util.Collection arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenCustomHashSet(it.unimi.dsi.fastutil.floats.FloatCollection arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.size, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenCustomHashSet(it.unimi.dsi.fastutil.floats.FloatCollection arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenCustomHashSet(it.unimi.dsi.fastutil.floats.FloatIterator arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenCustomHashSet(it.unimi.dsi.fastutil.floats.FloatIterator arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenCustomHashSet(java.util.Iterator arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIterators.asFloatIterator, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenCustomHashSet(java.util.Iterator arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIterators.asFloatIterator, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenCustomHashSet(float[] arg0, int arg1, int arg2, float arg3, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.floats.FloatArrays.ensureOffsetLength, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenCustomHashSet(float[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg3) {
        // Байткод инструкций: 8
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenCustomHashSet(float[] arg0, float arg1, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatOpenCustomHashSet(float[] arg0, it.unimi.dsi.fastutil.floats.FloatHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.f, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.f, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(it.unimi.dsi.fastutil.floats.FloatCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.size, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.floats.AbstractFloatSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.floats.AbstractFloatSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(float arg0) {
        // Байткод инструкций: 101
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.mask, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.minN, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(float arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.removeNullEntry, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(float arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.floats.FloatIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.f, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.f, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.mask, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet clone() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [F.clone
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 36
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.realSize, java.lang.Float.floatToIntBits, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.key, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 91
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readFloat, it.unimi.dsi.fastutil.floats.FloatHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.size, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.f, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.n, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.maxFill, it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.mask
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
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatOpenCustomHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
