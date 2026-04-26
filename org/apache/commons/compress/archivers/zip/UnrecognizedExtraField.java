package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/UnrecognizedExtraField.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class UnrecognizedExtraField implements org.apache.commons.compress.archivers.zip.ZipExtraField {

    // ========== ПОЛЯ ==========
    private org.apache.commons.compress.archivers.zip.ZipShort headerId;
    private byte[] localData;
    private byte[] centralData;

    // ========== МЕТОДЫ ==========

    public UnrecognizedExtraField() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHeaderId(org.apache.commons.compress.archivers.zip.ZipShort arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.headerId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getHeaderId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.headerId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLocalFileDataData(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipUtil.copy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.localData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getLocalFileDataLength() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipShort.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.localData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLocalFileDataData() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipUtil.copy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.localData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCentralDirectoryData(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipUtil.copy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.centralData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getCentralDirectoryLength() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipShort.<init>, org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.getLocalFileDataLength
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.centralData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getCentralDirectoryData() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipUtil.copy, org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.getLocalFileDataData
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.centralData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void parseFromLocalFileData(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.System.arraycopy, org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.setLocalFileDataData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parseFromCentralDirectoryData(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.System.arraycopy, org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.setCentralDirectoryData, org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.setLocalFileDataData
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.localData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
