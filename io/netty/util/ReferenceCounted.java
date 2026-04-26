package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/ReferenceCounted.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ReferenceCounted {

    // ========== МЕТОДЫ ==========

    public abstract int refCnt();

    public abstract io.netty.util.ReferenceCounted retain();

    public abstract io.netty.util.ReferenceCounted retain(int arg0);

    public abstract io.netty.util.ReferenceCounted touch();

    public abstract io.netty.util.ReferenceCounted touch(java.lang.Object arg0);

    public abstract boolean release();

    public abstract boolean release(int arg0);

}
