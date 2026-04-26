package it.unimi.dsi.fastutil.objects;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/objects/ReferenceOpenHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ReferenceOpenHashSet extends it.unimi.dsi.fastutil.objects.AbstractReferenceSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient java.lang.Object[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public ReferenceOpenHashSet(int arg0, float arg1) {
        // Байткод инструкций: 56
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractReferenceSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.f, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.minN, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.mask, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashSet(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashSet() {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashSet(java.util.Collection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.<init>, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashSet(java.util.Collection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashSet(it.unimi.dsi.fastutil.objects.ReferenceCollection arg0, float arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceCollection.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.<init>, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashSet(it.unimi.dsi.fastutil.objects.ReferenceCollection arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashSet(java.util.Iterator arg0, float arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashSet(java.util.Iterator arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashSet(java.lang.Object[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.<init>, it.unimi.dsi.fastutil.objects.ObjectArrays.ensureOffsetLength, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashSet(java.lang.Object[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashSet(java.lang.Object[] arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReferenceOpenHashSet(java.lang.Object[] arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.f, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.f, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.ensureCapacity, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.tryCapacity, it.unimi.dsi.fastutil.objects.AbstractReferenceSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.mask, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.shiftKeys, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.minN, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.removeNullEntry, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.containsNull, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.objects.ObjectIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.f, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.f, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.realSize, java.lang.System.identityHashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.mask, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.f, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet clone() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.key, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.containsNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 41
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.realSize, java.lang.System.identityHashCode
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.objects.ObjectIterator.next, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 86
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readObject, java.lang.System.identityHashCode и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.size, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.f, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.n, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.maxFill, it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.mask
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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
