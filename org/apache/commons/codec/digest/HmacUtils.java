package org.apache.commons.codec.digest;

// Декомпилировано с демаппингом из: org/apache/commons/codec/digest/HmacUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class HmacUtils {

    // ========== ПОЛЯ ==========
    private static final int STREAM_BUFFER_LENGTH = 1024;

    // ========== МЕТОДЫ ==========

    public HmacUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javax.crypto.Mac getHmacMd5(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getInitializedMac
        // Доступ к полям: org.apache.commons.codec.digest.HmacAlgorithms.HMAC_MD5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javax.crypto.Mac getHmacSha1(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getInitializedMac
        // Доступ к полям: org.apache.commons.codec.digest.HmacAlgorithms.HMAC_SHA_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javax.crypto.Mac getHmacSha256(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getInitializedMac
        // Доступ к полям: org.apache.commons.codec.digest.HmacAlgorithms.HMAC_SHA_256
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javax.crypto.Mac getHmacSha384(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getInitializedMac
        // Доступ к полям: org.apache.commons.codec.digest.HmacAlgorithms.HMAC_SHA_384
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javax.crypto.Mac getHmacSha512(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getInitializedMac
        // Доступ к полям: org.apache.commons.codec.digest.HmacAlgorithms.HMAC_SHA_512
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javax.crypto.Mac getInitializedMac(org.apache.commons.codec.digest.HmacAlgorithms arg0, byte[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacAlgorithms.toString, org.apache.commons.codec.digest.HmacUtils.getInitializedMac
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javax.crypto.Mac getInitializedMac(java.lang.String arg0, byte[] arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Null key"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, javax.crypto.spec.SecretKeySpec.<init>, javax.crypto.Mac.getInstance, javax.crypto.Mac.init
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacMd5(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getHmacMd5, javax.crypto.Mac.doFinal, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacMd5(byte[] arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getHmacMd5, org.apache.commons.codec.digest.HmacUtils.updateHmac, javax.crypto.Mac.doFinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacMd5(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, org.apache.commons.codec.digest.HmacUtils.hmacMd5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacMd5Hex(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacMd5, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacMd5Hex(byte[] arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacMd5, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacMd5Hex(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacMd5, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacSha1(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getHmacSha1, javax.crypto.Mac.doFinal, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacSha1(byte[] arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getHmacSha1, org.apache.commons.codec.digest.HmacUtils.updateHmac, javax.crypto.Mac.doFinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacSha1(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, org.apache.commons.codec.digest.HmacUtils.hmacSha1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacSha1Hex(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacSha1, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacSha1Hex(byte[] arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacSha1, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacSha1Hex(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacSha1, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacSha256(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getHmacSha256, javax.crypto.Mac.doFinal, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacSha256(byte[] arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getHmacSha256, org.apache.commons.codec.digest.HmacUtils.updateHmac, javax.crypto.Mac.doFinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacSha256(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, org.apache.commons.codec.digest.HmacUtils.hmacSha256
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacSha256Hex(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacSha256, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacSha256Hex(byte[] arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacSha256, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacSha256Hex(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacSha256, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacSha384(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getHmacSha384, javax.crypto.Mac.doFinal, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacSha384(byte[] arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getHmacSha384, org.apache.commons.codec.digest.HmacUtils.updateHmac, javax.crypto.Mac.doFinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacSha384(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, org.apache.commons.codec.digest.HmacUtils.hmacSha384
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacSha384Hex(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacSha384, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacSha384Hex(byte[] arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacSha384, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacSha384Hex(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacSha384, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacSha512(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getHmacSha512, javax.crypto.Mac.doFinal, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacSha512(byte[] arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.getHmacSha512, org.apache.commons.codec.digest.HmacUtils.updateHmac, javax.crypto.Mac.doFinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] hmacSha512(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, org.apache.commons.codec.digest.HmacUtils.hmacSha512
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacSha512Hex(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacSha512, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacSha512Hex(byte[] arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacSha512, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String hmacSha512Hex(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.HmacUtils.hmacSha512, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javax.crypto.Mac updateHmac(javax.crypto.Mac arg0, byte[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javax.crypto.Mac.reset, javax.crypto.Mac.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javax.crypto.Mac updateHmac(javax.crypto.Mac arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: javax.crypto.Mac.reset, java.io.InputStream.read, javax.crypto.Mac.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javax.crypto.Mac updateHmac(javax.crypto.Mac arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javax.crypto.Mac.reset, org.apache.commons.codec.binary.StringUtils.getBytesUtf8, javax.crypto.Mac.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
