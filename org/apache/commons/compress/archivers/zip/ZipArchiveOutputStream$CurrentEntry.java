package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ZipArchiveOutputStream$CurrentEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

final class ZipArchiveOutputStream$CurrentEntry {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.compress.archivers.zip.ZipArchiveEntry entry;
    private long localDataStart;
    private long dataStart;
    private long bytesRead;
    private boolean causedUseOfZip64;
    private boolean hasWritten;

    // ========== МЕТОДЫ ==========

    private ZipArchiveOutputStream$CurrentEntry(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.localDataStart, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.dataStart, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.bytesRead, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.causedUseOfZip64, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.entry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$000(org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.hasWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static org.apache.commons.compress.archivers.zip.ZipArchiveEntry access$100(org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.entry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$200(org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.dataStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$300(org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.bytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$400(org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.localDataStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static boolean access$500(org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.causedUseOfZip64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    ZipArchiveOutputStream$CurrentEntry(org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg0, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$002(org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.hasWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static long access$314(org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry arg0, long arg1) {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.bytesRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$402(org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry arg0, long arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.localDataStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$202(org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry arg0, long arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.dataStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static boolean access$502(org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream$CurrentEntry.causedUseOfZip64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
