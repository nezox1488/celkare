package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ZipArchiveInputStream$CurrentEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

final class ZipArchiveInputStream$CurrentEntry {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.compress.archivers.zip.ZipArchiveEntry entry;
    private boolean hasDataDescriptor;
    private boolean usesZip64;
    private long bytesRead;
    private long bytesReadFromStream;
    private final java.util.zip.CRC32 crc;
    private java.io.InputStream field42;

    // ========== МЕТОДЫ ==========

    private ZipArchiveInputStream$CurrentEntry() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.<init>, java.util.zip.CRC32.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.entry, org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ZipArchiveInputStream$CurrentEntry(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.apache.commons.compress.archivers.zip.ZipArchiveEntry access$100(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.entry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$202(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.hasDataDescriptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$200(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.hasDataDescriptor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.io.InputStream access$302(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry arg0, java.io.InputStream arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$402(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.usesZip64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.io.InputStream access$300(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.zip.CRC32 access$500(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.crc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$600(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.bytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$714(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry arg0, long arg1) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.bytesReadFromStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$614(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry arg0, long arg1) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.bytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$700(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.bytesReadFromStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static boolean access$400(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.usesZip64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static long access$708(org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream$CurrentEntry.bytesReadFromStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
