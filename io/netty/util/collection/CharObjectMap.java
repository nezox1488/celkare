package io.netty.util.collection;

// Декомпилировано с демаппингом из: io/netty/util/collection/CharObjectMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface CharObjectMap implements java.util.Map {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object get(char arg0);

    public abstract java.lang.Object put(char arg0, java.lang.Object arg1);

    public abstract java.lang.Object remove(char arg0);

    public abstract java.lang.Iterable entries();

    public abstract boolean containsKey(char arg0);

}
