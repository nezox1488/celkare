package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ZipExtraField.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ZipExtraField {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.commons.compress.archivers.zip.ZipShort getHeaderId();

    public abstract org.apache.commons.compress.archivers.zip.ZipShort getLocalFileDataLength();

    public abstract org.apache.commons.compress.archivers.zip.ZipShort getCentralDirectoryLength();

    public abstract byte[] getLocalFileDataData();

    public abstract byte[] getCentralDirectoryData();

    public abstract void parseFromLocalFileData(byte[] arg0, int arg1, int arg2) throws java.util.zip.ZipException;

    public abstract void parseFromCentralDirectoryData(byte[] arg0, int arg1, int arg2) throws java.util.zip.ZipException;

}
