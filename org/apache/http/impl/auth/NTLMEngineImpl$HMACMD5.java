package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/NTLMEngineImpl$HMACMD5.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class NTLMEngineImpl$HMACMD5 {

    // ========== ПОЛЯ ==========
    protected byte[] ipad;
    protected byte[] opad;
    protected java.security.MessageDigest md5;

    // ========== МЕТОДЫ ==========

    NTLMEngineImpl$HMACMD5(byte[] arg0) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 108
        // Строковые константы: "MD5", "Error getting md5 message dige..."
        // Вызовы методов: java.lang.Object.<init>, java.security.MessageDigest.getInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Exception.getMessage и другие...
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.md5, org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.ipad, org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.opad
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    byte[] getOutput() {
        // Байткод инструкций: 14
        // Вызовы методов: java.security.MessageDigest.digest, java.security.MessageDigest.update
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.md5, org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.opad
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void update(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.security.MessageDigest.update
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.md5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void update(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.security.MessageDigest.update
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.md5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
