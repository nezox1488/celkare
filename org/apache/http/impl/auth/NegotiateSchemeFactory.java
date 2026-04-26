package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/NegotiateSchemeFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class NegotiateSchemeFactory implements org.apache.http.auth.AuthSchemeFactory {

    // ========== ПОЛЯ ==========
    private final org.apache.http.impl.auth.SpnegoTokenGenerator spengoGenerator;
    private final boolean stripPort;

    // ========== МЕТОДЫ ==========

    public NegotiateSchemeFactory(org.apache.http.impl.auth.SpnegoTokenGenerator arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.auth.NegotiateSchemeFactory.spengoGenerator, org.apache.http.impl.auth.NegotiateSchemeFactory.stripPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NegotiateSchemeFactory(org.apache.http.impl.auth.SpnegoTokenGenerator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.auth.NegotiateSchemeFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NegotiateSchemeFactory() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.auth.NegotiateSchemeFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.auth.AuthScheme newInstance(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.auth.NegotiateScheme.<init>
        // Доступ к полям: org.apache.http.impl.auth.NegotiateSchemeFactory.spengoGenerator, org.apache.http.impl.auth.NegotiateSchemeFactory.stripPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isStripPort() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.NegotiateSchemeFactory.stripPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.impl.auth.SpnegoTokenGenerator getSpengoGenerator() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.NegotiateSchemeFactory.spengoGenerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
