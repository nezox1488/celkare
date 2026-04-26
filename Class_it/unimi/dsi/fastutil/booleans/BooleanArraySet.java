package it.unimi.dsi.fastutil.booleans;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/booleans/BooleanArraySet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BooleanArraySet extends it.unimi.dsi.fastutil.booleans.AbstractBooleanSet implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private transient boolean[] instance7;
    private int size;

    // ========== МЕТОДЫ ==========

    public BooleanArraySet(boolean[] arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanSet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.a, it.unimi.dsi.fastutil.booleans.BooleanArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanArraySet() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanSet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.booleans.BooleanArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanArraySet(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanSet.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanArraySet(it.unimi.dsi.fastutil.booleans.BooleanCollection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.size, it.unimi.dsi.fastutil.booleans.BooleanArraySet.<init>, it.unimi.dsi.fastutil.booleans.BooleanArraySet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanArraySet(java.util.Collection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Collection.size, it.unimi.dsi.fastutil.booleans.BooleanArraySet.<init>, it.unimi.dsi.fastutil.booleans.BooleanArraySet.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BooleanArraySet(boolean[] arg0, int arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "The provided size (", ") is larger than or equal to t...", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanSet.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.a, it.unimi.dsi.fastutil.booleans.BooleanArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findKey(boolean arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.size, it.unimi.dsi.fastutil.booleans.BooleanArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanIterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArraySet$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArraySet.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean remove(boolean arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArraySet.findKey
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.size, it.unimi.dsi.fastutil.booleans.BooleanArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(boolean arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArraySet.findKey и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.size, it.unimi.dsi.fastutil.booleans.BooleanArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanArraySet clone() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Z.clone
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.size, it.unimi.dsi.fastutil.booleans.BooleanArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.size, it.unimi.dsi.fastutil.booleans.BooleanArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArraySet.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArraySet.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(it.unimi.dsi.fastutil.booleans.BooleanArraySet arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean[] access$100(it.unimi.dsi.fastutil.booleans.BooleanArraySet arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.a
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$010(it.unimi.dsi.fastutil.booleans.BooleanArraySet arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.BooleanArraySet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
