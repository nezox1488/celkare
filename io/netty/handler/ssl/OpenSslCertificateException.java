package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OpenSslCertificateException.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class OpenSslCertificateException extends java.security.cert.CertificateException {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 5542675253797129798;
    private final int errorCode;

    // ========== МЕТОДЫ ==========

    public OpenSslCertificateException(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.OpenSslCertificateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslCertificateException(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.security.cert.CertificateException.<init>, io.netty.handler.ssl.OpenSslCertificateException.checkErrorCode
        // Доступ к полям: io.netty.handler.ssl.OpenSslCertificateException.errorCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslCertificateException(java.lang.String arg0, java.lang.Throwable arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.security.cert.CertificateException.<init>, io.netty.handler.ssl.OpenSslCertificateException.checkErrorCode
        // Доступ к полям: io.netty.handler.ssl.OpenSslCertificateException.errorCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslCertificateException(java.lang.Throwable arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.OpenSslCertificateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int errorCode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.OpenSslCertificateException.errorCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int checkErrorCode(int arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "errorCode '", "' invalid, see https://www.ope..."
        // Вызовы методов: io.netty.internal.tcnative.CertificateVerifier.isValid, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
