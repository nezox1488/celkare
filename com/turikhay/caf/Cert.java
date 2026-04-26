package com.turikhay.caf;

// Декомпилировано с демаппингом из: com/turikhay/caf/Cert.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Cert {

    // ========== ПОЛЯ ==========
    private final java.security.cert.Certificate certificate;
    private final java.util.Set aliases;
    private com.turikhay.caf.util.DualFingerprint fingerprint;
    private java.lang.String subject;

    // ========== МЕТОДЫ ==========

    public java.security.cert.Certificate getCertificate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.turikhay.caf.Cert.certificate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getAliases() {
        // Байткод инструкций: 3
        // Доступ к полям: com.turikhay.caf.Cert.aliases
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional asX509() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Optional.of, java.util.Optional.empty
        // Доступ к полям: com.turikhay.caf.Cert.certificate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Cert(java.security.cert.Certificate arg0, java.util.Set arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.turikhay.caf.Cert.certificate, com.turikhay.caf.Cert.aliases
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.getClass, java.security.cert.Certificate.equals
        // Доступ к полям: com.turikhay.caf.Cert.certificate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Objects.hash
        // Доступ к полям: com.turikhay.caf.Cert.certificate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Строковые константы: "Cert{%s,%s}"
        // Вызовы методов: com.turikhay.caf.Cert.getSubject, com.turikhay.caf.Cert.getFingerprintFormatted, java.lang.String.format
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.turikhay.caf.util.DualFingerprint getFingerprint() throws java.security.cert.CertificateEncodingException {
        // Байткод инструкций: 12
        // Вызовы методов: com.turikhay.caf.Cert.computeFingerprint
        // Доступ к полям: com.turikhay.caf.Cert.fingerprint, com.turikhay.caf.Cert.certificate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getFingerprintFormatted() {
        // Байткод инструкций: 28
        // Строковые константы: "SHA-1:%s,SHA-256:%s"
        // Вызовы методов: com.turikhay.caf.Cert.getFingerprint, java.security.cert.CertificateEncodingException.toString, com.turikhay.caf.util.DualFingerprint.getSha1, com.turikhay.caf.util.DualFingerprint.getSha256, java.lang.String.format
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getSubject() {
        // Байткод инструкций: 12
        // Вызовы методов: com.turikhay.caf.Cert.extractSubject
        // Доступ к полям: com.turikhay.caf.Cert.subject, com.turikhay.caf.Cert.certificate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.turikhay.caf.util.DualFingerprint computeFingerprint(java.security.cert.Certificate arg0) throws java.security.cert.CertificateEncodingException {
        // Байткод инструкций: 4
        // Вызовы методов: java.security.cert.Certificate.getEncoded, com.turikhay.caf.util.DualFingerprint.compute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String extractSubject(java.security.cert.Certificate arg0) {
        // Байткод инструкций: 21
        // Строковые константы: ""
        // Вызовы методов: java.security.cert.X509Certificate.getSubjectX500Principal, javax.security.auth.x500.X500Principal.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
