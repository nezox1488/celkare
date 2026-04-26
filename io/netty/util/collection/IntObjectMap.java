package io.netty.util.collection;

// Декомпилировано с демаппингом из: io/netty/util/collection/IntObjectMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface IntObjectMap implements java.util.Map {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object get(int arg0);

    public abstract java.lang.Object put(int arg0, java.lang.Object arg1);

    public abstract java.lang.Object remove(int arg0);

    public abstract java.lang.Iterable entries();

    public abstract boolean containsKey(int arg0);

}
