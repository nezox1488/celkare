package it.unimi.dsi.fastutil;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/BigList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface BigList implements java.util.Collection, it.unimi.dsi.fastutil.Size64 {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object get(long arg0);

    public abstract java.lang.Object remove(long arg0);

    public abstract java.lang.Object set(long arg0, java.lang.Object arg1);

    public abstract void add(long arg0, java.lang.Object arg1);

    public abstract void size(long arg0);

    public abstract boolean addAll(long arg0, java.util.Collection arg1);

    public abstract long indexOf(java.lang.Object arg0);

    public abstract long lastIndexOf(java.lang.Object arg0);

    public abstract it.unimi.dsi.fastutil.BigListIterator listIterator();

    public abstract it.unimi.dsi.fastutil.BigListIterator listIterator(long arg0);

    public abstract it.unimi.dsi.fastutil.BigList subList(long arg0, long arg1);

    public int size() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.Size64.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
