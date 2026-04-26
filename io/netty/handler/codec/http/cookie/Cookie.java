package io.netty.handler.codec.http.cookie;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/cookie/Cookie.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Cookie implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public static final long UNDEFINED_MAX_AGE = -9223372036854775808;

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String name();

    public abstract java.lang.String value();

    public abstract void setValue(java.lang.String arg0);

    public abstract boolean wrap();

    public abstract void setWrap(boolean arg0);

    public abstract java.lang.String domain();

    public abstract void setDomain(java.lang.String arg0);

    public abstract java.lang.String path();

    public abstract void setPath(java.lang.String arg0);

    public abstract long maxAge();

    public abstract void setMaxAge(long arg0);

    public abstract boolean isSecure();

    public abstract void setSecure(boolean arg0);

    public abstract boolean isHttpOnly();

    public abstract void setHttpOnly(boolean arg0);

}
