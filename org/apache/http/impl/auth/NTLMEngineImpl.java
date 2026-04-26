package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/NTLMEngineImpl.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

final class NTLMEngineImpl implements org.apache.http.impl.auth.NTLMEngine {

    // ========== ПОЛЯ ==========
    protected static final int FLAG_REQUEST_UNICODE_ENCODING = 1;
    protected static final int FLAG_REQUEST_TARGET = 4;
    protected static final int FLAG_REQUEST_SIGN = 16;
    protected static final int FLAG_REQUEST_SEAL = 32;
    protected static final int FLAG_REQUEST_LAN_MANAGER_KEY = 128;
    protected static final int FLAG_REQUEST_NTLMv1 = 512;
    protected static final int FLAG_DOMAIN_PRESENT = 4096;
    protected static final int FLAG_WORKSTATION_PRESENT = 8192;
    protected static final int FLAG_REQUEST_ALWAYS_SIGN = 32768;
    protected static final int FLAG_REQUEST_NTLM2_SESSION = 524288;
    protected static final int FLAG_REQUEST_VERSION = 33554432;
    protected static final int FLAG_TARGETINFO_PRESENT = 8388608;
    protected static final int FLAG_REQUEST_128BIT_KEY_EXCH = 536870912;
    protected static final int FLAG_REQUEST_EXPLICIT_KEY_EXCH = 1073741824;
    protected static final int FLAG_REQUEST_56BIT_ENCRYPTION = -2147483648;
    private static final java.security.SecureRandom RND_GEN;
    static final java.lang.String DEFAULT_CHARSET = "ASCII";
    private java.lang.String credentialCharset;
    private static final byte[] SIGNATURE;

    // ========== МЕТОДЫ ==========

