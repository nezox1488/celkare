package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/NTLMEngineImpl$CipherGen.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class NTLMEngineImpl$CipherGen {

    // ========== ПОЛЯ ==========
    protected final java.lang.String domain;
    protected final java.lang.String user;
    protected final java.lang.String password;
    protected final byte[] challenge;
    protected final java.lang.String target;
    protected final byte[] targetInformation;
    protected byte[] clientChallenge;
    protected byte[] clientChallenge2;
    protected byte[] secondaryKey;
    protected byte[] timestamp;
    protected byte[] lmHash;
    protected byte[] lmResponse;
    protected byte[] ntlmHash;
    protected byte[] ntlmResponse;
    protected byte[] ntlmv2Hash;
    protected byte[] lmv2Hash;
    protected byte[] lmv2Response;
    protected byte[] ntlmv2Blob;
    protected byte[] ntlmv2Response;
    protected byte[] ntlm2SessionResponse;
    protected byte[] lm2SessionResponse;
    protected byte[] lmUserSessionKey;
    protected byte[] ntlmUserSessionKey;
    protected byte[] ntlmv2UserSessionKey;
    protected byte[] ntlm2SessionResponseUserSessionKey;
    protected byte[] lanManagerSessionKey;

    // ========== МЕТОДЫ ==========

    public NTLMEngineImpl$CipherGen(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, byte[] arg3, java.lang.String arg4, byte[] arg5, byte[] arg6, byte[] arg7, byte[] arg8, byte[] arg9) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Object.<init> и другие...
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.lmHash, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.lmResponse, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.ntlmHash, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.ntlmResponse, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.ntlmv2Hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NTLMEngineImpl$CipherGen(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, byte[] arg3, java.lang.String arg4, byte[] arg5) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getClientChallenge() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.access$000
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.clientChallenge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getClientChallenge2() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.access$000
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.clientChallenge2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getSecondaryKey() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.access$100
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.secondaryKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLMHash() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.access$200
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.lmHash, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLMResponse() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getLMHash, org.apache.http.impl.auth.NTLMEngineImpl.access$300
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.lmResponse, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.challenge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getNTLMHash() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.access$400
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.ntlmHash, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getNTLMResponse() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getNTLMHash, org.apache.http.impl.auth.NTLMEngineImpl.access$300
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.ntlmResponse, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.challenge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLMv2Hash() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getNTLMHash, org.apache.http.impl.auth.NTLMEngineImpl.access$500
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.lmv2Hash, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.domain, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.user
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getNTLMv2Hash() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getNTLMHash, org.apache.http.impl.auth.NTLMEngineImpl.access$600
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.ntlmv2Hash, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.domain, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.user
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getTimestamp() {
        // Байткод инструкций: 40
        // Числовые константы: 11644473600000, 10000
        // Вызовы методов: java.lang.System.currentTimeMillis
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.timestamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getNTLMv2Blob() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getClientChallenge2, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getTimestamp, org.apache.http.impl.auth.NTLMEngineImpl.access$700
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.ntlmv2Blob, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.targetInformation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getNTLMv2Response() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getNTLMv2Hash, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getNTLMv2Blob, org.apache.http.impl.auth.NTLMEngineImpl.access$800
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.ntlmv2Response, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.challenge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLMv2Response() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getLMv2Hash, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getClientChallenge, org.apache.http.impl.auth.NTLMEngineImpl.access$800
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.lmv2Response, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.challenge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getNTLM2SessionResponse() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getNTLMHash, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getClientChallenge, org.apache.http.impl.auth.NTLMEngineImpl.ntlm2SessionResponse
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.ntlm2SessionResponse, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.challenge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLM2SessionResponse() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getClientChallenge, java.lang.System.arraycopy, java.util.Arrays.fill
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.lm2SessionResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLMUserSessionKey() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getLMHash, java.lang.System.arraycopy, java.util.Arrays.fill
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.lmUserSessionKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getNTLMUserSessionKey() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getNTLMHash, org.apache.http.impl.auth.NTLMEngineImpl$MD4.<init>, org.apache.http.impl.auth.NTLMEngineImpl$MD4.update, org.apache.http.impl.auth.NTLMEngineImpl$MD4.getOutput
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.ntlmUserSessionKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getNTLMv2UserSessionKey() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getNTLMv2Hash, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getNTLMv2Response, java.lang.System.arraycopy, org.apache.http.impl.auth.NTLMEngineImpl.hmacMD5
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.ntlmv2UserSessionKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getNTLM2SessionResponseUserSessionKey() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 44
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getNTLMUserSessionKey, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getLM2SessionResponse, java.lang.System.arraycopy, org.apache.http.impl.auth.NTLMEngineImpl.hmacMD5
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.ntlm2SessionResponseUserSessionKey, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.challenge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLanManagerSessionKey() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 101
        // Строковые константы: "DES/ECB/NoPadding", "DES/ECB/NoPadding"
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getLMHash, org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.getLMResponse, java.lang.System.arraycopy, java.util.Arrays.fill, org.apache.http.impl.auth.NTLMEngineImpl.access$900 и другие...
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$CipherGen.lanManagerSessionKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
