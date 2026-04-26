package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/JarMarker.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class JarMarker implements org.apache.commons.compress.archivers.zip.ZipExtraField {

    // ========== ПОЛЯ ==========
    private static final org.apache.commons.compress.archivers.zip.ZipShort ID;
    private static final org.apache.commons.compress.archivers.zip.ZipShort NULL;
    private static final byte[] NO_BYTES;
    private static final org.apache.commons.compress.archivers.zip.JarMarker DEFAULT;

    // ========== МЕТОДЫ ==========

    public JarMarker() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.compress.archivers.zip.JarMarker getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.compress.archivers.zip.JarMarker.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getHeaderId() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.compress.archivers.zip.JarMarker.ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getLocalFileDataLength() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.compress.archivers.zip.JarMarker.NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipShort getCentralDirectoryLength() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.compress.archivers.zip.JarMarker.NULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getLocalFileDataData() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.compress.archivers.zip.JarMarker.NO_BYTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getCentralDirectoryData() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.compress.archivers.zip.JarMarker.NO_BYTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void parseFromLocalFileData(byte[] arg0, int arg1, int arg2) throws java.util.zip.ZipException {
        // Байткод инструкций: 9
        // Строковые константы: "JarMarker doesn't expect any d..."
        // Вызовы методов: java.util.zip.ZipException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parseFromCentralDirectoryData(byte[] arg0, int arg1, int arg2) throws java.util.zip.ZipException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.compress.archivers.zip.JarMarker.parseFromLocalFileData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
