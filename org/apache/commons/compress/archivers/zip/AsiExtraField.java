package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/AsiExtraField.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class AsiExtraField implements org.apache.commons.compress.archivers.zip.ZipExtraField, org.apache.commons.compress.archivers.zip.UnixStat, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final org.apache.commons.compress.archivers.zip.ZipShort HEADER_ID;
    private static final int WORD = 4;
    private int mode;
    private int uid;
    private int gid;
    private java.lang.String link;
    private boolean dirFlag;
    private java.util.zip.CRC32 crc;

    // ========== МЕТОДЫ ==========

    public AsiExtraField() {
        // Байткод инструкций: 23
        // Строковые константы: ""
        // Вызовы методов: java.lang.Object.<init>, java.util.zip.CRC32.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.mode, org.apache.commons.compress.archivers.zip.AsiExtraField.uid, org.apache.commons.compress.archivers.zip.AsiExtraField.gid, org.apache.commons.compress.archivers.zip.AsiExtraField.link, org.apache.commons.compress.archivers.zip.AsiExtraField.dirFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getHeaderId() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.HEADER_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getLocalFileDataLength() {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AsiExtraField.getLinkedFile, java.lang.String.getBytes, org.apache.commons.compress.archivers.zip.ZipShort.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getCentralDirectoryLength() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AsiExtraField.getLocalFileDataLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLocalFileDataData() {
        // Байткод инструкций: 84
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AsiExtraField.getLocalFileDataLength, org.apache.commons.compress.archivers.zip.ZipShort.getValue, org.apache.commons.compress.archivers.zip.AsiExtraField.getMode, org.apache.commons.compress.archivers.zip.ZipShort.getBytes, java.lang.System.arraycopy и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getCentralDirectoryData() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AsiExtraField.getLocalFileDataData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setUserId(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.uid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getUserId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.uid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setGroupId(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.gid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getGroupId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.gid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setLinkedFile(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AsiExtraField.getMode
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.link, org.apache.commons.compress.archivers.zip.AsiExtraField.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getLinkedFile() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLink() {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AsiExtraField.getLinkedFile, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setMode(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AsiExtraField.getMode
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMode() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDirectory(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AsiExtraField.getMode
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.dirFlag, org.apache.commons.compress.archivers.zip.AsiExtraField.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDirectory() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AsiExtraField.isLink
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.dirFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void parseFromLocalFileData(byte[] arg0, int arg1, int arg2) throws java.util.zip.ZipException {
        // Байткод инструкций: 110
        // Строковые константы: "bad CRC checksum ", " instead of ", ""
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipLong.getValue, java.lang.System.arraycopy, java.util.zip.CRC32.reset, java.util.zip.CRC32.update, java.util.zip.CRC32.getValue и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.crc, org.apache.commons.compress.archivers.zip.AsiExtraField.uid, org.apache.commons.compress.archivers.zip.AsiExtraField.gid, org.apache.commons.compress.archivers.zip.AsiExtraField.link
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parseFromCentralDirectoryData(byte[] arg0, int arg1, int arg2) throws java.util.zip.ZipException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AsiExtraField.parseFromLocalFileData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int getMode(int arg0) {
        // Байткод инструкций: 21
        // Числовые константы: 32768, 40960
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AsiExtraField.isLink, org.apache.commons.compress.archivers.zip.AsiExtraField.isDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.clone, java.util.zip.CRC32.<init>, java.lang.RuntimeException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AsiExtraField.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
