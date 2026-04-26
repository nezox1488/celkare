package org.apache.commons.codec.digest;

// Декомпилировано с демаппингом из: org/apache/commons/codec/digest/DigestUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DigestUtils {

    // ========== ПОЛЯ ==========
    private static final int STREAM_BUFFER_LENGTH = 1024;

    // ========== МЕТОДЫ ==========

    public DigestUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static byte[] digest(java.security.MessageDigest arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.updateDigest, java.security.MessageDigest.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.security.MessageDigest getDigest(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.security.MessageDigest.getInstance, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.security.MessageDigest getMd2Digest() {
        // Байткод инструкций: 3
        // Строковые константы: "MD2"
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getDigest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.security.MessageDigest getMd5Digest() {
        // Байткод инструкций: 3
        // Строковые константы: "MD5"
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getDigest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.security.MessageDigest getSha1Digest() {
        // Байткод инструкций: 3
        // Строковые константы: "SHA-1"
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getDigest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.security.MessageDigest getSha256Digest() {
        // Байткод инструкций: 3
        // Строковые константы: "SHA-256"
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getDigest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.security.MessageDigest getSha384Digest() {
        // Байткод инструкций: 3
        // Строковые константы: "SHA-384"
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getDigest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.security.MessageDigest getSha512Digest() {
        // Байткод инструкций: 3
        // Строковые константы: "SHA-512"
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getDigest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.security.MessageDigest getShaDigest() {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getSha1Digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] md2(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getMd2Digest, java.security.MessageDigest.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] md2(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getMd2Digest, org.apache.commons.codec.digest.DigestUtils.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] md2(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, org.apache.commons.codec.digest.DigestUtils.md2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String md2Hex(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.md2, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String md2Hex(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.md2, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String md2Hex(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.md2, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] md5(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getMd5Digest, java.security.MessageDigest.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] md5(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getMd5Digest, org.apache.commons.codec.digest.DigestUtils.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] md5(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, org.apache.commons.codec.digest.DigestUtils.md5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String md5Hex(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.md5, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String md5Hex(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.md5, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String md5Hex(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.md5, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha(byte[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha1(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getSha1Digest, java.security.MessageDigest.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha1(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getSha1Digest, org.apache.commons.codec.digest.DigestUtils.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha1(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, org.apache.commons.codec.digest.DigestUtils.sha1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha1Hex(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha1, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha1Hex(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha1, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha1Hex(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha1, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha256(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getSha256Digest, java.security.MessageDigest.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha256(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getSha256Digest, org.apache.commons.codec.digest.DigestUtils.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha256(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, org.apache.commons.codec.digest.DigestUtils.sha256
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha256Hex(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha256, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha256Hex(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha256, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha256Hex(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha256, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha384(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getSha384Digest, java.security.MessageDigest.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha384(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getSha384Digest, org.apache.commons.codec.digest.DigestUtils.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha384(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, org.apache.commons.codec.digest.DigestUtils.sha384
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha384Hex(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha384, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha384Hex(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha384, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha384Hex(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha384, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha512(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getSha512Digest, java.security.MessageDigest.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha512(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.getSha512Digest, org.apache.commons.codec.digest.DigestUtils.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] sha512(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, org.apache.commons.codec.digest.DigestUtils.sha512
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha512Hex(byte[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha512, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha512Hex(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha512, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String sha512Hex(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha512, org.apache.commons.codec.binary.Hex.encodeHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String shaHex(byte[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha1Hex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String shaHex(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha1Hex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String shaHex(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.codec.digest.DigestUtils.sha1Hex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.security.MessageDigest updateDigest(java.security.MessageDigest arg0, byte[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.security.MessageDigest.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.security.MessageDigest updateDigest(java.security.MessageDigest arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: java.io.InputStream.read, java.security.MessageDigest.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.security.MessageDigest updateDigest(java.security.MessageDigest arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, java.security.MessageDigest.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
