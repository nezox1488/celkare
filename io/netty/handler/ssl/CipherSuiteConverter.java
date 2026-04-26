package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/CipherSuiteConverter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class CipherSuiteConverter {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.util.regex.Pattern JAVA_CIPHERSUITE_PATTERN;
    private static final java.util.regex.Pattern OPENSSL_CIPHERSUITE_PATTERN;
    private static final java.util.regex.Pattern JAVA_AES_CBC_PATTERN;
    private static final java.util.regex.Pattern JAVA_AES_PATTERN;
    private static final java.util.regex.Pattern OPENSSL_AES_CBC_PATTERN;
    private static final java.util.regex.Pattern OPENSSL_AES_PATTERN;
    private static final java.util.concurrent.ConcurrentMap j2o;
    private static final java.util.concurrent.ConcurrentMap o2j;

    // ========== МЕТОДЫ ==========

    static void clearCache() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ConcurrentMap.clear
        // Доступ к полям: io.netty.handler.ssl.CipherSuiteConverter.j2o, io.netty.handler.ssl.CipherSuiteConverter.o2j
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isJ2OCached(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, java.lang.String.equals
        // Доступ к полям: io.netty.handler.ssl.CipherSuiteConverter.j2o
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isO2JCached(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, java.util.Map.get, java.lang.String.equals
        // Доступ к полям: io.netty.handler.ssl.CipherSuiteConverter.o2j
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.String toOpenSsl(java.lang.Iterable arg0) {
        // Байткод инструкций: 52
        // Строковые константы: ""
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.handler.ssl.CipherSuiteConverter.toOpenSsl и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String toOpenSsl(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, io.netty.handler.ssl.CipherSuiteConverter.cacheFromJava
        // Доступ к полям: io.netty.handler.ssl.CipherSuiteConverter.j2o
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String cacheFromJava(java.lang.String arg0) {
        // Байткод инструкций: 63
        // Строковые константы: "", "SSL", "SSL_" и еще 3
        // Вызовы методов: io.netty.handler.ssl.CipherSuiteConverter.toOpenSslUncached, java.util.concurrent.ConcurrentMap.putIfAbsent, java.lang.String.substring, java.util.HashMap.<init>, java.util.Map.put и другие...
        // Доступ к полям: io.netty.handler.ssl.CipherSuiteConverter.j2o, io.netty.handler.ssl.CipherSuiteConverter.o2j, io.netty.handler.ssl.CipherSuiteConverter.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String toOpenSslUncached(java.lang.String arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "CHACHA20"
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches, java.util.regex.Matcher.group, io.netty.handler.ssl.CipherSuiteConverter.toOpenSslHandshakeAlgo, io.netty.handler.ssl.CipherSuiteConverter.toOpenSslBulkCipher и другие...
        // Доступ к полям: io.netty.handler.ssl.CipherSuiteConverter.JAVA_CIPHERSUITE_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String toOpenSslHandshakeAlgo(java.lang.String arg0) {
        // Байткод инструкций: 67
        // Строковые константы: "_EXPORT", "RSA", "" и еще 3
        // Вызовы методов: java.lang.String.endsWith, java.lang.String.length, java.lang.String.substring, java.lang.String.equals, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String toOpenSslBulkCipher(java.lang.String arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "AES_", "$1$2", "$1$2-$3" и еще 10
        // Вызовы методов: java.lang.String.startsWith, java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches, java.util.regex.Matcher.replaceFirst, java.lang.String.equals и другие...
        // Доступ к полям: io.netty.handler.ssl.CipherSuiteConverter.JAVA_AES_CBC_PATTERN, io.netty.handler.ssl.CipherSuiteConverter.JAVA_AES_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String toOpenSslHmacAlgo(java.lang.String arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String toJava(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 39
        // Строковые константы: ""
        // Вызовы методов: java.util.concurrent.ConcurrentMap.get, io.netty.handler.ssl.CipherSuiteConverter.cacheFromOpenSsl, java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: io.netty.handler.ssl.CipherSuiteConverter.o2j
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map cacheFromOpenSsl(java.lang.String arg0) {
        // Байткод инструкций: 73
        // Строковые константы: "SSL_", "TLS_", "" и еще 4
        // Вызовы методов: io.netty.handler.ssl.CipherSuiteConverter.toJavaUncached, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.HashMap.<init> и другие...
        // Доступ к полям: io.netty.handler.ssl.CipherSuiteConverter.o2j, io.netty.handler.ssl.CipherSuiteConverter.j2o, io.netty.handler.ssl.CipherSuiteConverter.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String toJavaUncached(java.lang.String arg0) {
        // Байткод инструкций: 94
        // Строковые константы: "", "EXP-", "EXP" и еще 4
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches, java.util.regex.Matcher.group, java.lang.String.startsWith, java.lang.String.substring и другие...
        // Доступ к полям: io.netty.handler.ssl.CipherSuiteConverter.OPENSSL_CIPHERSUITE_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String toJavaHandshakeAlgo(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "RSA", "ADH", "DH_anon" и еще 3
        // Вызовы методов: java.lang.String.isEmpty, java.lang.String.equals, java.lang.String.replace, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String toJavaBulkCipher(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 76
        // Строковые константы: "AES", "$1_$2_CBC", "$1_$2_$3" и еще 11
        // Вызовы методов: java.lang.String.startsWith, java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches, java.util.regex.Matcher.replaceFirst, java.lang.String.equals и другие...
        // Доступ к полям: io.netty.handler.ssl.CipherSuiteConverter.OPENSSL_AES_CBC_PATTERN, io.netty.handler.ssl.CipherSuiteConverter.OPENSSL_AES_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String toJavaHmacAlgo(java.lang.String arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private CipherSuiteConverter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
