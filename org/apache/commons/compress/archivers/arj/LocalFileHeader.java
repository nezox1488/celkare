package org.apache.commons.compress.archivers.arj;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/arj/LocalFileHeader.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class LocalFileHeader {

    // ========== ПОЛЯ ==========
    int archiverVersionNumber;
    int minVersionToExtract;
    int hostOS;
    int arjFlags;
    int method;
    int fileType;
    int reserved;
    int dateTimeModified;
    long compressedSize;
    long originalSize;
    long originalCrc32;
    int fileSpecPosition;
    int fileAccessMode;
    int firstChapter;
    int lastChapter;
    int extendedFilePosition;
    int dateTimeAccessed;
    int dateTimeCreated;
    int originalSizeEvenForVolumes;
    java.lang.String name;
    java.lang.String comment;
    byte[][] extendedHeaders;

    // ========== МЕТОДЫ ==========

    LocalFileHeader() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.arj.LocalFileHeader.extendedHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 210
        // Строковые константы: "LocalFileHeader [archiverVersi...", ", minVersionToExtract=", ", hostOS=" и еще 20
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.toString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.arj.LocalFileHeader.archiverVersionNumber, org.apache.commons.compress.archivers.arj.LocalFileHeader.minVersionToExtract, org.apache.commons.compress.archivers.arj.LocalFileHeader.hostOS, org.apache.commons.compress.archivers.arj.LocalFileHeader.arjFlags, org.apache.commons.compress.archivers.arj.LocalFileHeader.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
