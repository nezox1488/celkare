package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/X5455_ExtendedTimestamp.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class X5455_ExtendedTimestamp implements org.apache.commons.compress.archivers.zip.ZipExtraField, java.lang.Cloneable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final org.apache.commons.compress.archivers.zip.ZipShort HEADER_ID;
    private static final long serialVersionUID = 1;
    public static final byte MODIFY_TIME_BIT = 1;
    public static final byte ACCESS_TIME_BIT = 2;
    public static final byte CREATE_TIME_BIT = 4;
    private byte flags;
    private boolean bit0_modifyTimePresent;
    private boolean bit1_accessTimePresent;
    private boolean bit2_createTimePresent;
    private org.apache.commons.compress.archivers.zip.ZipLong modifyTime;
    private org.apache.commons.compress.archivers.zip.ZipLong accessTime;
    private org.apache.commons.compress.archivers.zip.ZipLong createTime;

    // ========== МЕТОДЫ ==========

    public X5455_ExtendedTimestamp() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getHeaderId() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.HEADER_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getLocalFileDataLength() {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipShort.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit0_modifyTimePresent, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit1_accessTimePresent, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.accessTime, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit2_createTimePresent, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.createTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getCentralDirectoryLength() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipShort.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit0_modifyTimePresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLocalFileDataData() {
        // Байткод инструкций: 83
        // Вызовы методов: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.getLocalFileDataLength, org.apache.commons.compress.archivers.zip.ZipShort.getValue, org.apache.commons.compress.archivers.zip.ZipLong.getBytes, java.lang.System.arraycopy и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit0_modifyTimePresent, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.modifyTime, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit1_accessTimePresent, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.accessTime, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit2_createTimePresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getCentralDirectoryData() {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.getCentralDirectoryLength, org.apache.commons.compress.archivers.zip.ZipShort.getValue, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.getLocalFileDataData, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void parseFromLocalFileData(byte[] arg0, int arg1, int arg2) throws java.util.zip.ZipException {
        // Байткод инструкций: 59
        // Вызовы методов: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.reset, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.setFlags, org.apache.commons.compress.archivers.zip.ZipLong.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit0_modifyTimePresent, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.modifyTime, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit1_accessTimePresent, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.accessTime, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit2_createTimePresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parseFromCentralDirectoryData(byte[] arg0, int arg1, int arg2) throws java.util.zip.ZipException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.reset, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.parseFromLocalFileData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reset() {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.setFlags
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.modifyTime, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.accessTime, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.createTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFlags(byte arg0) {
        // Байткод инструкций: 40
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.flags, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit0_modifyTimePresent, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit1_accessTimePresent, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit2_createTimePresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte getFlags() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isBit0_modifyTimePresent() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit0_modifyTimePresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBit1_accessTimePresent() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit1_accessTimePresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBit2_createTimePresent() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit2_createTimePresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.commons.compress.archivers.zip.ZipLong getModifyTime() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.modifyTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipLong getAccessTime() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.accessTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipLong getCreateTime() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.createTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getModifyJavaTime() {
        // Байткод инструкций: 16
        // Числовые константы: 1000
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipLong.getValue, java.util.Date.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.modifyTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getAccessJavaTime() {
        // Байткод инструкций: 16
        // Числовые константы: 1000
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipLong.getValue, java.util.Date.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.accessTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getCreateJavaTime() {
        // Байткод инструкций: 16
        // Числовые константы: 1000
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipLong.getValue, java.util.Date.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.createTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setModifyTime(org.apache.commons.compress.archivers.zip.ZipLong arg0) {
        // Байткод инструкций: 29
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit0_modifyTimePresent, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.flags, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.modifyTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAccessTime(org.apache.commons.compress.archivers.zip.ZipLong arg0) {
        // Байткод инструкций: 29
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit1_accessTimePresent, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.flags, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.accessTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCreateTime(org.apache.commons.compress.archivers.zip.ZipLong arg0) {
        // Байткод инструкций: 29
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit2_createTimePresent, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.flags, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.createTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setModifyJavaTime(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.dateToZipLong, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.setModifyTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAccessJavaTime(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.dateToZipLong, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.setAccessTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCreateJavaTime(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.dateToZipLong, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.setCreateTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static org.apache.commons.compress.archivers.zip.ZipLong dateToZipLong(java.util.Date arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "Cannot set an X5455 timestamp ..."
        // Числовые константы: 4294967296, 1000, 4294967296
        // Вызовы методов: java.util.Date.getTime, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 74
        // Строковые константы: "0x5455 Zip Extra Field: Flags=", " ", " Modify:[" и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.compress.archivers.zip.ZipUtil.unsignedIntToSignedByte, java.lang.Integer.toBinaryString, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.getModifyJavaTime и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.flags, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit0_modifyTimePresent, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.modifyTime, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.bit1_accessTimePresent, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.accessTime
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
        // Байткод инструкций: 69
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipLong.equals и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.flags, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.modifyTime, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.accessTime, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.createTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 43
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipLong.hashCode, java.lang.Integer.rotateLeft
        // Доступ к полям: org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.flags, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.modifyTime, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.accessTime, org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp.createTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
