package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/Conscrypt.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Conscrypt {

    // ========== ПОЛЯ ==========
    private static final java.lang.reflect.Method IS_CONSCRYPT_SSLENGINE;

    // ========== МЕТОДЫ ==========

    private static java.lang.reflect.Method loadIsConscryptEngine() {
        // Байткод инструкций: 22
        // Строковые константы: "org.conscrypt.Conscrypt", "isConscrypt"
        // Вызовы методов: java.lang.Class.getClassLoader, java.lang.Class.forName, java.lang.Class.getMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean isAvailable() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion
        // Доступ к полям: io.netty.handler.ssl.Conscrypt.IS_CONSCRYPT_SSLENGINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isEngineSupported(javax.net.ssl.SSLEngine arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.ssl.Conscrypt.isAvailable, io.netty.handler.ssl.Conscrypt.isConscryptEngine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isConscryptEngine(javax.net.ssl.SSLEngine arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.Boolean.booleanValue, java.lang.RuntimeException.<init>
        // Доступ к полям: io.netty.handler.ssl.Conscrypt.IS_CONSCRYPT_SSLENGINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private Conscrypt() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
