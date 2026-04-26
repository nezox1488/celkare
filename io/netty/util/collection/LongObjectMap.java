package io.netty.util.collection;

// Декомпилировано с демаппингом из: io/netty/util/collection/LongObjectMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface LongObjectMap implements java.util.Map {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object get(long arg0);

    public abstract java.lang.Object put(long arg0, java.lang.Object arg1);

    public abstract java.lang.Object remove(long arg0);

    public abstract java.lang.Iterable entries();

    public abstract boolean containsKey(long arg0);

}
