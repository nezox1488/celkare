package it.unimi.dsi.fastutil.shorts;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/shorts/ShortArrayFrontCodedList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ShortArrayFrontCodedList extends it.unimi.dsi.fastutil.objects.AbstractObjectList implements java.io.Serializable, java.lang.Cloneable, java.util.RandomAccess {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    protected final int n;
    protected final int ratio;
    protected final short[][] array;
    protected transient long[] field12;

    // ========== МЕТОДЫ ==========

    public ShortArrayFrontCodedList(java.util.Iterator arg0, int arg1) {
        // Байткод инструкций: 218
        // Строковые константы: "Illegal ratio (", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.objects.AbstractObjectList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortBigArrays.EMPTY_BIG_ARRAY, it.unimi.dsi.fastutil.longs.LongArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.n, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.ratio, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortArrayFrontCodedList(java.util.Collection arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Collection.iterator, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int readInt(short[][] arg0, long arg1) {
        // Байткод инструкций: 22
        // Числовые константы: 65535
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int count(int arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 32768
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int writeInt(short[][] arg0, int arg1, long arg2) {
        // Байткод инструкций: 34
        // Числовые константы: 32768, 65535
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int ratio() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.ratio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int length(int arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.readInt, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.count и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.array, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.ratio, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int arrayLength(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.ensureRestrictedIndex, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int extract(int arg0, short[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 148
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.readInt, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.count, java.lang.Math.min, it.unimi.dsi.fastutil.shorts.ShortBigArrays.copyFromBig и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.ratio, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.p, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short[] get(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.getArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short[] getArray(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.ensureRestrictedIndex, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.length, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.extract
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int get(int arg0, short[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.ensureRestrictedIndex, it.unimi.dsi.fastutil.shorts.ShortArrays.ensureOffsetLength, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.extract
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int get(int arg0, short[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.objects.ObjectListIterator listIterator(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.ensureIndex, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList clone() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 40
        // Строковые константы: "[", ", ", "]"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.getArray, it.unimi.dsi.fastutil.shorts.ShortArrayList.wrap, it.unimi.dsi.fastutil.shorts.ShortArrayList.toString
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected long[] rebuildPointerArray() {
        // Байткод инструкций: 80
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.readInt, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.count и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.n, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.ratio, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.rebuildPointerArray
        // Доступ к полям: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(short[][] arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.readInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$200(it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList arg0, int arg1, short[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrayFrontCodedList.extract
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
