package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/CharLinkedOpenCustomHashSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CharLinkedOpenCustomHashSet extends it.unimi.dsi.fastutil.chars.AbstractCharSortedSet implements java.io.Serializable, java.lang.Cloneable, it.unimi.dsi.fastutil.Hash {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 0;
    private static final boolean ASSERTS = 0;
    protected transient char[] key;
    protected transient int mask;
    protected transient boolean containsNull;
    protected it.unimi.dsi.fastutil.chars.CharHash$Strategy strategy;
    protected transient int first;
    protected transient int last;
    protected transient long[] link;
    protected transient int n;
    protected transient int maxFill;
    protected final transient int minN;
    protected int size;
    protected final float field11;

    // ========== МЕТОДЫ ==========

    public CharLinkedOpenCustomHashSet(int arg0, float arg1, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg2) {
        // Байткод инструкций: 72
        // Строковые константы: "Load factor must be greater th...", "The expected number of element..."
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractCharSortedSet.<init>, java.lang.IllegalArgumentException.<init>, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharLinkedOpenCustomHashSet(int arg0, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.chars.CharHash$Strategy arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharLinkedOpenCustomHashSet(java.util.Collection arg0, float arg1, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharLinkedOpenCustomHashSet(java.util.Collection arg0, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.chars.CharCollection arg0, float arg1, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharCollection.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.chars.CharCollection arg0, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.chars.CharIterator arg0, float arg1, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.chars.CharIterator.hasNext, it.unimi.dsi.fastutil.chars.CharIterator.nextChar, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharLinkedOpenCustomHashSet(it.unimi.dsi.fastutil.chars.CharIterator arg0, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharLinkedOpenCustomHashSet(java.util.Iterator arg0, float arg1, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterators.asCharIterator, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharLinkedOpenCustomHashSet(java.util.Iterator arg0, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterators.asCharIterator, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharLinkedOpenCustomHashSet(char[] arg0, int arg1, int arg2, float arg3, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.<init>, it.unimi.dsi.fastutil.chars.CharArrays.ensureOffsetLength, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharLinkedOpenCustomHashSet(char[] arg0, int arg1, int arg2, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg3) {
        // Байткод инструкций: 8
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharLinkedOpenCustomHashSet(char[] arg0, float arg1, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharLinkedOpenCustomHashSet(char[] arg0, it.unimi.dsi.fastutil.chars.CharHash$Strategy arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.CharHash$Strategy strategy() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int realSize() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryCapacity(long arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 1073741824, 2
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, java.lang.Math.max, java.lang.Math.min, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAll(it.unimi.dsi.fastutil.chars.CharCollection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharCollection.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.chars.AbstractCharSortedSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 0.5
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.ensureCapacity, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.tryCapacity, it.unimi.dsi.fastutil.chars.AbstractCharSortedSet.addAll
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.f
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(char arg0) {
        // Байткод инструкций: 155
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHash$Strategy.equals, it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void shiftKeys(int arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.fixPointers и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.mask, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeEntry(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.fixPointers, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.minN, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.maxFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean removeNullEntry() {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.fixPointers, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.minN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(char arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHash$Strategy.equals, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.removeNullEntry, it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.removeEntry и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(char arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHash$Strategy.equals, it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char removeFirstChar() {
        // Байткод инструкций: 89
        // Числовые константы: -4294967296
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.CharHash$Strategy.equals, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char removeLastChar() {
        // Байткод инструкций: 91
        // Числовые константы: 4294967295
        // Вызовы методов: java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.chars.CharHash$Strategy.equals, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.shiftKeys, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.rehash и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private void moveIndexToFirst(int arg0) {
        // Байткод инструкций: 120
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveIndexToLast(int arg0) {
        // Байткод инструкций: 118
        // Числовые константы: -4294967296, 4294967295, 4294967295, -4294967296, -4294967296 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addAndMoveToFirst(char arg0) {
        // Байткод инструкций: 142
        // Числовые константы: -1, 4294967295, -4294967296, -4294967296, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHash$Strategy.equals, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.moveIndexToFirst, it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAndMoveToLast(char arg0) {
        // Байткод инструкций: 142
        // Числовые константы: -1, 4294967295, 4294967295, 4294967295, 4294967295
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHash$Strategy.equals, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.moveIndexToLast, it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.arraySize и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void fixPointers(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: -4294967296, 4294967295, 4294967295, 4294967295, -4294967296 и еще 1
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fixPointers(int arg0, int arg1) {
        // Байткод инструкций: 166
        // Числовые константы: -1, 4294967295, -4294967296, 4294967295, 4294967295 и еще 4
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.last, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char firstChar() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.first
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char lastChar() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet tailSet(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet headSet(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharSortedSet subSet(char arg0, char arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharComparator comparator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharListIterator iterator(char arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharListIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trim() {
        // Байткод инструкций: 33
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean trim(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Math.ceil, it.unimi.dsi.fastutil.HashCommon.nextPowerOfTwo, it.unimi.dsi.fastutil.HashCommon.maxFill, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.rehash
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void rehash(int arg0) {
        // Байткод инструкций: 174
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -1 и еще 1
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharHash$Strategy.equals, it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.HashCommon.maxFill и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.first, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet clone() {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [C.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.link, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 35
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.realSize, it.unimi.dsi.fastutil.chars.CharHash$Strategy.hashCode
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.key, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.iterator, java.io.ObjectOutputStream.defaultWriteObject, it.unimi.dsi.fastutil.chars.CharIterator.nextChar, java.io.ObjectOutputStream.writeChar
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 174
        // Числовые константы: 4294967295, 4294967295, 4294967295, -4294967296, -4294967296 и еще 1
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.HashCommon.arraySize, it.unimi.dsi.fastutil.HashCommon.maxFill, java.io.ObjectInputStream.readChar, it.unimi.dsi.fastutil.chars.CharHash$Strategy.equals и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.size, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.f, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.n, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.maxFill, it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTable() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.CharBidirectionalIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharBidirectionalIterator iterator(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.CharIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Comparator comparator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharLinkedOpenCustomHashSet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
