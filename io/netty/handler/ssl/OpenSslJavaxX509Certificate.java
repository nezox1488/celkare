package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OpenSslJavaxX509Certificate.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class OpenSslJavaxX509Certificate extends javax.security.cert.X509Certificate {

    // ========== ПОЛЯ ==========
    private final byte[] bytes;
    private javax.security.cert.X509Certificate wrapped;

    // ========== МЕТОДЫ ==========

    public OpenSslJavaxX509Certificate(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javax.security.cert.X509Certificate.<init>
        // Доступ к полям: io.netty.handler.ssl.OpenSslJavaxX509Certificate.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkValidity() throws javax.security.cert.CertificateExpiredException, javax.security.cert.CertificateNotYetValidException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.checkValidity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkValidity(java.util.Date arg0) throws javax.security.cert.CertificateExpiredException, javax.security.cert.CertificateNotYetValidException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.checkValidity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getVersion() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.getVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.math.BigInteger getSerialNumber() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.getSerialNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.Principal getIssuerDN() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.getIssuerDN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.Principal getSubjectDN() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.getSubjectDN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getNotBefore() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.getNotBefore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getNotAfter() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.getNotAfter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSigAlgName() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.getSigAlgName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSigAlgOID() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.getSigAlgOID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getSigAlgParams() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.getSigAlgParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getEncoded() {
        // Байткод инструкций: 5
        // Вызовы методов: [B.clone
        // Доступ к полям: io.netty.handler.ssl.OpenSslJavaxX509Certificate.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void verify(java.security.PublicKey arg0) throws javax.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.NoSuchProviderException, java.security.SignatureException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.verify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void verify(java.security.PublicKey arg0, java.lang.String arg1) throws javax.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.NoSuchProviderException, java.security.SignatureException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.verify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.PublicKey getPublicKey() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslJavaxX509Certificate.unwrap, javax.security.cert.X509Certificate.getPublicKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.security.cert.X509Certificate unwrap() {
        // Байткод инструкций: 25
        // Вызовы методов: javax.security.cert.X509Certificate.getInstance, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.ssl.OpenSslJavaxX509Certificate.wrapped, io.netty.handler.ssl.OpenSslJavaxX509Certificate.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
