package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/BestMatchSpecFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BestMatchSpecFactory implements org.apache.http.cookie.CookieSpecFactory, org.apache.http.cookie.CookieSpecProvider {

    // ========== ПОЛЯ ==========
    private final java.lang.String[] datepatterns;
    private final boolean oneHeader;

    // ========== МЕТОДЫ ==========

    public BestMatchSpecFactory(java.lang.String[] arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.cookie.BestMatchSpecFactory.datepatterns, org.apache.http.impl.cookie.BestMatchSpecFactory.oneHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BestMatchSpecFactory() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.cookie.BestMatchSpecFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.cookie.CookieSpec newInstance(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "http.protocol.cookie-datepatte...", "http.protocol.single-cookie-he..."
        // Вызовы методов: org.apache.http.params.HttpParams.getParameter, java.util.Collection.size, java.util.Collection.toArray, org.apache.http.params.HttpParams.getBooleanParameter, org.apache.http.impl.cookie.BestMatchSpec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.cookie.CookieSpec create(org.apache.http.protocol.HttpContext arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.cookie.BestMatchSpec.<init>
        // Доступ к полям: org.apache.http.impl.cookie.BestMatchSpecFactory.datepatterns, org.apache.http.impl.cookie.BestMatchSpecFactory.oneHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
