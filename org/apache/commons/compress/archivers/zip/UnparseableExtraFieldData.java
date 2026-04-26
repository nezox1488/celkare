package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/UnparseableExtraFieldData.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class UnparseableExtraFieldData implements org.apache.commons.compress.archivers.zip.ZipExtraField {

    // ========== ПОЛЯ ==========
    private static final org.apache.commons.compress.archivers.zip.ZipShort HEADER_ID;
    private byte[] localFileData;
    private byte[] centralDirectoryData;

    // ========== МЕТОДЫ ==========

    public UnparseableExtraFieldData() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getHeaderId() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData.HEADER_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getLocalFileDataLength() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipShort.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData.localFileData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getCentralDirectoryLength() {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData.getLocalFileDataLength, org.apache.commons.compress.archivers.zip.ZipShort.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData.centralDirectoryData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLocalFileDataData() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipUtil.copy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData.localFileData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getCentralDirectoryData() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData.getLocalFileDataData, org.apache.commons.compress.archivers.zip.ZipUtil.copy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData.centralDirectoryData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void parseFromLocalFileData(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData.localFileData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parseFromCentralDirectoryData(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.System.arraycopy, org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData.parseFromLocalFileData
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData.centralDirectoryData, org.apache.commons.compress.archivers.zip.UnparseableExtraFieldData.localFileData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
