package it.unimi.dsi.fastutil.floats;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/floats/FloatArraySet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FloatArraySet extends it.unimi.dsi.fastutil.floats.AbstractFloatSet implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private transient float[] instance7;
    private int size;

    // ========== МЕТОДЫ ==========

    public FloatArraySet(float[] arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatSet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.a, it.unimi.dsi.fastutil.floats.FloatArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArraySet() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatSet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.floats.FloatArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArraySet(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatSet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArraySet(it.unimi.dsi.fastutil.floats.FloatCollection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatCollection.size, it.unimi.dsi.fastutil.floats.FloatArraySet.<init>, it.unimi.dsi.fastutil.floats.FloatArraySet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArraySet(java.util.Collection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.floats.FloatArraySet.<init>, it.unimi.dsi.fastutil.floats.FloatArraySet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatArraySet(float[] arg0, int arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "The provided size (", ") is larger than or equal to t...", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.floats.AbstractFloatSet.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.a, it.unimi.dsi.fastutil.floats.FloatArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findKey(float arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.size, it.unimi.dsi.fastutil.floats.FloatArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.floats.FloatIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArraySet$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(float arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArraySet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(float arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArraySet.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.size, it.unimi.dsi.fastutil.floats.FloatArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(float arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArraySet.findKey и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.size, it.unimi.dsi.fastutil.floats.FloatArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.floats.FloatArraySet clone() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [F.clone
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.size, it.unimi.dsi.fastutil.floats.FloatArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readFloat
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.size, it.unimi.dsi.fastutil.floats.FloatArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArraySet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArraySet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(it.unimi.dsi.fastutil.floats.FloatArraySet arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static float[] access$100(it.unimi.dsi.fastutil.floats.FloatArraySet arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$010(it.unimi.dsi.fastutil.floats.FloatArraySet arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: it.unimi.dsi.fastutil.floats.FloatArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
