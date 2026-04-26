package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/SPNegoScheme.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SPNegoScheme extends org.apache.http.impl.auth.GGSSchemeBase {

    // ========== ПОЛЯ ==========
    private static final java.lang.String SPNEGO_OID = "1.3.6.1.5.5.2";

    // ========== МЕТОДЫ ==========

    public SPNegoScheme(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.auth.GGSSchemeBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SPNegoScheme() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.auth.GGSSchemeBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getSchemeName() {
        // Байткод инструкций: 2
        // Строковые константы: "Negotiate"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header authenticate(org.apache.http.auth.Credentials arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.auth.AuthenticationException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.auth.GGSSchemeBase.authenticate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected byte[] generateToken(byte[] arg0, java.lang.String arg1) throws org.ietf.jgss.GSSException {
        // Байткод инструкций: 9
        // Строковые константы: "1.3.6.1.5.5.2"
        // Вызовы методов: org.ietf.jgss.Oid.<init>, org.apache.http.impl.auth.SPNegoScheme.generateGSSToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getParameter(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "Parameter name"
        // Вызовы методов: org.apache.http.util.Args.notNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRealm() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isConnectionBased() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
