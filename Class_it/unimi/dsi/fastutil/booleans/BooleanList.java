package it.unimi.dsi.fastutil.booleans;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/booleans/BooleanList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface BooleanList implements java.util.List, java.lang.Comparable, it.unimi.dsi.fastutil.booleans.BooleanCollection {

    // ========== МЕТОДЫ ==========

    public abstract it.unimi.dsi.fastutil.booleans.BooleanListIterator iterator();

    public abstract it.unimi.dsi.fastutil.booleans.BooleanListIterator listIterator();

    public abstract it.unimi.dsi.fastutil.booleans.BooleanListIterator listIterator(int arg0);

    public abstract it.unimi.dsi.fastutil.booleans.BooleanList subList(int arg0, int arg1);

    public abstract void size(int arg0);

    public abstract void getElements(int arg0, boolean[] arg1, int arg2, int arg3);

    public abstract void removeElements(int arg0, int arg1);

    public abstract void addElements(int arg0, boolean[] arg1);

    public abstract void addElements(int arg0, boolean[] arg1, int arg2, int arg3);

    public abstract boolean add(boolean arg0);

    public abstract void add(int arg0, boolean arg1);

    public void add(int arg0, java.lang.Boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Boolean.booleanValue, it.unimi.dsi.fastutil.booleans.BooleanList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean addAll(int arg0, it.unimi.dsi.fastutil.booleans.BooleanCollection arg1);

    public abstract boolean addAll(int arg0, it.unimi.dsi.fastutil.booleans.BooleanList arg1);

    public abstract boolean addAll(it.unimi.dsi.fastutil.booleans.BooleanList arg0);

    public abstract boolean set(int arg0, boolean arg1);

    public abstract boolean getBoolean(int arg0);

    public abstract int indexOf(boolean arg0);

    public abstract int lastIndexOf(boolean arg0);

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Boolean get(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanList.getBoolean, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int indexOf(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Boolean.booleanValue, it.unimi.dsi.fastutil.booleans.BooleanList.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Boolean.booleanValue, it.unimi.dsi.fastutil.booleans.BooleanList.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean add(java.lang.Boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Boolean.booleanValue, it.unimi.dsi.fastutil.booleans.BooleanList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean removeBoolean(int arg0);

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanCollection.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Boolean remove(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanList.removeBoolean, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Boolean set(int arg0, java.lang.Boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Boolean.booleanValue, it.unimi.dsi.fastutil.booleans.BooleanList.set, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List subList(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanList.subList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.ListIterator listIterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanList.listIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanList.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object set(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanList.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanIterator iterator() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanList.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
