package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharOpenCustomHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CharOpenCustomHashSet extends it.unimi.dsi.fastutil.chars.AbstractCharSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient char[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected it.unimi.dsi.fastutil.chars.CharHash$Strategy strategy;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public CharOpenCustomHashSet(int arg0, float arg1, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg2) {
        // Байткод инструкций: 59
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractCharSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.f, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.minN, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharOpenCustomHashSet(int arg0, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharOpenCustomHashSet(it.unimi.dsi.fastutil.chars.CharHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharOpenCustomHashSet(java.util.Collection arg0, float arg1, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharOpenCustomHashSet(java.util.Collection arg0, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharOpenCustomHashSet(it.unimi.dsi.fastutil.chars.CharCollection arg0, float arg1, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharCollection.size, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharOpenCustomHashSet(it.unimi.dsi.fastutil.chars.CharCollection arg0, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharOpenCustomHashSet(it.unimi.dsi.fastutil.chars.CharIterator arg0, float arg1, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.chars.CharIterator.hasNext, it.unimi.dsi.fastutil.chars.CharIterator.nextChar, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharOpenCustomHashSet(it.unimi.dsi.fastutil.chars.CharIterator arg0, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharOpenCustomHashSet(java.util.Iterator arg0, float arg1, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterators.asCharIterator, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharOpenCustomHashSet(java.util.Iterator arg0, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterators.asCharIterator, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharOpenCustomHashSet(char[] arg0, int arg1, int arg2, float arg3, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.chars.CharArrays.ensureOffsetLength, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharOpenCustomHashSet(char[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg3) {
        // Байткод инструкций: 8
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharOpenCustomHashSet(char[] arg0, float arg1, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharOpenCustomHashSet(char[] arg0, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.CharHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.f, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.f, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(it.unimi.dsi.fastutil.chars.CharCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharCollection.size, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.chars.AbstractCharSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.chars.AbstractCharSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(char arg0) {
        // Байткод инструкций: 99
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHash$Strategy.equals, it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.mask, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.minN, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 40
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(char arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHash$Strategy.equals, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.removeNullEntry, it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(char arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHash$Strategy.equals, it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.chars.CharIterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.f, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.f, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.mask, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet clone() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [C.clone
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 35
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.chars.CharIterator.nextChar, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 89
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readChar, it.unimi.dsi.fastutil.chars.CharHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.f, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.maxFill, it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.mask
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
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharOpenCustomHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
