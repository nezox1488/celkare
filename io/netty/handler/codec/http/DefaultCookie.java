package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/DefaultCookie.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultCookie extends io.netty.handler.codec.http.cookie.DefaultCookie implements io.netty.handler.codec.http.Cookie {

    // ========== ПОЛЯ ==========
    private java.lang.String comment;
    private java.lang.String commentUrl;
    private boolean discard;
    private java.util.Set ports;
    private java.util.Set unmodifiablePorts;
    private int version;

    // ========== МЕТОДЫ ==========

    public DefaultCookie(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http.cookie.DefaultCookie.<init>, java.util.Collections.emptySet
        // Доступ к полям: io.netty.handler.codec.http.DefaultCookie.ports, io.netty.handler.codec.http.DefaultCookie.unmodifiablePorts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultCookie.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultCookie.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDomain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultCookie.domain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPath() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultCookie.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getComment() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultCookie.comment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String comment() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.DefaultCookie.comment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setComment(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "comment"
        // Вызовы методов: io.netty.handler.codec.http.DefaultCookie.validateValue
        // Доступ к полям: io.netty.handler.codec.http.DefaultCookie.comment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getCommentUrl() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultCookie.commentUrl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String commentUrl() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.DefaultCookie.commentUrl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCommentUrl(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "commentUrl"
        // Вызовы методов: io.netty.handler.codec.http.DefaultCookie.validateValue
        // Доступ к полям: io.netty.handler.codec.http.DefaultCookie.commentUrl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDiscard() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.DefaultCookie.discard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDiscard(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.DefaultCookie.discard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set getPorts() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultCookie.ports
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set ports() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Collections.unmodifiableSet
        // Доступ к полям: io.netty.handler.codec.http.DefaultCookie.unmodifiablePorts, io.netty.handler.codec.http.DefaultCookie.ports
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPorts(int[] arg0) {
        // Байткод инструкций: 77
        // Строковые константы: "ports", "port out of range: "
        // Числовые константы: 65535
        // Вызовы методов: java.lang.NullPointerException.<init>, [I.clone, java.util.Collections.emptySet, java.util.TreeSet.<init>, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.DefaultCookie.ports, io.netty.handler.codec.http.DefaultCookie.unmodifiablePorts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPorts(java.lang.Iterable arg0) {
        // Байткод инструкций: 61
        // Строковые константы: "port out of range: "
        // Числовые константы: 65535
        // Вызовы методов: java.util.TreeSet.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Integer.intValue и другие...
        // Доступ к полям: io.netty.handler.codec.http.DefaultCookie.ports, io.netty.handler.codec.http.DefaultCookie.unmodifiablePorts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getMaxAge() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultCookie.maxAge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getVersion() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultCookie.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int version() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.DefaultCookie.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setVersion(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.DefaultCookie.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
