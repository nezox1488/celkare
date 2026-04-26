package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/BasicCookieStore.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicCookieStore implements org.apache.http.client.CookieStore, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -7581093305228232025;
    private final java.util.TreeSet cookies;

    // ========== МЕТОДЫ ==========

    public BasicCookieStore() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.cookie.CookieIdentityComparator.<init>, java.util.TreeSet.<init>
        // Доступ к полям: org.apache.http.impl.client.BasicCookieStore.cookies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void addCookie(org.apache.http.cookie.Cookie arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.TreeSet.remove, java.util.Date.<init>, org.apache.http.cookie.Cookie.isExpired, java.util.TreeSet.add
        // Доступ к полям: org.apache.http.impl.client.BasicCookieStore.cookies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void addCookies(org.apache.http.cookie.Cookie[] arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.impl.client.BasicCookieStore.addCookie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized java.util.List getCookies() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.ArrayList.<init>
        // Доступ к полям: org.apache.http.impl.client.BasicCookieStore.cookies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized boolean clearExpired(java.util.Date arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.TreeSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.http.cookie.Cookie.isExpired, java.util.Iterator.remove
        // Доступ к полям: org.apache.http.impl.client.BasicCookieStore.cookies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.TreeSet.clear
        // Доступ к полям: org.apache.http.impl.client.BasicCookieStore.cookies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.TreeSet.toString
        // Доступ к полям: org.apache.http.impl.client.BasicCookieStore.cookies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
