package org.apache.commons.compress.archivers;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/ArchiveStreamFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ArchiveStreamFactory {

    // ========== ПОЛЯ ==========
    public static final java.lang.String AR = "ar";
    public static final java.lang.String ARJ = "arj";
    public static final java.lang.String CPIO = "cpio";
    public static final java.lang.String DUMP = "dump";
    public static final java.lang.String JAR = "jar";
    public static final java.lang.String TAR = "tar";
    public static final java.lang.String ZIP = "zip";
    public static final java.lang.String SEVEN_Z = "7z";
    private java.lang.String entryEncoding;

    // ========== МЕТОДЫ ==========

    public ArchiveStreamFactory() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveStreamFactory.entryEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getEntryEncoding() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveStreamFactory.entryEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEntryEncoding(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveStreamFactory.entryEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.ArchiveInputStream createArchiveInputStream(java.lang.String arg0, java.io.InputStream arg1) throws org.apache.commons.compress.archivers.ArchiveException {
        // Байткод инструкций: 165
        // Строковые константы: "Archivername must not be null.", "InputStream must not be null.", "ar" и еще 10
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.String.equalsIgnoreCase, org.apache.commons.compress.archivers.ar.ArArchiveInputStream.<init>, org.apache.commons.compress.archivers.arj.ArjArchiveInputStream.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveStreamFactory.entryEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.ArchiveOutputStream createArchiveOutputStream(java.lang.String arg0, java.io.OutputStream arg1) throws org.apache.commons.compress.archivers.ArchiveException {
        // Байткод инструкций: 122
        // Строковые константы: "Archivername must not be null.", "OutputStream must not be null.", "ar" и еще 8
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.String.equalsIgnoreCase, org.apache.commons.compress.archivers.ar.ArArchiveOutputStream.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.setEncoding и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveStreamFactory.entryEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.ArchiveInputStream createArchiveInputStream(java.io.InputStream arg0) throws org.apache.commons.compress.archivers.ArchiveException {
        // Байткод инструкций: 230
        // Строковые константы: "Stream must not be null.", "Mark is not supported.", "7z" и еще 2
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.io.InputStream.markSupported, java.io.InputStream.mark, org.apache.commons.compress.utils.IOUtils.readFully, java.io.InputStream.reset и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.ArchiveStreamFactory.entryEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
