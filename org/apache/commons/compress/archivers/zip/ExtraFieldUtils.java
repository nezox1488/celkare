package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ExtraFieldUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ExtraFieldUtils {

    // ========== ПОЛЯ ==========
    private static final int WORD = 4;
    private static final java.util.Map implementations;

    // ========== МЕТОДЫ ==========

    public ExtraFieldUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void register(java.lang.Class arg0) {
        // Байткод инструкций: 57
        // Строковые константы: " doesn't implement ZipExtraFie...", " is not a concrete class", "'s no-arg constructor is not p..."
        // Вызовы методов: java.lang.Class.newInstance, org.apache.commons.compress.archivers.zip.ZipExtraField.getHeaderId, java.util.Map.put, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ExtraFieldUtils.implementations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.compress.archivers.zip.ZipExtraField createExtraField(org.apache.commons.compress.archivers.zip.ZipShort arg0) throws java.lang.InstantiationException, java.lang.IllegalAccessException {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Map.get, java.lang.Class.newInstance, org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.<init>, org.apache.commons.compress.archivers.zip.UnrecognizedExtraField.setHeaderId
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ExtraFieldUtils.implementations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.compress.archivers.zip.ZipExtraField[] parse(byte[] arg0) throws java.util.zip.ZipException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ExtraFieldUtils.parse
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ExtraFieldUtils$UnparseableExtraField.THROW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.compress.archivers.zip.ZipExtraField[] parse(byte[] arg0, boolean arg1) throws java.util.zip.ZipException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ExtraFieldUtils.parse
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ExtraFieldUtils$UnparseableExtraField.THROW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.compress.archivers.zip.ZipExtraField[] parse(byte[] arg0, boolean arg1, org.apache.commons.compress.archivers.zip.ExtraFieldUtils$UnparseableExtraField arg2) throws java.util.zip.ZipException {
        // Байткод инструкций: 184
        // Строковые константы: "bad extra field starting at ", ".  Block length of ", " bytes exceeds remaining" и еще 3
        // Вызовы методов: java.util.ArrayList.<init>, org.apache.commons.compress.archivers.zip.ZipShort.<init>, org.apache.commons.compress.archivers.zip.ZipShort.getValue, org.apache.commons.compress.archivers.zip.ExtraFieldUtils$UnparseableExtraField.getKey, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] mergeLocalFileDataData(org.apache.commons.compress.archivers.zip.ZipExtraField[] arg0) {
        // Байткод инструкций: 136
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipExtraField.getLocalFileDataLength, org.apache.commons.compress.archivers.zip.ZipShort.getValue, org.apache.commons.compress.archivers.zip.ZipExtraField.getHeaderId, org.apache.commons.compress.archivers.zip.ZipShort.getBytes, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] mergeCentralDirectoryData(org.apache.commons.compress.archivers.zip.ZipExtraField[] arg0) {
        // Байткод инструкций: 136
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ZipExtraField.getCentralDirectoryLength, org.apache.commons.compress.archivers.zip.ZipShort.getValue, org.apache.commons.compress.archivers.zip.ZipExtraField.getHeaderId, org.apache.commons.compress.archivers.zip.ZipShort.getBytes, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
