package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/X7875_NewUnix.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class X7875_NewUnix implements org.apache.commons.compress.archivers.zip.ZipExtraField, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final org.apache.commons.compress.archivers.zip.ZipShort HEADER_ID;
    private static final java.math.BigInteger ONE_THOUSAND;
    private static final long serialVersionUID = 1;
    private int version;
    private java.math.BigInteger uid;
    private java.math.BigInteger gid;

    // ========== МЕТОДЫ ==========

    public X7875_NewUnix() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.compress.archivers.zip.X7875_NewUnix.reset
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X7875_NewUnix.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getHeaderId() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X7875_NewUnix.HEADER_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getUID() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipUtil.bigToLong
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X7875_NewUnix.uid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getGID() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipUtil.bigToLong
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X7875_NewUnix.gid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setUID(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipUtil.longToBig
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X7875_NewUnix.uid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setGID(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipUtil.longToBig
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X7875_NewUnix.gid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getLocalFileDataLength() {
        // Байткод инструкций: 21
        // Вызовы методов: java.math.BigInteger.toByteArray, org.apache.commons.compress.archivers.zip.X7875_NewUnix.trimLeadingZeroesForceMinLength, org.apache.commons.compress.archivers.zip.ZipShort.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X7875_NewUnix.uid, org.apache.commons.compress.archivers.zip.X7875_NewUnix.gid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getCentralDirectoryLength() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.zip.X7875_NewUnix.getLocalFileDataLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLocalFileDataData() {
        // Байткод инструкций: 73
        // Вызовы методов: java.math.BigInteger.toByteArray, org.apache.commons.compress.archivers.zip.X7875_NewUnix.trimLeadingZeroesForceMinLength, org.apache.commons.compress.archivers.zip.ZipUtil.reverse, org.apache.commons.compress.archivers.zip.ZipUtil.unsignedIntToSignedByte, java.lang.System.arraycopy и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X7875_NewUnix.uid, org.apache.commons.compress.archivers.zip.X7875_NewUnix.gid, org.apache.commons.compress.archivers.zip.X7875_NewUnix.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getCentralDirectoryData() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.zip.X7875_NewUnix.getLocalFileDataData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void parseFromLocalFileData(byte[] arg0, int arg1, int arg2) throws java.util.zip.ZipException {
        // Байткод инструкций: 60
        // Вызовы методов: org.apache.commons.compress.archivers.zip.X7875_NewUnix.reset, org.apache.commons.compress.archivers.zip.ZipUtil.signedByteToUnsignedInt, java.lang.System.arraycopy, org.apache.commons.compress.archivers.zip.ZipUtil.reverse, java.math.BigInteger.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X7875_NewUnix.version, org.apache.commons.compress.archivers.zip.X7875_NewUnix.uid, org.apache.commons.compress.archivers.zip.X7875_NewUnix.gid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parseFromCentralDirectoryData(byte[] arg0, int arg1, int arg2) throws java.util.zip.ZipException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.compress.archivers.zip.X7875_NewUnix.reset, org.apache.commons.compress.archivers.zip.X7875_NewUnix.parseFromLocalFileData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reset() {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X7875_NewUnix.ONE_THOUSAND, org.apache.commons.compress.archivers.zip.X7875_NewUnix.uid, org.apache.commons.compress.archivers.zip.X7875_NewUnix.gid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: "0x7875 Zip Extra Field: UID=", " GID="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X7875_NewUnix.uid, org.apache.commons.compress.archivers.zip.X7875_NewUnix.gid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.math.BigInteger.equals
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X7875_NewUnix.version, org.apache.commons.compress.archivers.zip.X7875_NewUnix.uid, org.apache.commons.compress.archivers.zip.X7875_NewUnix.gid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 21
        // Числовые константы: -1234567
        // Вызовы методов: java.math.BigInteger.hashCode, java.lang.Integer.rotateLeft
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X7875_NewUnix.version, org.apache.commons.compress.archivers.zip.X7875_NewUnix.uid, org.apache.commons.compress.archivers.zip.X7875_NewUnix.gid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte[] trimLeadingZeroesForceMinLength(byte[] arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: java.lang.Math.max, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
