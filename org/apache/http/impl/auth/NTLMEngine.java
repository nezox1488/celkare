package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/NTLMEngine.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface NTLMEngine {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String generateType1Msg(java.lang.String arg0, java.lang.String arg1) throws org.apache.http.impl.auth.NTLMEngineException;

    public abstract java.lang.String generateType3Msg(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4) throws org.apache.http.impl.auth.NTLMEngineException;

}
