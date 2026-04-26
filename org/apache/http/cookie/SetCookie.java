package org.apache.http.cookie;

// Декомпилировано с демаппингом из: org/apache/http/cookie/SetCookie.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface SetCookie implements org.apache.http.cookie.Cookie {

    // ========== МЕТОДЫ ==========

    public abstract void setValue(java.lang.String arg0);

    public abstract void setComment(java.lang.String arg0);

    public abstract void setExpiryDate(java.util.Date arg0);

    public abstract void setDomain(java.lang.String arg0);

    public abstract void setPath(java.lang.String arg0);

    public abstract void setSecure(boolean arg0);

    public abstract void setVersion(int arg0);

}
