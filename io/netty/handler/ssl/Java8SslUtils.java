package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/Java8SslUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Java8SslUtils {

    // ========== МЕТОДЫ ==========

    private Java8SslUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.List getSniHostNames(javax.net.ssl.SSLParameters arg0) {
        // Байткод инструкций: 62
        // Строковые константы: "Only ", " instances are supported, but ..."
        // Вызовы методов: javax.net.ssl.SSLParameters.getServerNames, java.util.List.isEmpty, java.util.Collections.emptyList, java.util.List.size, java.util.ArrayList.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void setSniHostNames(javax.net.ssl.SSLParameters arg0, java.util.List arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean getUseCipherSuitesOrder(javax.net.ssl.SSLParameters arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javax.net.ssl.SSLParameters.getUseCipherSuitesOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void setUseCipherSuitesOrder(javax.net.ssl.SSLParameters arg0, boolean arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLParameters.setUseCipherSuitesOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setSNIMatchers(javax.net.ssl.SSLParameters arg0, java.util.Collection arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.SSLParameters.setSNIMatchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean checkSniHostnameMatch(java.util.Collection arg0, java.lang.String arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.Collection.isEmpty, javax.net.ssl.SNIHostName.<init>, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
