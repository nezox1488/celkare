package org.apache.commons.compress.archivers.jar;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/jar/JarArchiveInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class JarArchiveInputStream extends org.apache.commons.compress.archivers.zip.ZipArchiveInputStream {

    // ========== МЕТОДЫ ==========

    public JarArchiveInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.jar.JarArchiveEntry getNextJarEntry() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.compress.archivers.jar.JarArchiveInputStream.getNextZipEntry, org.apache.commons.compress.archivers.jar.JarArchiveEntry.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.ArchiveEntry getNextEntry() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.compress.archivers.jar.JarArchiveInputStream.getNextJarEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean matches(byte[] arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipArchiveInputStream.matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
