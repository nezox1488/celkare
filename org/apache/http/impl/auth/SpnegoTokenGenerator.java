package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/SpnegoTokenGenerator.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface SpnegoTokenGenerator {

    // ========== МЕТОДЫ ==========

    public abstract byte[] generateSpnegoDERObject(byte[] arg0) throws java.io.IOException;

}
