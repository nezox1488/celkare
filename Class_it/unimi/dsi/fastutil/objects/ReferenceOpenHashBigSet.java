package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ReferenceOpenHashBigSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ReferenceOpenHashBigSet extends it.unimi.dsi.fastutil.objects.AbstractReferenceSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash, it.unimi.dsi.fastutil.Size64 {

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
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.mask, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashBigSet(long arg0, float arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReferenceSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.ObjectBigArrays.newBigArray и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.f, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.minN, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.maxFill, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashBigSet(long arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashBigSet() {
        // Байткод инструкций: 5
        // Числовые константы: 16, 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashBigSet(java.util.Collection arg0, float arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.<init>, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashBigSet(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashBigSet(it.unimi.dsi.fastutil.objects.ReferenceCollection arg0, float arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceCollection.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.<init>, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashBigSet(it.unimi.dsi.fastutil.objects.ReferenceCollection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashBigSet(java.util.Iterator arg0, float arg1) {
        // Байткод инструкций: 16
        // Числовые константы: 16
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashBigSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashBigSet(java.lang.Object[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.<init>, it.unimi.dsi.fastutil.objects.ObjectArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashBigSet(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashBigSet(java.lang.Object[] arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashBigSet(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void ensureCapacity(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.f, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 35
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.Size64.size64, java.util.Collection.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.ensureCapacity, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.size64, it.unimi.dsi.fastutil.objects.AbstractReferenceSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 114
        // Числовые константы: 2
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.mask, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(long arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.get, it.unimi.dsi.fastutil.objects.ObjectBigArrays.set, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Числовые константы: 134217728, 4, 16, 2
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.shiftKeys, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.minN, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 37
        // Числовые константы: 4, 16, 2
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.minN, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 97
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.mask, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.mask, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.baseMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 35
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.f, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(long arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.f, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(long arg0) {
        // Байткод инструкций: 165
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ObjectBigArrays.newBigArray, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.realSize, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.initMasks и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.segmentMask, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.f, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long size64() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet clone() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, it.unimi.dsi.fastutil.objects.ObjectBigArrays.copy
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 86
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.realSize, java.lang.System.identityHashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.segmentMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.ObjectIterator.next, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 114
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.bigArraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.ObjectBigArrays.newBigArray, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.initMasks и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.f, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.maxFill, it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.key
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashBigSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
