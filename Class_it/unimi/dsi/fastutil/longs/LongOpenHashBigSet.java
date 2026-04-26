package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/LongOpenHashBigSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LongOpenHashBigSet extends it.unimi.dsi.fastutil.longs.AbstractLongSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash, it.unimi.dsi.fastutil.Size64 {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient long[][] key;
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
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.n, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.mask, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.key, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet(long arg0, float arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.LongBigArrays.newBigArray и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.n, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.f, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.minN, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.maxFill, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet(long arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet() {
        // Байткод инструкций: 5
        // Числовые константы: 16, 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet(java.util.Collection arg0, float arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.<init>, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet(it.unimi.dsi.fastutil.longs.LongCollection arg0, float arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongCollection.size, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.<init>, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet(it.unimi.dsi.fastutil.longs.LongCollection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet(it.unimi.dsi.fastutil.longs.LongIterator arg0, float arg1) {
        // Байткод инструкций: 16
        // Числовые константы: 16
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.<init>, it.unimi.dsi.fastutil.longs.LongIterator.hasNext, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet(it.unimi.dsi.fastutil.longs.LongIterator arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet(java.util.Iterator arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterators.asLongIterator, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterators.asLongIterator, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet(long[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.<init>, it.unimi.dsi.fastutil.longs.LongArrays.ensureOffsetLength, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet(long[] arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongOpenHashBigSet(long[] arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void ensureCapacity(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.f, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 35
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.Size64.size64, java.util.Collection.size, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.ensureCapacity, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.size64, it.unimi.dsi.fastutil.longs.AbstractLongSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(it.unimi.dsi.fastutil.longs.LongCollection arg0) {
        // Байткод инструкций: 35
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.Size64.size64, it.unimi.dsi.fastutil.longs.LongCollection.size, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.ensureCapacity, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.size64, it.unimi.dsi.fastutil.longs.AbstractLongSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(long arg0) {
        // Байткод инструкций: 117
        // Числовые константы: 2
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.key, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.mask, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(long arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.get, it.unimi.dsi.fastutil.longs.LongBigArrays.set, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.key, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Числовые константы: 134217728, 4, 16, 2
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.shiftKeys, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.size, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.n, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.minN, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 37
        // Числовые константы: 4, 16, 2
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.size, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.n, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.minN, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(long arg0) {
        // Байткод инструкций: 100
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.removeNullEntry, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.key, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.mask, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(long arg0) {
        // Байткод инструкций: 88
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.key, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.mask, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.size, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.longs.LongIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 35
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.size, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.f, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(long arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.f, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(long arg0) {
        // Байткод инструкций: 166
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.newBigArray, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.realSize, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.initMasks, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.key, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.n, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.f, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long size64() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.longs.LongOpenHashBigSet clone() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.longs.LongBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.key, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 79
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.realSize, it.unimi.dsi.fastutil.HashCommon.long2int и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.key, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.segmentMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 115
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.longs.LongBigArrays.newBigArray, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.initMasks и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.size, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.f, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.n, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.maxFill, it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.key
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
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongOpenHashBigSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
