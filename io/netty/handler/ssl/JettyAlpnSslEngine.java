package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JettyAlpnSslEngine.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class JettyAlpnSslEngine extends io.netty.handler.ssl.JdkSslEngine {

    // ========== ПОЛЯ ==========
    private static final boolean available;

    // ========== МЕТОДЫ ==========

    static boolean isAvailable() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.JettyAlpnSslEngine.available
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean initAvailable() {
        // Байткод инструкций: 17
        // Строковые константы: "sun.security.ssl.ALPNExtension"
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, java.lang.Class.forName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static io.netty.handler.ssl.JettyAlpnSslEngine newClientEngine(javax.net.ssl.SSLEngine arg0, io.netty.handler.ssl.JdkApplicationProtocolNegotiator arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.JettyAlpnSslEngine$ClientEngine.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.ssl.JettyAlpnSslEngine newServerEngine(javax.net.ssl.SSLEngine arg0, io.netty.handler.ssl.JdkApplicationProtocolNegotiator arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.JettyAlpnSslEngine$ServerEngine.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private JettyAlpnSslEngine(javax.net.ssl.SSLEngine arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.JdkSslEngine.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    JettyAlpnSslEngine(javax.net.ssl.SSLEngine arg0, io.netty.handler.ssl.JettyAlpnSslEngine$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.JettyAlpnSslEngine.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
