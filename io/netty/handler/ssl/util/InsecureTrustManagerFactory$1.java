package io.netty.handler.ssl.util;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/util/InsecureTrustManagerFactory$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class InsecureTrustManagerFactory$1 implements javax.net.ssl.X509TrustManager {

    // ========== МЕТОДЫ ==========

    InsecureTrustManagerFactory$1() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkClientTrusted(java.security.cert.X509Certificate[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "Accepting a client certificate..."
        // Вызовы методов: io.netty.handler.ssl.util.InsecureTrustManagerFactory.access$000, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.security.cert.X509Certificate.getSubjectDN, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkServerTrusted(java.security.cert.X509Certificate[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "Accepting a server certificate..."
        // Вызовы методов: io.netty.handler.ssl.util.InsecureTrustManagerFactory.access$000, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.security.cert.X509Certificate.getSubjectDN, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.security.cert.X509Certificate[] getAcceptedIssuers() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.EmptyArrays.EMPTY_X509_CERTIFICATES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
