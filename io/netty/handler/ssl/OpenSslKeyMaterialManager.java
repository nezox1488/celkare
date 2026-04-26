package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OpenSslKeyMaterialManager.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class OpenSslKeyMaterialManager {

    // ========== ПОЛЯ ==========
    static final java.lang.String KEY_TYPE_RSA = "RSA";
    static final java.lang.String KEY_TYPE_DH_RSA = "DH_RSA";
    static final java.lang.String KEY_TYPE_EC = "EC";
    static final java.lang.String KEY_TYPE_EC_EC = "EC_EC";
    static final java.lang.String KEY_TYPE_EC_RSA = "EC_RSA";
    private static final java.util.Map KEY_TYPES;
    private final javax.net.ssl.X509KeyManager keyManager;
    private final java.lang.String password;

    // ========== МЕТОДЫ ==========

    OpenSslKeyMaterialManager(javax.net.ssl.X509KeyManager arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.OpenSslKeyMaterialManager.keyManager, io.netty.handler.ssl.OpenSslKeyMaterialManager.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setKeyMaterial(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 54
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslEngine.sslPointer, io.netty.internal.tcnative.SSL.authenticationMethods, java.util.HashSet.<init>, java.util.Map.get, io.netty.handler.ssl.OpenSslKeyMaterialManager.chooseServerAlias и другие...
        // Доступ к полям: io.netty.handler.ssl.OpenSslKeyMaterialManager.KEY_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.internal.tcnative.CertificateRequestedCallback$KeyMaterial keyMaterial(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0, java.lang.String[] arg1, javax.security.auth.x500.X500Principal[] arg2) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 109
        // Вызовы методов: io.netty.handler.ssl.OpenSslKeyMaterialManager.chooseClientAlias, javax.net.ssl.X509KeyManager.getCertificateChain, io.netty.handler.ssl.ReferenceCountedOpenSslContext.freeBio, io.netty.internal.tcnative.SSL.freePrivateKey, io.netty.internal.tcnative.SSL.freeX509Chain и другие...
        // Доступ к полям: io.netty.handler.ssl.OpenSslKeyMaterialManager.keyManager, io.netty.handler.ssl.OpenSslKeyMaterialManager.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setKeyMaterial(long arg0, java.lang.String arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 108
        // Вызовы методов: javax.net.ssl.X509KeyManager.getCertificateChain, io.netty.handler.ssl.ReferenceCountedOpenSslContext.freeBio, javax.net.ssl.X509KeyManager.getPrivateKey, io.netty.handler.ssl.PemX509Certificate.toPEM, io.netty.handler.ssl.PemEncoded.retain и другие...
        // Доступ к полям: io.netty.handler.ssl.OpenSslKeyMaterialManager.keyManager, io.netty.buffer.ByteBufAllocator.DEFAULT, io.netty.handler.ssl.OpenSslKeyMaterialManager.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String chooseClientAlias(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0, java.lang.String[] arg1, javax.security.auth.x500.X500Principal[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: javax.net.ssl.X509KeyManager.chooseClientAlias
        // Доступ к полям: io.netty.handler.ssl.OpenSslKeyMaterialManager.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String chooseServerAlias(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javax.net.ssl.X509KeyManager.chooseServerAlias
        // Доступ к полям: io.netty.handler.ssl.OpenSslKeyMaterialManager.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
