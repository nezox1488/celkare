package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/NTLMEngineImpl$Type3Message.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class NTLMEngineImpl$Type3Message extends org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage {

    // ========== ПОЛЯ ==========
    protected int type2Flags;
    protected byte[] domainBytes;
    protected byte[] hostBytes;
    protected byte[] userBytes;
    protected byte[] lmResp;
    protected byte[] ntResp;
    protected byte[] sessionKey;

    // ========== МЕТОДЫ ==========

    NTLMEngineImpl$Type3Message(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, byte[] arg4, int arg5, java.lang.String arg6, byte[] arg7) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 197
        // Строковые константы: "UnicodeLittleUnmarked", "UnicodeLittleUnmarked", "UnicodeLittleUnmarked" и еще 1
        // Числовые константы: 8388608, 524288, 1073741824
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.<init>, org.apache.http.impl.auth.NTLMEngineImpl.access$1400, org.apache.http.impl.auth.NTLMEngineImpl.access$1500, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.<init>, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getNTLMv2Response и другие...
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.type2Flags, org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.ntResp, org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.lmResp, org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.sessionKey, org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.hostBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.String getResponse() {
        // Байткод инструкций: 233
        // Числовые константы: 524288, 33554432, 32768, 536870912, -2147483648 и еще 2
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.prepareResponse, org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.addUShort, org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.addULong, org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.addBytes, org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.getResponse и другие...
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.ntResp, org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.lmResp, org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.domainBytes, org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.hostBytes, org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.userBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
