package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/Zip64ExtendedInformationExtraField.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Zip64ExtendedInformationExtraField implements org.apache.commons.compress.archivers.zip.ZipExtraField {

    // ========== ПОЛЯ ==========
    static final org.apache.commons.compress.archivers.zip.ZipShort HEADER_ID;
    private static final java.lang.String LFH_MUST_HAVE_BOTH_SIZES_MSG = "Zip64 extended information must contain both size values in the local file header.";
    private static final byte[] EMPTY;
    private org.apache.commons.compress.archivers.zip.ZipEightByteInteger size;
    private org.apache.commons.compress.archivers.zip.ZipEightByteInteger compressedSize;
    private org.apache.commons.compress.archivers.zip.ZipEightByteInteger relativeHeaderOffset;
    private org.apache.commons.compress.archivers.zip.ZipLong diskStart;
    private byte[] rawCentralDirectoryData;

    // ========== МЕТОДЫ ==========

    public Zip64ExtendedInformationExtraField() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Zip64ExtendedInformationExtraField(org.apache.commons.compress.archivers.zip.ZipEightByteInteger arg0, org.apache.commons.compress.archivers.zip.ZipEightByteInteger arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Zip64ExtendedInformationExtraField(org.apache.commons.compress.archivers.zip.ZipEightByteInteger arg0, org.apache.commons.compress.archivers.zip.ZipEightByteInteger arg1, org.apache.commons.compress.archivers.zip.ZipEightByteInteger arg2, org.apache.commons.compress.archivers.zip.ZipLong arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.size, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.compressedSize, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.relativeHeaderOffset, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.diskStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getHeaderId() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.HEADER_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getLocalFileDataLength() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipShort.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getCentralDirectoryLength() {
        // Байткод инструкций: 39
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipShort.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.size, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.compressedSize, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.relativeHeaderOffset, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.diskStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLocalFileDataData() {
        // Байткод инструкций: 32
        // Строковые константы: "Zip64 extended information mus..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.addSizes
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.size, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.compressedSize, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getCentralDirectoryData() {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.getCentralDirectoryLength, org.apache.commons.compress.archivers.zip.ZipShort.getValue, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.addSizes, org.apache.commons.compress.archivers.zip.ZipEightByteInteger.getBytes, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.relativeHeaderOffset, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.diskStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void parseFromLocalFileData(byte[] arg0, int arg1, int arg2) throws java.util.zip.ZipException {
        // Байткод инструкций: 60
        // Строковые константы: "Zip64 extended information mus..."
        // Вызовы методов: java.util.zip.ZipException.<init>, org.apache.commons.compress.archivers.zip.ZipEightByteInteger.<init>, org.apache.commons.compress.archivers.zip.ZipLong.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.size, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.compressedSize, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.relativeHeaderOffset, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.diskStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parseFromCentralDirectoryData(byte[] arg0, int arg1, int arg2) throws java.util.zip.ZipException {
        // Байткод инструкций: 67
        // Вызовы методов: java.lang.System.arraycopy, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.parseFromLocalFileData, org.apache.commons.compress.archivers.zip.ZipEightByteInteger.<init>, org.apache.commons.compress.archivers.zip.ZipLong.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.rawCentralDirectoryData, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.size, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.compressedSize, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.relativeHeaderOffset, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.diskStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reparseCentralDirectoryData(boolean arg0, boolean arg1, boolean arg2, boolean arg3) throws java.util.zip.ZipException {
        // Байткод инструкций: 110
        // Строковые константы: "central directory zip64 extend...", " but is "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.zip.ZipException.<init>, org.apache.commons.compress.archivers.zip.ZipEightByteInteger.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.rawCentralDirectoryData, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.size, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.compressedSize, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.relativeHeaderOffset, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.diskStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipEightByteInteger getSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSize(org.apache.commons.compress.archivers.zip.ZipEightByteInteger arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipEightByteInteger getCompressedSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.compressedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCompressedSize(org.apache.commons.compress.archivers.zip.ZipEightByteInteger arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.compressedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipEightByteInteger getRelativeHeaderOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.relativeHeaderOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRelativeHeaderOffset(org.apache.commons.compress.archivers.zip.ZipEightByteInteger arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.relativeHeaderOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.ZipLong getDiskStartNumber() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.diskStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDiskStartNumber(org.apache.commons.compress.archivers.zip.ZipLong arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.diskStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int addSizes(byte[] arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipEightByteInteger.getBytes, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.size, org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField.compressedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
