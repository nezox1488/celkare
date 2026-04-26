package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OpenSslX509Certificate.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class OpenSslX509Certificate extends java.security.cert.X509Certificate {

    // ========== ПОЛЯ ==========
    private final byte[] bytes;
    private java.security.cert.X509Certificate wrapped;

    // ========== МЕТОДЫ ==========

    public OpenSslX509Certificate(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.security.cert.X509Certificate.<init>
        // Доступ к полям: io.netty.handler.ssl.OpenSslX509Certificate.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkValidity() throws java.security.cert.CertificateExpiredException, java.security.cert.CertificateNotYetValidException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.checkValidity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkValidity(java.util.Date arg0) throws java.security.cert.CertificateExpiredException, java.security.cert.CertificateNotYetValidException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.checkValidity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getVersion() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.math.BigInteger getSerialNumber() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getSerialNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.Principal getIssuerDN() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getIssuerDN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.Principal getSubjectDN() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getSubjectDN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getNotBefore() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getNotBefore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getNotAfter() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getNotAfter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getTBSCertificate() throws java.security.cert.CertificateEncodingException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getTBSCertificate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getSignature() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getSignature
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSigAlgName() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getSigAlgName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSigAlgOID() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getSigAlgOID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getSigAlgParams() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getSigAlgParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean[] getIssuerUniqueID() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getIssuerUniqueID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean[] getSubjectUniqueID() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getSubjectUniqueID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean[] getKeyUsage() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getKeyUsage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBasicConstraints() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getBasicConstraints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte[] getEncoded() {
        // Байткод инструкций: 5
        // Вызовы методов: [B.clone
        // Доступ к полям: io.netty.handler.ssl.OpenSslX509Certificate.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void verify(java.security.PublicKey arg0) throws java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.NoSuchProviderException, java.security.SignatureException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.verify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void verify(java.security.PublicKey arg0, java.lang.String arg1) throws java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.NoSuchProviderException, java.security.SignatureException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.verify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.PublicKey getPublicKey() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getPublicKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasUnsupportedCriticalExtension() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.hasUnsupportedCriticalExtension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set getCriticalExtensionOIDs() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getCriticalExtensionOIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getNonCriticalExtensionOIDs() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getNonCriticalExtensionOIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getExtensionValue(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.OpenSslX509Certificate.unwrap, java.security.cert.X509Certificate.getExtensionValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.security.cert.X509Certificate unwrap() {
        // Байткод инструкций: 30
        // Вызовы методов: java.io.ByteArrayInputStream.<init>, java.security.cert.CertificateFactory.generateCertificate, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.ssl.OpenSslX509Certificate.wrapped, io.netty.handler.ssl.SslContext.X509_CERT_FACTORY, io.netty.handler.ssl.OpenSslX509Certificate.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
