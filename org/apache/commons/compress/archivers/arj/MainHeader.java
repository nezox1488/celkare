package org.apache.commons.compress.archivers.arj;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/arj/MainHeader.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class MainHeader {

    // ========== ПОЛЯ ==========
    int archiverVersionNumber;
    int minVersionToExtract;
    int hostOS;
    int arjFlags;
    int securityVersion;
    int fileType;
    int reserved;
    int dateTimeCreated;
    int dateTimeModified;
    long archiveSize;
    int securityEnvelopeFilePosition;
    int fileSpecPosition;
    int securityEnvelopeLength;
    int encryptionVersion;
    int lastChapter;
    int arjProtectionFactor;
    int arjFlags2;
    java.lang.String name;
    java.lang.String comment;
    byte[] extendedHeaderBytes;

    // ========== МЕТОДЫ ==========

    MainHeader() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.arj.MainHeader.extendedHeaderBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 192
        // Строковые константы: "MainHeader [archiverVersionNum...", ", minVersionToExtract=", ", hostOS=" и еще 18
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.toString, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.arj.MainHeader.archiverVersionNumber, org.apache.commons.compress.archivers.arj.MainHeader.minVersionToExtract, org.apache.commons.compress.archivers.arj.MainHeader.hostOS, org.apache.commons.compress.archivers.arj.MainHeader.arjFlags, org.apache.commons.compress.archivers.arj.MainHeader.securityVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
