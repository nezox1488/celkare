package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/IntArrayFrontCodedList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntArrayFrontCodedList extends it.unimi.dsi.fastutil.objects.AbstractObjectList implements java.io.Serializable, java.lang.Cloneable, java.util.RandomAccess {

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
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntBigArrays.EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.longs.LongArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.n, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.ratio, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayFrontCodedList(java.util.Collection arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Collection.iterator, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int readInt(int[][] arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int count(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int writeInt(int[][] arg0, int arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int ratio() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.ratio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int length(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.readInt, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.count и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.array, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.ratio, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int arrayLength(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.ensureRestrictedIndex, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int extract(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 148
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.readInt, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.count, java.lang.Math.min, it.unimi.dsi.fastutil.ints.IntBigArrays.copyFromBig и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.ratio, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.p, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int[] get(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.getArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int[] getArray(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.ensureRestrictedIndex, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.length, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.extract
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int get(int arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.ensureRestrictedIndex, it.unimi.dsi.fastutil.ints.IntArrays.ensureOffsetLength, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.extract
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int get(int arg0, int[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.ensureIndex, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList clone() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 40
        // Строковые константы: "[", ", ", "]"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.getArray, it.unimi.dsi.fastutil.ints.IntArrayList.wrap, it.unimi.dsi.fastutil.ints.IntArrayList.toString
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected long[] rebuildPointerArray() {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.readInt, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.count и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.n, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.ratio, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.rebuildPointerArray
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(int[][] arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.readInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList arg0, int arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrayFrontCodedList.extract
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
