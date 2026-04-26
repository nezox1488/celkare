package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OpenSslExtendedKeyMaterialManager.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class OpenSslExtendedKeyMaterialManager extends io.netty.handler.ssl.OpenSslKeyMaterialManager {

    // ========== ПОЛЯ ==========
    private final javax.net.ssl.X509ExtendedKeyManager keyManager;

    // ========== МЕТОДЫ ==========

    OpenSslExtendedKeyMaterialManager(javax.net.ssl.X509ExtendedKeyManager arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.OpenSslKeyMaterialManager.<init>
        // Доступ к полям: io.netty.handler.ssl.OpenSslExtendedKeyMaterialManager.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String chooseClientAlias(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0, java.lang.String[] arg1, javax.security.auth.x500.X500Principal[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: javax.net.ssl.X509ExtendedKeyManager.chooseEngineClientAlias
        // Доступ к полям: io.netty.handler.ssl.OpenSslExtendedKeyMaterialManager.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String chooseServerAlias(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javax.net.ssl.X509ExtendedKeyManager.chooseEngineServerAlias
        // Доступ к полям: io.netty.handler.ssl.OpenSslExtendedKeyMaterialManager.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
