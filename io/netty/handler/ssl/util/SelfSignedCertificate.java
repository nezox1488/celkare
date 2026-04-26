package io.netty.handler.ssl.util;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/util/SelfSignedCertificate.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SelfSignedCertificate {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.util.Date DEFAULT_NOT_BEFORE;
    private static final java.util.Date DEFAULT_NOT_AFTER;
    private final java.io.File certificate;
    private final java.io.File privateKey;
    private final java.security.cert.X509Certificate cert;
    private final java.security.PrivateKey key;

    // ========== МЕТОДЫ ==========

    public SelfSignedCertificate() throws java.security.cert.CertificateException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.util.SelfSignedCertificate.<init>
        // Доступ к полям: io.netty.handler.ssl.util.SelfSignedCertificate.DEFAULT_NOT_BEFORE, io.netty.handler.ssl.util.SelfSignedCertificate.DEFAULT_NOT_AFTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SelfSignedCertificate(java.util.Date arg0, java.util.Date arg1) throws java.security.cert.CertificateException {
        // Байткод инструкций: 6
        // Строковые константы: "example.com"
        // Вызовы методов: io.netty.handler.ssl.util.SelfSignedCertificate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SelfSignedCertificate(java.lang.String arg0) throws java.security.cert.CertificateException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.util.SelfSignedCertificate.<init>
        // Доступ к полям: io.netty.handler.ssl.util.SelfSignedCertificate.DEFAULT_NOT_BEFORE, io.netty.handler.ssl.util.SelfSignedCertificate.DEFAULT_NOT_AFTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SelfSignedCertificate(java.lang.String arg0, java.util.Date arg1, java.util.Date arg2) throws java.security.cert.CertificateException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.util.ThreadLocalInsecureRandom.current, io.netty.handler.ssl.util.SelfSignedCertificate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SelfSignedCertificate(java.lang.String arg0, java.security.SecureRandom arg1, int arg2) throws java.security.cert.CertificateException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.util.SelfSignedCertificate.<init>
        // Доступ к полям: io.netty.handler.ssl.util.SelfSignedCertificate.DEFAULT_NOT_BEFORE, io.netty.handler.ssl.util.SelfSignedCertificate.DEFAULT_NOT_AFTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SelfSignedCertificate(java.lang.String arg0, java.security.SecureRandom arg1, int arg2, java.util.Date arg3, java.util.Date arg4) throws java.security.cert.CertificateException {
        // Байткод инструкций: 156
        // Строковые константы: "RSA", "Failed to generate a self-sign...", "Failed to generate a self-sign..." и еще 4
        // Вызовы методов: java.lang.Object.<init>, java.security.KeyPairGenerator.getInstance, java.security.KeyPairGenerator.initialize, java.security.KeyPairGenerator.generateKeyPair, java.lang.Error.<init> и другие...
        // Доступ к полям: io.netty.handler.ssl.util.SelfSignedCertificate.logger, io.netty.handler.ssl.util.SelfSignedCertificate.certificate, io.netty.handler.ssl.util.SelfSignedCertificate.privateKey, io.netty.handler.ssl.util.SelfSignedCertificate.key, io.netty.handler.ssl.util.SelfSignedCertificate.cert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.File certificate() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.util.SelfSignedCertificate.certificate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File privateKey() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.util.SelfSignedCertificate.privateKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.cert.X509Certificate cert() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.util.SelfSignedCertificate.cert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.PrivateKey key() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.util.SelfSignedCertificate.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void delete() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.util.SelfSignedCertificate.safeDelete
        // Доступ к полям: io.netty.handler.ssl.util.SelfSignedCertificate.certificate, io.netty.handler.ssl.util.SelfSignedCertificate.privateKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String[] newSelfSignedCertificate(java.lang.String arg0, java.security.PrivateKey arg1, java.security.cert.X509Certificate arg2) throws java.io.IOException, java.security.cert.CertificateEncodingException {
        // Байткод инструкций: 223
        // Строковые константы: "-----BEGIN PRIVATE KEY-----\n", "\n-----END PRIVATE KEY-----\n", "keyutil_" и еще 5
        // Вызовы методов: java.security.PrivateKey.getEncoded, io.netty.buffer.Unpooled.wrappedBuffer, io.netty.handler.codec.base64.Base64.encode, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void safeDelete(java.io.File arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Failed to delete a file: "
        // Вызовы методов: java.io.File.delete, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.handler.ssl.util.SelfSignedCertificate.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void safeClose(java.io.File arg0, java.io.OutputStream arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "Failed to close a file: "
        // Вызовы методов: java.io.OutputStream.close, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.handler.ssl.util.SelfSignedCertificate.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
