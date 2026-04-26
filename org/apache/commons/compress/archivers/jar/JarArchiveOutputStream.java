package org.apache.commons.compress.archivers.jar;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/jar/JarArchiveOutputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class JarArchiveOutputStream extends org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream {

    // ========== ПОЛЯ ==========
    private boolean jarMarkerAdded;

    // ========== МЕТОДЫ ==========

    public JarArchiveOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.jar.JarArchiveOutputStream.jarMarkerAdded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putArchiveEntry(org.apache.commons.compress.archivers.ArchiveEntry arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.compress.archivers.zip.JarMarker.getInstance, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.addAsFirstExtraField, org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream.putArchiveEntry
        // Доступ к полям: org.apache.commons.compress.archivers.jar.JarArchiveOutputStream.jarMarkerAdded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
