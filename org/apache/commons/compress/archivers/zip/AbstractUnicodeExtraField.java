package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/AbstractUnicodeExtraField.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractUnicodeExtraField implements org.apache.commons.compress.archivers.zip.ZipExtraField {

    // ========== ПОЛЯ ==========
    private long nameCRC32;
    private byte[] unicodeName;
    private byte[] data;

    // ========== МЕТОДЫ ==========

    protected AbstractUnicodeExtraField() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractUnicodeExtraField(java.lang.String arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 33
        // Строковые константы: "UTF-8", "FATAL: UTF-8 encoding not supp..."
        // Вызовы методов: java.lang.Object.<init>, java.util.zip.CRC32.<init>, java.util.zip.CRC32.update, java.util.zip.CRC32.getValue, java.lang.String.getBytes
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.nameCRC32, org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.unicodeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractUnicodeExtraField(java.lang.String arg0, byte[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void assembleData() {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipLong.getBytes, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.unicodeName, org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.data, org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.nameCRC32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getNameCRC32() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.nameCRC32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setNameCRC32(long arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.nameCRC32, org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getUnicodeName() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.unicodeName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setUnicodeName(byte[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.unicodeName, org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getCentralDirectoryData() {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.assembleData, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getCentralDirectoryLength() {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.assembleData, org.apache.commons.compress.archivers.zip.ZipShort.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLocalFileDataData() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.getCentralDirectoryData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getLocalFileDataLength() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.getCentralDirectoryLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void parseFromLocalFileData(byte[] arg0, int arg1, int arg2) throws java.util.zip.ZipException {
        // Байткод инструкций: 59
        // Строковые константы: "UniCode path extra data must h...", "Unsupported version [", "] for UniCode path extra data."
        // Вызовы методов: java.util.zip.ZipException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.commons.compress.archivers.zip.ZipLong.getValue и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.nameCRC32, org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.unicodeName, org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parseFromCentralDirectoryData(byte[] arg0, int arg1, int arg2) throws java.util.zip.ZipException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.zip.AbstractUnicodeExtraField.parseFromLocalFileData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
