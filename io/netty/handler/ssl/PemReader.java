package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/PemReader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class PemReader {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.util.regex.Pattern CERT_PATTERN;
    private static final java.util.regex.Pattern KEY_PATTERN;

    // ========== МЕТОДЫ ==========

    static io.netty.buffer.ByteBuf[] readCertificates(java.io.File arg0) throws java.security.cert.CertificateException {
        // Байткод инструкций: 36
        // Строковые константы: "could not find certificate fil..."
        // Вызовы методов: java.io.FileInputStream.<init>, io.netty.handler.ssl.PemReader.readCertificates, io.netty.handler.ssl.PemReader.safeClose, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.buffer.ByteBuf[] readCertificates(java.io.InputStream arg0) throws java.security.cert.CertificateException {
        // Байткод инструкций: 69
        // Строковые константы: "failed to read certificate inp...", "found no certificates in input..."
        // Вызовы методов: io.netty.handler.ssl.PemReader.readContent, java.security.cert.CertificateException.<init>, java.util.ArrayList.<init>, java.util.regex.Pattern.matcher, java.util.regex.Matcher.find и другие...
        // Доступ к полям: io.netty.handler.ssl.PemReader.CERT_PATTERN, io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.buffer.ByteBuf readPrivateKey(java.io.File arg0) throws java.security.KeyException {
        // Байткод инструкций: 36
        // Строковые константы: "could not find key file: "
        // Вызовы методов: java.io.FileInputStream.<init>, io.netty.handler.ssl.PemReader.readPrivateKey, io.netty.handler.ssl.PemReader.safeClose, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.buffer.ByteBuf readPrivateKey(java.io.InputStream arg0) throws java.security.KeyException {
        // Байткод инструкций: 42
        // Строковые константы: "failed to read key input strea...", "could not find a PKCS #8 priva..."
        // Вызовы методов: io.netty.handler.ssl.PemReader.readContent, java.security.KeyException.<init>, java.util.regex.Pattern.matcher, java.util.regex.Matcher.find, java.util.regex.Matcher.group
        // Доступ к полям: io.netty.handler.ssl.PemReader.KEY_PATTERN, io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String readContent(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 41
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, java.io.InputStream.read, java.io.ByteArrayOutputStream.write, java.nio.charset.Charset.name, java.io.ByteArrayOutputStream.toString
        // Доступ к полям: io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void safeClose(java.io.InputStream arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Failed to close a stream."
        // Вызовы методов: java.io.InputStream.close, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.handler.ssl.PemReader.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void safeClose(java.io.OutputStream arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Failed to close a stream."
        // Вызовы методов: java.io.OutputStream.close, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.handler.ssl.PemReader.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private PemReader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
