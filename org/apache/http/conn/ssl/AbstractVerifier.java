package org.apache.http.conn.ssl;

// Декомпилировано с демаппингом из: org/apache/http/conn/ssl/AbstractVerifier.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractVerifier implements org.apache.http.conn.ssl.X509HostnameVerifier {

    // ========== ПОЛЯ ==========
    private static final java.lang.String[] BAD_COUNTRY_2LDS;
    private final org.apache.commons.logging.Log log;

    // ========== МЕТОДЫ ==========

    public AbstractVerifier() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.conn.ssl.AbstractVerifier.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void verify(java.lang.String arg0, javax.net.ssl.SSLSocket arg1) throws java.io.IOException {
        // Байткод инструкций: 43
        // Строковые константы: "host to verify is null"
        // Вызовы методов: java.lang.NullPointerException.<init>, javax.net.ssl.SSLSocket.getSession, javax.net.ssl.SSLSocket.getInputStream, java.io.InputStream.available, javax.net.ssl.SSLSocket.startHandshake
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean verify(java.lang.String arg0, javax.net.ssl.SSLSession arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: javax.net.ssl.SSLSession.getPeerCertificates, org.apache.http.conn.ssl.AbstractVerifier.verify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void verify(java.lang.String arg0, java.security.cert.X509Certificate arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.conn.ssl.AbstractVerifier.getCNs, org.apache.http.conn.ssl.AbstractVerifier.getSubjectAlts, org.apache.http.conn.ssl.AbstractVerifier.verify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void verify(java.lang.String arg0, java.lang.String[] arg1, java.lang.String[] arg2, boolean arg3) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 244
        // Строковые константы: "Certificate for <", "> doesn't contain CN or DNS su...", " <" и еще 5
        // Вызовы методов: java.util.LinkedList.<init>, java.util.LinkedList.add, java.util.LinkedList.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean acceptableCountryWildcard(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "\."
        // Вызовы методов: java.lang.String.split, java.lang.String.length, java.util.Arrays.binarySearch
        // Доступ к полям: org.apache.http.conn.ssl.AbstractVerifier.BAD_COUNTRY_2LDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean validCountryWildcard(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "\."
        // Вызовы методов: java.lang.String.split, java.lang.String.length, java.util.Arrays.binarySearch
        // Доступ к полям: org.apache.http.conn.ssl.AbstractVerifier.BAD_COUNTRY_2LDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String[] getCNs(java.security.cert.X509Certificate arg0) {
        // Байткод инструкций: 58
        // Строковые константы: ",+", "CN="
        // Вызовы методов: java.util.LinkedList.<init>, java.security.cert.X509Certificate.getSubjectX500Principal, javax.security.auth.x500.X500Principal.toString, java.util.StringTokenizer.<init>, java.util.StringTokenizer.hasMoreTokens и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String[] getSubjectAlts(java.security.cert.X509Certificate arg0, java.lang.String arg1) {
        // Байткод инструкций: 77
        // Вызовы методов: org.apache.http.conn.ssl.AbstractVerifier.isIPAddress, java.util.LinkedList.<init>, java.security.cert.X509Certificate.getSubjectAlternativeNames, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] getDNSSubjectAlts(java.security.cert.X509Certificate arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.conn.ssl.AbstractVerifier.getSubjectAlts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int countDots(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isIPAddress(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.http.conn.util.InetAddressUtils.isIPv4Address, org.apache.http.conn.util.InetAddressUtils.isIPv6Address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String normaliseIPv6Address(java.lang.String arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Unexpected error converting "
        // Вызовы методов: org.apache.http.conn.util.InetAddressUtils.isIPv6Address, java.net.InetAddress.getByName, java.net.InetAddress.getHostAddress, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.http.conn.ssl.AbstractVerifier.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
