package io.netty.util.collection;

// Декомпилировано с демаппингом из: io/netty/util/collection/ShortObjectMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ShortObjectMap implements java.util.Map {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object get(short arg0);

    public abstract java.lang.Object put(short arg0, java.lang.Object arg1);

    public abstract java.lang.Object remove(short arg0);

    public abstract java.lang.Iterable entries();

    public abstract boolean containsKey(short arg0);

}
