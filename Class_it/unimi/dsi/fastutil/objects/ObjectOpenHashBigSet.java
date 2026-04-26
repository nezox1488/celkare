package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ObjectOpenHashBigSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ObjectOpenHashBigSet extends it.unimi.dsi.fastutil.objects.AbstractObjectSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash, it.unimi.dsi.fastutil.Size64 {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[][] key;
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
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.mask, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashBigSet(long arg0, float arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.ObjectBigArrays.newBigArray и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.f, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.minN, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.maxFill, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashBigSet(long arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashBigSet() {
        // Байткод инструкций: 5
        // Числовые константы: 16, 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashBigSet(java.util.Collection arg0, float arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.<init>, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashBigSet(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashBigSet(it.unimi.dsi.fastutil.objects.ObjectCollection arg0, float arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectCollection.size, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.<init>, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashBigSet(it.unimi.dsi.fastutil.objects.ObjectCollection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashBigSet(java.util.Iterator arg0, float arg1) {
        // Байткод инструкций: 16
        // Числовые константы: 16
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashBigSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashBigSet(java.lang.Object[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.<init>, it.unimi.dsi.fastutil.objects.ObjectArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashBigSet(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashBigSet(java.lang.Object[] arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectOpenHashBigSet(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void ensureCapacity(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.f, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 35
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.Size64.size64, java.util.Collection.size, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.ensureCapacity, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.size64, it.unimi.dsi.fastutil.objects.AbstractObjectSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 113
        // Числовые константы: 2
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.mask, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object addOrGet(java.lang.Object arg0) {
        // Байткод инструкций: 113
        // Числовые константы: 2
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.mask, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void shiftKeys(long arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, it.unimi.dsi.fastutil.objects.ObjectBigArrays.set, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Числовые константы: 134217728, 4, 16, 2
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.shiftKeys, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.size, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.minN, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 37
        // Числовые константы: 4, 16, 2
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.size, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.minN, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.removeNullEntry, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.mask, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.mask, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, java.lang.Object.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.mask, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.size, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 35
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.size, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.f, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(long arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.f, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(long arg0) {
        // Байткод инструкций: 162
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.newBigArray, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.realSize, java.lang.Object.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.initMasks и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.f, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long size64() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet clone() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.objects.ObjectBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 85
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.realSize, java.lang.Object.hashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.segmentMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.ObjectIterator.next, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 111
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.ObjectBigArrays.newBigArray, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.initMasks и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.size, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.f, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.maxFill, it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.key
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectOpenHashBigSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
