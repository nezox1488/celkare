package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/BasicClientCookie2.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicClientCookie2 extends org.apache.http.impl.cookie.BasicClientCookie implements org.apache.http.cookie.SetCookie2 {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7744598295706617057;
    private java.lang.String commentURL;
    private int[] ports;
    private boolean discard;

    // ========== МЕТОДЫ ==========

    public BasicClientCookie2(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.cookie.BasicClientCookie.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[] getPorts() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie2.ports
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPorts(int[] arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie2.ports
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getCommentURL() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie2.commentURL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCommentURL(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie2.commentURL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDiscard(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie2.discard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPersistent() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.cookie.BasicClientCookie.isPersistent
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie2.discard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isExpired(java.util.Date arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.impl.cookie.BasicClientCookie.isExpired
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie2.discard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.cookie.BasicClientCookie.clone, [I.clone
        // Доступ к полям: org.apache.http.impl.cookie.BasicClientCookie2.ports
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
