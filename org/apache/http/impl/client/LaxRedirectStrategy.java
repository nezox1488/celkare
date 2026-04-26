package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/LaxRedirectStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class LaxRedirectStrategy extends org.apache.http.impl.client.DefaultRedirectStrategy {

    // ========== ПОЛЯ ==========
    private static final java.lang.String[] REDIRECT_METHODS;

    // ========== МЕТОДЫ ==========

    public LaxRedirectStrategy() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.client.DefaultRedirectStrategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isRedirectable(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.http.impl.client.LaxRedirectStrategy.REDIRECT_METHODS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
