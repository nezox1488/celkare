package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/NegotiateScheme.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class NegotiateScheme extends org.apache.http.impl.auth.GGSSchemeBase {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private static final java.lang.String SPNEGO_OID = "1.3.6.1.5.5.2";
    private static final java.lang.String KERBEROS_OID = "1.2.840.113554.1.2.2";
    private final org.apache.http.impl.auth.SpnegoTokenGenerator spengoGenerator;

    // ========== МЕТОДЫ ==========

    public NegotiateScheme(org.apache.http.impl.auth.SpnegoTokenGenerator arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.auth.GGSSchemeBase.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.impl.auth.NegotiateScheme.log, org.apache.http.impl.auth.NegotiateScheme.spengoGenerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NegotiateScheme(org.apache.http.impl.auth.SpnegoTokenGenerator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.auth.NegotiateScheme.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NegotiateScheme() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.auth.NegotiateScheme.<init>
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

    public org.apache.http.Header authenticate(org.apache.http.auth.Credentials arg0, org.apache.http.HttpRequest arg1) throws org.apache.http.auth.AuthenticationException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.auth.NegotiateScheme.authenticate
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
        // Байткод инструкций: 76
        // Строковые константы: "1.3.6.1.5.5.2", "GSSException BAD_MECH, retry w...", "Using Kerberos MECH 1.2.840.11..." и еще 1
        // Вызовы методов: org.ietf.jgss.Oid.<init>, org.apache.http.impl.auth.NegotiateScheme.generateGSSToken, org.ietf.jgss.GSSException.getMajor, org.apache.commons.logging.Log.debug, org.apache.http.impl.auth.SpnegoTokenGenerator.generateSpnegoDERObject и другие...
        // Доступ к полям: org.apache.http.impl.auth.NegotiateScheme.log, org.apache.http.impl.auth.NegotiateScheme.spengoGenerator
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
