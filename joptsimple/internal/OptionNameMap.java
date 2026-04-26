package joptsimple.internal;

// Декомпилировано с демаппингом из: joptsimple/internal/OptionNameMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface OptionNameMap {

    // ========== МЕТОДЫ ==========

    public abstract boolean contains(java.lang.String arg0);

    public abstract java.lang.Object get(java.lang.String arg0);

    public abstract void put(java.lang.String arg0, java.lang.Object arg1);

    public abstract void putAll(java.lang.Iterable arg0, java.lang.Object arg1);

    public abstract void remove(java.lang.String arg0);

    public abstract java.util.Map toJavaUtilMap();

}
