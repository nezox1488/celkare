package org.apache.commons.compress.compressors;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/FileNameUtil.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class FileNameUtil {

    // ========== ПОЛЯ ==========
    private final java.util.Map compressSuffix;
    private final java.util.Map uncompressSuffix;
    private final int longestCompressedSuffix;
    private final int shortestCompressedSuffix;
    private final int longestUncompressedSuffix;
    private final int shortestUncompressedSuffix;
    private final java.lang.String defaultExtension;

    // ========== МЕТОДЫ ==========

    public FileNameUtil(java.util.Map arg0, java.lang.String arg1) {
        // Байткод инструкций: 100
        // Числовые константы: -2147483648, 2147483647, -2147483648, 2147483647
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.Collections.unmodifiableMap, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.FileNameUtil.compressSuffix, org.apache.commons.compress.compressors.FileNameUtil.uncompressSuffix, org.apache.commons.compress.compressors.FileNameUtil.longestCompressedSuffix, org.apache.commons.compress.compressors.FileNameUtil.longestUncompressedSuffix, org.apache.commons.compress.compressors.FileNameUtil.shortestCompressedSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCompressedFilename(java.lang.String arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.String.toLowerCase, java.lang.String.length, java.lang.String.substring, java.util.Map.containsKey
        // Доступ к полям: java.util.Locale.ENGLISH, org.apache.commons.compress.compressors.FileNameUtil.shortestCompressedSuffix, org.apache.commons.compress.compressors.FileNameUtil.longestCompressedSuffix, org.apache.commons.compress.compressors.FileNameUtil.uncompressSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getUncompressedFilename(java.lang.String arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.String.toLowerCase, java.lang.String.length, java.lang.String.substring, java.util.Map.get, java.lang.StringBuilder.<init>
        // Доступ к полям: java.util.Locale.ENGLISH, org.apache.commons.compress.compressors.FileNameUtil.shortestCompressedSuffix, org.apache.commons.compress.compressors.FileNameUtil.longestCompressedSuffix, org.apache.commons.compress.compressors.FileNameUtil.uncompressSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getCompressedFilename(java.lang.String arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.String.toLowerCase, java.lang.String.length, java.lang.String.substring, java.util.Map.get, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: java.util.Locale.ENGLISH, org.apache.commons.compress.compressors.FileNameUtil.shortestUncompressedSuffix, org.apache.commons.compress.compressors.FileNameUtil.longestUncompressedSuffix, org.apache.commons.compress.compressors.FileNameUtil.compressSuffix, org.apache.commons.compress.compressors.FileNameUtil.defaultExtension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
