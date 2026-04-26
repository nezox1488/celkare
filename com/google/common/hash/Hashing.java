package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/Hashing.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Hashing {

    // ========== ПОЛЯ ==========
    private static final int GOOD_FAST_HASH_SEED;

    // ========== МЕТОДЫ ==========

    public static com.google.common.hash.HashFunction goodFastHash(int arg0) {
        // Байткод инструкций: 54
        // Числовые константы: 1500450271
        // Вызовы методов: com.google.common.hash.Hashing.checkPositiveAndMakeMultipleOf32, com.google.common.hash.Hashing.murmur3_128, com.google.common.hash.Hashing$ConcatenatedHashFunction.<init> и другие...
        // Доступ к полям: com.google.common.hash.Hashing$Murmur3_32Holder.GOOD_FAST_HASH_FUNCTION_32, com.google.common.hash.Hashing$Murmur3_128Holder.GOOD_FAST_HASH_FUNCTION_128, com.google.common.hash.Hashing.GOOD_FAST_HASH_SEED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction murmur3_32(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.hash.Murmur3_32HashFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction murmur3_32() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.hash.Hashing$Murmur3_32Holder.MURMUR3_32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction murmur3_128(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.hash.Murmur3_128HashFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction murmur3_128() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.hash.Hashing$Murmur3_128Holder.MURMUR3_128
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction sipHash24() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.hash.Hashing$SipHash24Holder.SIP_HASH_24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction sipHash24(long arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.hash.SipHashFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction md5() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.hash.Hashing$Md5Holder.MD5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction sha1() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.hash.Hashing$Sha1Holder.SHA_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction sha256() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.hash.Hashing$Sha256Holder.SHA_256
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction sha384() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.hash.Hashing$Sha384Holder.SHA_384
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction sha512() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.hash.Hashing$Sha512Holder.SHA_512
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction hmacMd5(java.security.Key arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HmacMD5", "hmacMd5"
        // Вызовы методов: com.google.common.hash.Hashing.hmacToString, com.google.common.hash.MacHashFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction hmacMd5(byte[] arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HmacMD5"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, javax.crypto.spec.SecretKeySpec.<init>, com.google.common.hash.Hashing.hmacMd5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction hmacSha1(java.security.Key arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HmacSHA1", "hmacSha1"
        // Вызовы методов: com.google.common.hash.Hashing.hmacToString, com.google.common.hash.MacHashFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction hmacSha1(byte[] arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HmacSHA1"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, javax.crypto.spec.SecretKeySpec.<init>, com.google.common.hash.Hashing.hmacSha1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction hmacSha256(java.security.Key arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HmacSHA256", "hmacSha256"
        // Вызовы методов: com.google.common.hash.Hashing.hmacToString, com.google.common.hash.MacHashFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction hmacSha256(byte[] arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HmacSHA256"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, javax.crypto.spec.SecretKeySpec.<init>, com.google.common.hash.Hashing.hmacSha256
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction hmacSha512(java.security.Key arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HmacSHA512", "hmacSha512"
        // Вызовы методов: com.google.common.hash.Hashing.hmacToString, com.google.common.hash.MacHashFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction hmacSha512(byte[] arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HmacSHA512"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, javax.crypto.spec.SecretKeySpec.<init>, com.google.common.hash.Hashing.hmacSha512
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String hmacToString(java.lang.String arg0, java.security.Key arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "Hashing.%s(Key[algorithm=%s, f..."
        // Вызовы методов: java.security.Key.getAlgorithm, java.security.Key.getFormat, java.lang.String.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction crc32c() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.hash.Hashing$Crc32cHolder.CRC_32_C
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction crc32() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.hash.Hashing$Crc32Holder.CRC_32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction adler32() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.hash.Hashing$Adler32Holder.ADLER_32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.hash.HashFunction checksumHashFunction(com.google.common.hash.Hashing$ChecksumType arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.hash.Hashing$ChecksumType.access$300, com.google.common.hash.ChecksumHashFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction farmHashFingerprint64() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.hash.Hashing$FarmHashFingerprint64Holder.FARMHASH_FINGERPRINT_64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int consistentHash(com.google.common.hash.HashCode arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.hash.HashCode.padToLong, com.google.common.hash.Hashing.consistentHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int consistentHash(long arg0, int arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "buckets must be positive: %s"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.google.common.hash.Hashing$LinearCongruentialGenerator.<init>, com.google.common.hash.Hashing$LinearCongruentialGenerator.nextDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.google.common.hash.HashCode combineOrdered(java.lang.Iterable arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "Must be at least 1 hash code t...", "All hashcodes must have the sa..."
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, com.google.common.base.Preconditions.checkArgument, java.util.Iterator.next, com.google.common.hash.HashCode.bits и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashCode combineUnordered(java.lang.Iterable arg0) {
        // Байткод инструкций: 66
        // Строковые константы: "Must be at least 1 hash code t...", "All hashcodes must have the sa..."
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, com.google.common.base.Preconditions.checkArgument, java.util.Iterator.next, com.google.common.hash.HashCode.bits и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int checkPositiveAndMakeMultipleOf32(int arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Number of bits must be positiv..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.google.common.hash.HashFunction concatenating(com.google.common.hash.HashFunction arg0, com.google.common.hash.HashFunction arg1, com.google.common.hash.HashFunction[] arg2) {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add, java.util.List.toArray, com.google.common.hash.Hashing$ConcatenatedHashFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashFunction concatenating(java.lang.Iterable arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "number of hash functions (%s) ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.ArrayList.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Hashing() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.hash.Hashing.GOOD_FAST_HASH_SEED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.google.common.hash.HashFunction access$200(com.google.common.hash.Hashing$ChecksumType arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.Hashing.checksumHashFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
