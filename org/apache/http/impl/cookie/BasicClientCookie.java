package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/BasicClientCookie.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicClientCookie implements org.apache.http.cookie.SetCookie, org.apache.http.cookie.ClientCookie, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -3869795591041535538;
    private final java.lang.String name;
    private java.util.Map attribs;
    private java.lang.String value;
    private java.lang.String cookieComment;
    private java.lang.String cookieDomain;
    private java.util.Date cookieExpiryDate;
    private java.lang.String cookiePath;
    private boolean isSecure;
    private int cookieVersion;

    // ========== МЕТОДЫ ==========

    public BasicClientCookie(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "Name"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, java.util.HashMap.<init>
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.name, org.apache.http.impl.cookie.BasicClientCookie.attribs, org.apache.http.impl.cookie.BasicClientCookie.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setValue(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getComment() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.cookieComment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setComment(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.cookieComment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getCommentURL() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getExpiryDate() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.cookieExpiryDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setExpiryDate(java.util.Date arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.cookieExpiryDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPersistent() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.cookieExpiryDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getDomain() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.cookieDomain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDomain(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.toLowerCase
        // Доступ к полям: java.util.Locale.ENGLISH, org.apache.http.impl.cookie.BasicClientCookie.cookieDomain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPath() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.cookiePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPath(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.cookiePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSecure() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.isSecure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setSecure(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.isSecure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[] getPorts() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.cookieVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setVersion(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.cookieVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isExpired(java.util.Date arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Date"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.Date.getTime
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.cookieExpiryDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAttribute(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.attribs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getAttribute(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.attribs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsAttribute(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.attribs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.clone, java.util.HashMap.<init>
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.attribs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 86
        // Строковые константы: "[version: ", "]", "[name: " и еще 9
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie.cookieVersion, org.apache.http.impl.cookie.BasicClientCookie.name, org.apache.http.impl.cookie.BasicClientCookie.value, org.apache.http.impl.cookie.BasicClientCookie.cookieDomain, org.apache.http.impl.cookie.BasicClientCookie.cookiePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
