package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/TargetAuthenticationStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class TargetAuthenticationStrategy extends org.apache.http.impl.client.AuthenticationStrategyImpl {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.client.TargetAuthenticationStrategy INSTANCE;

    // ========== МЕТОДЫ ==========

    public TargetAuthenticationStrategy() {
        // Байткод инструкций: 5
        // Строковые константы: "WWW-Authenticate"
        // Вызовы методов: org.apache.http.impl.client.AuthenticationStrategyImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.Collection getPreferredAuthSchemes(org.apache.http.client.config.RequestConfig arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.client.config.RequestConfig.getTargetPreferredAuthSchemes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void authFailed(org.apache.http.HttpHost arg0, org.apache.http.auth.AuthScheme arg1, org.apache.http.protocol.HttpContext arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.client.AuthenticationStrategyImpl.authFailed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void authSucceeded(org.apache.http.HttpHost arg0, org.apache.http.auth.AuthScheme arg1, org.apache.http.protocol.HttpContext arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.client.AuthenticationStrategyImpl.authSucceeded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Queue select(java.util.Map arg0, org.apache.http.HttpHost arg1, org.apache.http.HttpResponse arg2, org.apache.http.protocol.HttpContext arg3) throws org.apache.http.auth.MalformedChallengeException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.AuthenticationStrategyImpl.select
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getChallenges(org.apache.http.HttpHost arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.auth.MalformedChallengeException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.client.AuthenticationStrategyImpl.getChallenges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAuthenticationRequested(org.apache.http.HttpHost arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.client.AuthenticationStrategyImpl.isAuthenticationRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
