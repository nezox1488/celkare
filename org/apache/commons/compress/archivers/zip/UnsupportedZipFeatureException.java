package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/UnsupportedZipFeatureException.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class UnsupportedZipFeatureException extends java.util.zip.ZipException {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException$Feature reason;
    private final org.apache.commons.compress.archivers.zip.ZipArchiveEntry entry;
    private static final long serialVersionUID = 20130101;

    // ========== МЕТОДЫ ==========

    public UnsupportedZipFeatureException(org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException$Feature arg0, org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "unsupported feature ", " used in entry "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getName, java.lang.StringBuilder.toString, java.util.zip.ZipException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException.reason, org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException.entry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnsupportedZipFeatureException(org.apache.commons.compress.archivers.zip.ZipMethod arg0, org.apache.commons.compress.archivers.zip.ZipArchiveEntry arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "unsupported feature method '", "' used in entry "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.compress.archivers.zip.ZipMethod.name, org.apache.commons.compress.archivers.zip.ZipArchiveEntry.getName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException$Feature.METHOD, org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException.reason, org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException.entry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UnsupportedZipFeatureException(org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException$Feature arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "unsupported feature ", " used in archive."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.zip.ZipException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException.reason, org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException.entry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException$Feature getFeature() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException.reason
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.commons.compress.archivers.zip.ZipArchiveEntry getEntry() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.archivers.zip.UnsupportedZipFeatureException.entry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
