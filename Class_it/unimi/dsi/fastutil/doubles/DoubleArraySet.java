package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleArraySet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DoubleArraySet extends it.unimi.dsi.fastutil.doubles.AbstractDoubleSet implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private transient double[] instance7;
    private int size;

    // ========== МЕТОДЫ ==========

    public DoubleArraySet(double[] arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleSet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.a, it.unimi.dsi.fastutil.doubles.DoubleArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleArraySet() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleSet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.doubles.DoubleArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleArraySet(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleSet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleArraySet(it.unimi.dsi.fastutil.doubles.DoubleCollection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleCollection.size, it.unimi.dsi.fastutil.doubles.DoubleArraySet.<init>, it.unimi.dsi.fastutil.doubles.DoubleArraySet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleArraySet(java.util.Collection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.doubles.DoubleArraySet.<init>, it.unimi.dsi.fastutil.doubles.DoubleArraySet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DoubleArraySet(double[] arg0, int arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "The provided size (", ") is larger than or equal to t...", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDoubleSet.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.a, it.unimi.dsi.fastutil.doubles.DoubleArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findKey(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.size, it.unimi.dsi.fastutil.doubles.DoubleArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArraySet$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(double arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArraySet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(double arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArraySet.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.size, it.unimi.dsi.fastutil.doubles.DoubleArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(double arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArraySet.findKey и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.size, it.unimi.dsi.fastutil.doubles.DoubleArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleArraySet clone() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [D.clone
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.size, it.unimi.dsi.fastutil.doubles.DoubleArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readDouble
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.size, it.unimi.dsi.fastutil.doubles.DoubleArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArraySet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArraySet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(it.unimi.dsi.fastutil.doubles.DoubleArraySet arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static double[] access$100(it.unimi.dsi.fastutil.doubles.DoubleArraySet arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$010(it.unimi.dsi.fastutil.doubles.DoubleArraySet arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
