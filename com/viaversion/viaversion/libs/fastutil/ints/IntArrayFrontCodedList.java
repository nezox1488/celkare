package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntArrayFrontCodedList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntArrayFrontCodedList extends com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectList implements java.io.Serializable, java.lang.Cloneable, java.util.RandomAccess {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    protected final int n;
    protected final int ratio;
    protected final int[][] array;
    protected transient long[] field12;

    // ========== МЕТОДЫ ==========

    public IntArrayFrontCodedList(java.util.Iterator arg0, int arg1) {
        // Байткод инструкций: 218
        // Строковые константы: "Illegal ratio (", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObjectList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntBigArrays.EMPTY_BIG_ARRAY, com.viaversion.viaversion.libs.fastutil.longs.LongArrays.EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.n, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.ratio, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayFrontCodedList(java.util.Collection arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Collection.iterator, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int readInt(int[][] arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int count(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int writeInt(int[][] arg0, int arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.BigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int ratio() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.ratio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int length(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.readInt, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.count и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.array, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.ratio, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int arrayLength(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.ensureRestrictedIndex, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int extract(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 148
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.readInt, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.count, java.lang.Math.min, com.viaversion.viaversion.libs.fastutil.BigArrays.copyFromBig и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.ratio, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.p, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int[] get(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.getArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int[] getArray(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.ensureRestrictedIndex, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.length, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.extract
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int get(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.ensureRestrictedIndex, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.ensureOffsetLength, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.extract
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int get(int arg0, int[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.ensureIndex, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList clone() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 40
        // Строковые константы: "[", ", ", "]"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.getArray, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.wrap, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.toString
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected long[] rebuildPointerArray() {
        // Байткод инструкций: 80
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.readInt, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.count и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.n, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.ratio, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.rebuildPointerArray
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList arg0, int arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntArrayFrontCodedList.extract
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
