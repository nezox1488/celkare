package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ZipUtil.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class ZipUtil {

    // ========== ПОЛЯ ==========
    private static final byte[] DOS_TIME_MIN;

    // ========== МЕТОДЫ ==========

    public ZipUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.compress.archivers.zip.ZipLong toDosTime(java.util.Date arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Date.getTime, org.apache.commons.compress.archivers.zip.ZipUtil.toDosTime, org.apache.commons.compress.archivers.zip.ZipLong.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toDosTime(long arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.Calendar.getInstance, java.util.Calendar.setTimeInMillis, java.util.Calendar.get, org.apache.commons.compress.archivers.zip.ZipUtil.copy, org.apache.commons.compress.archivers.zip.ZipLong.getBytes и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipUtil.DOS_TIME_MIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long adjustToLong(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 4294967296
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static byte[] reverse(byte[] arg0) {
        // Байткод инструкций: 37
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long bigToLong(java.math.BigInteger arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "The BigInteger cannot fit insi...", "]"
        // Вызовы методов: java.math.BigInteger.bitLength, java.math.BigInteger.longValue, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.math.BigInteger longToBig(long arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "Negative longs < -2^31 not per...", "]"
        // Числовые константы: -2147483648, -2147483648
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, org.apache.commons.compress.archivers.zip.ZipUtil.adjustToLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int signedByteToUnsignedInt(byte arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte unsignedIntToSignedByte(int arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "Can only convert non-negative ...", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.util.Date fromDosTime(org.apache.commons.compress.archivers.zip.ZipLong arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipLong.getValue, org.apache.commons.compress.archivers.zip.ZipUtil.dosToJavaTime, java.util.Date.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long dosToJavaTime(long arg0) {
        // Байткод инструкций: 68
        // Числовые константы: 127, 15
        // Вызовы методов: java.util.Calendar.getInstance, java.util.Calendar.set, java.util.Calendar.getTime, java.util.Date.getTime и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static void setNameAndCommentFromExtraFields(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0, byte[] arg1, byte[] arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getExtraField, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getName, org.apache.commons.compress.archivers.zip.ZipUtil.getUnicodeStringIfOriginalMatches, java.lang.String.equals, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.setName
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnicodePathExtraField.UPATH_ID, org.apache.commons.compress.archivers.zip.UnicodeCommentExtraField.UCOM_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String getUnicodeStringIfOriginalMatches(org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField arg0, byte[] arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.zip.CRC32.<init>, java.util.zip.CRC32.update, java.util.zip.CRC32.getValue, org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.getNameCRC32, org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.getUnicodeName
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipEncodingHelper.UTF8_ZIP_ENCODING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] copy(byte[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean canHandleEntryData(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipUtil.supportsEncryptionOf, org.apache.commons.compress.archivers.zip.ZipUtil.supportsMethodOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean supportsEncryptionOf(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getGeneralPurposeBit, org.apache.commons.compress.archivers.zip.GeneralPurposeBit.usesEncryption
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean supportsMethodOf(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getMethod, org.apache.commons.compress.archivers.zip.ZipMethod.getCode
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipMethod.UNSHRINKING, org.apache.commons.compress.archivers.zip.ZipMethod.IMPLODING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void checkRequestedFeatures(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) throws org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipUtil.supportsEncryptionOf, org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException.<init>, org.apache.commons.compress.archivers.zip.ZipUtil.supportsMethodOf, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getMethod, org.apache.commons.compress.archivers.zip.ZipMethod.getMethodByCode
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException$Feature.ENCRYPTION, org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException$Feature.METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
