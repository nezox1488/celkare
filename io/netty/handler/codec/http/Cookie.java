package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/Cookie.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Cookie implements io.netty.handler.codec.http.cookie.Cookie {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getName();

    public abstract java.lang.String getValue();

    public abstract java.lang.String getDomain();

    public abstract java.lang.String getPath();

    public abstract java.lang.String getComment();

    public abstract java.lang.String comment();

    public abstract void setComment(java.lang.String arg0);

    public abstract long getMaxAge();

    public abstract long maxAge();

    public abstract void setMaxAge(long arg0);

    public abstract int getVersion();

    public abstract int version();

    public abstract void setVersion(int arg0);

    public abstract java.lang.String getCommentUrl();

    public abstract java.lang.String commentUrl();

    public abstract void setCommentUrl(java.lang.String arg0);

    public abstract boolean isDiscard();

    public abstract void setDiscard(boolean arg0);

    public abstract java.util.Set getPorts();

    public abstract java.util.Set ports();

    public abstract void setPorts(int[] arg0);

    public abstract void setPorts(java.lang.Iterable arg0);

}