    NTLMEngineImpl() {
        // Байткод инструкций: 6
        // Строковые константы: "ASCII"
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl.credentialCharset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final java.lang.String getResponseFor(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 38
        // Строковые константы: ""
        // Вызовы методов: java.lang.String.trim, java.lang.String.equals, org.apache.http.impl.auth.NTLMEngineImpl.getType1Message, org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.<init>, org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.getChallenge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String getType1Message(java.lang.String arg0, java.lang.String arg1) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$Type1Message.<init>, org.apache.http.impl.auth.NTLMEngineImpl$Type1Message.getResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String getType3Message(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, byte[] arg4, int arg5, java.lang.String arg6, byte[] arg7) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.<init>, org.apache.http.impl.auth.NTLMEngineImpl$Type3Message.getResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String getCredentialCharset() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl.credentialCharset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setCredentialCharset(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl.credentialCharset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String stripDotSuffix(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "."
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String convertHost(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.stripDotSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String convertDomain(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.stripDotSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int readULong(byte[] arg0, int arg1) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 48
        // Строковые константы: "NTLM authentication - buffer t..."
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int readUShort(byte[] arg0, int arg1) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 28
        // Строковые константы: "NTLM authentication - buffer t..."
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static byte[] readSecurityBuffer(byte[] arg0, int arg1) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 33
        // Строковые константы: "NTLM authentication - buffer t..."
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.readUShort, org.apache.http.impl.auth.NTLMEngineImpl.readULong, org.apache.http.impl.auth.NTLMEngineException.<init>, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] makeRandomChallenge() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 33
        // Строковые константы: "Random generator not available"
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineException.<init>, java.security.SecureRandom.nextBytes
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl.RND_GEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] makeSecondaryKey() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 33
        // Строковые константы: "Random generator not available"
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineException.<init>, java.security.SecureRandom.nextBytes
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl.RND_GEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] hmacMD5(byte[] arg0, byte[] arg1) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.<init>, org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.update, org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.getOutput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] RC4(byte[] arg0, byte[] arg1) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 26
        // Строковые константы: "RC4", "RC4"
        // Вызовы методов: javax.crypto.Cipher.getInstance, javax.crypto.spec.SecretKeySpec.<init>, javax.crypto.Cipher.init, javax.crypto.Cipher.doFinal, java.lang.Exception.getMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] ntlm2SessionResponse(byte[] arg0, byte[] arg1, byte[] arg2) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 43
        // Строковые константы: "MD5"
        // Вызовы методов: java.security.MessageDigest.getInstance, java.security.MessageDigest.update, java.security.MessageDigest.digest, java.lang.System.arraycopy, org.apache.http.impl.auth.NTLMEngineImpl.lmResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] lmHash(java.lang.String arg0) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 79
        // Строковые константы: "US-ASCII", "KGS!@#$%", "US-ASCII" и еще 1
        // Вызовы методов: java.lang.String.toUpperCase, java.lang.String.getBytes, java.lang.Math.min, java.lang.System.arraycopy, org.apache.http.impl.auth.NTLMEngineImpl.createDESKey и другие...
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] ntlmHash(java.lang.String arg0) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 32
        // Строковые константы: "UnicodeLittleUnmarked", "Unicode not supported: "
        // Вызовы методов: java.lang.String.getBytes, org.apache.http.impl.auth.NTLMEngineImpl$MD4.<init>, org.apache.http.impl.auth.NTLMEngineImpl$MD4.update, org.apache.http.impl.auth.NTLMEngineImpl$MD4.getOutput, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] lmv2Hash(java.lang.String arg0, java.lang.String arg1, byte[] arg2) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 43
        // Строковые константы: "UnicodeLittleUnmarked", "UnicodeLittleUnmarked", "Unicode not supported! "
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.<init>, java.lang.String.toUpperCase, java.lang.String.getBytes, org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.update, org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.getOutput
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] ntlmv2Hash(java.lang.String arg0, java.lang.String arg1, byte[] arg2) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 41
        // Строковые константы: "UnicodeLittleUnmarked", "UnicodeLittleUnmarked", "Unicode not supported! "
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.<init>, java.lang.String.toUpperCase, java.lang.String.getBytes, org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.update, org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.getOutput
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] lmResponse(byte[] arg0, byte[] arg1) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 82
        // Строковые константы: "DES/ECB/NoPadding"
        // Вызовы методов: java.lang.System.arraycopy, org.apache.http.impl.auth.NTLMEngineImpl.createDESKey, javax.crypto.Cipher.getInstance, javax.crypto.Cipher.init, javax.crypto.Cipher.doFinal и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] lmv2Response(byte[] arg0, byte[] arg1, byte[] arg2) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.<init>, org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.update, org.apache.http.impl.auth.NTLMEngineImpl$HMACMD5.getOutput, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static byte[] createBlob(byte[] arg0, byte[] arg1, byte[] arg2) {
        // Байткод инструкций: 180
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.security.Key createDESKey(byte[] arg0, int arg1) {
        // Байткод инструкций: 137
        // Строковые константы: "DES"
        // Вызовы методов: java.lang.System.arraycopy, org.apache.http.impl.auth.NTLMEngineImpl.oddParity, javax.crypto.spec.SecretKeySpec.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void oddParity(byte[] arg0) {
        // Байткод инструкций: 72
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void writeULong(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 41
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int method28(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int method29(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int method30(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int rotintlft(int arg0, int arg1) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String generateType1Msg(java.lang.String arg0, java.lang.String arg1) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.getType1Message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String generateType3Msg(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.<init>, org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.getChallenge, org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.getFlags, org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.getTarget, org.apache.http.impl.auth.NTLMEngineImpl$Type2Message.getTargetInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$000() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.makeRandomChallenge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$100() throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.makeSecondaryKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$200(java.lang.String arg0) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.lmHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$300(byte[] arg0, byte[] arg1) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.lmResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$400(java.lang.String arg0) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.ntlmHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$500(java.lang.String arg0, java.lang.String arg1, byte[] arg2) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.lmv2Hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$600(java.lang.String arg0, java.lang.String arg1, byte[] arg2) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.ntlmv2Hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$700(byte[] arg0, byte[] arg1, byte[] arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.createBlob
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$800(byte[] arg0, byte[] arg1, byte[] arg2) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.lmv2Response
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.security.Key access$900(byte[] arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.createDESKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$1000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl.SIGNATURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$1100(byte[] arg0, int arg1) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.readUShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$1200(byte[] arg0, int arg1) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.readULong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte[] access$1300(byte[] arg0, int arg1) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.readSecurityBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$1400(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.convertHost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$1500(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.convertDomain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
