package org.apache.http.cookie;

// Декомпилировано с демаппингом из: org/apache/http/cookie/CookiePathComparator.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class CookiePathComparator implements java.io.Serializable, java.util.Comparator {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 7523645369616405818;

    // ========== МЕТОДЫ ==========

    public CookiePathComparator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String normalizePath(org.apache.http.cookie.Cookie arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "/", "/"
        // Вызовы методов: org.apache.http.cookie.Cookie.getPath, java.lang.String.endsWith, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compare(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.Cookie arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.http.cookie.CookiePathComparator.normalizePath, java.lang.String.equals, java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compare(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.cookie.CookiePathComparator.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
