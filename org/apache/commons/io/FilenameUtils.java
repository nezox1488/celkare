package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/FilenameUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FilenameUtils {

    // ========== ПОЛЯ ==========
    private static final int NOT_FOUND = -1;
    public static final char EXTENSION_SEPARATOR = 46;
    public static final java.lang.String EXTENSION_SEPARATOR_STR;
    private static final char UNIX_SEPARATOR = 47;
    private static final char WINDOWS_SEPARATOR = 92;
    private static final char SYSTEM_SEPARATOR;
    private static final char OTHER_SEPARATOR;

    // ========== МЕТОДЫ ==========

    public FilenameUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isSystemWindows() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.commons.io.FilenameUtils.SYSTEM_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isSeparator(char arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String normalize(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.FilenameUtils.doNormalize
        // Доступ к полям: org.apache.commons.io.FilenameUtils.SYSTEM_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String normalize(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.io.FilenameUtils.doNormalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String normalizeNoEndSeparator(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.FilenameUtils.doNormalize
        // Доступ к полям: org.apache.commons.io.FilenameUtils.SYSTEM_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String normalizeNoEndSeparator(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.io.FilenameUtils.doNormalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String doNormalize(java.lang.String arg0, char arg1, boolean arg2) {
        // Байткод инструкций: 335
        // Строковые константы: ""
        // Вызовы методов: org.apache.commons.io.FilenameUtils.failIfNullBytePresent, java.lang.String.length, org.apache.commons.io.FilenameUtils.getPrefixLength, java.lang.String.getChars, java.lang.System.arraycopy и другие...
        // Доступ к полям: org.apache.commons.io.FilenameUtils.SYSTEM_SEPARATOR, org.apache.commons.io.FilenameUtils.OTHER_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String concat(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: org.apache.commons.io.FilenameUtils.getPrefixLength, org.apache.commons.io.FilenameUtils.normalize, java.lang.String.length, java.lang.String.charAt, org.apache.commons.io.FilenameUtils.isSeparator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean directoryContains(java.lang.String arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 26
        // Строковые константы: "Directory must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.io.IOCase.checkEquals, org.apache.commons.io.IOCase.checkStartsWith
        // Доступ к полям: org.apache.commons.io.IOCase.SYSTEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String separatorsToUnix(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String separatorsToWindows(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String separatorsToSystem(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.io.FilenameUtils.isSystemWindows, org.apache.commons.io.FilenameUtils.separatorsToWindows, org.apache.commons.io.FilenameUtils.separatorsToUnix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getPrefixLength(java.lang.String arg0) {
        // Байткод инструкций: 192
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, org.apache.commons.io.FilenameUtils.isSeparator, java.lang.String.indexOf, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOfLastSeparator(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.String.lastIndexOf, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOfExtension(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.String.lastIndexOf, org.apache.commons.io.FilenameUtils.indexOfLastSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String getPrefix(java.lang.String arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.commons.io.FilenameUtils.getPrefixLength, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getPath(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.FilenameUtils.doGetPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getPathNoEndSeparator(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.FilenameUtils.doGetPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String doGetPath(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 42
        // Строковые константы: ""
        // Вызовы методов: org.apache.commons.io.FilenameUtils.getPrefixLength, org.apache.commons.io.FilenameUtils.indexOfLastSeparator, java.lang.String.length, java.lang.String.substring, org.apache.commons.io.FilenameUtils.failIfNullBytePresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getFullPath(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.FilenameUtils.doGetFullPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getFullPathNoEndSeparator(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.FilenameUtils.doGetFullPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String doGetFullPath(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 56
        // Вызовы методов: org.apache.commons.io.FilenameUtils.getPrefixLength, java.lang.String.length, org.apache.commons.io.FilenameUtils.getPrefix, org.apache.commons.io.FilenameUtils.indexOfLastSeparator, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getName(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.commons.io.FilenameUtils.failIfNullBytePresent, org.apache.commons.io.FilenameUtils.indexOfLastSeparator, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void failIfNullBytePresent(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Null byte present in file/path..."
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getBaseName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.FilenameUtils.getName, org.apache.commons.io.FilenameUtils.removeExtension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getExtension(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Строковые константы: ""
        // Вызовы методов: org.apache.commons.io.FilenameUtils.indexOfExtension, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String removeExtension(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.commons.io.FilenameUtils.failIfNullBytePresent, org.apache.commons.io.FilenameUtils.indexOfExtension, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean equals(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FilenameUtils.equals
        // Доступ к полям: org.apache.commons.io.IOCase.SENSITIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean equalsOnSystem(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FilenameUtils.equals
        // Доступ к полям: org.apache.commons.io.IOCase.SYSTEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean equalsNormalized(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FilenameUtils.equals
        // Доступ к полям: org.apache.commons.io.IOCase.SENSITIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean equalsNormalizedOnSystem(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FilenameUtils.equals
        // Доступ к полям: org.apache.commons.io.IOCase.SYSTEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean equals(java.lang.String arg0, java.lang.String arg1, boolean arg2, org.apache.commons.io.IOCase arg3) {
        // Байткод инструкций: 45
        // Строковые константы: "Error normalizing one or both ..."
        // Вызовы методов: org.apache.commons.io.FilenameUtils.normalize, java.lang.NullPointerException.<init>, org.apache.commons.io.IOCase.checkEquals
        // Доступ к полям: org.apache.commons.io.IOCase.SENSITIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isExtension(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.commons.io.FilenameUtils.failIfNullBytePresent, java.lang.String.isEmpty, org.apache.commons.io.FilenameUtils.indexOfExtension, org.apache.commons.io.FilenameUtils.getExtension, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isExtension(java.lang.String arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: org.apache.commons.io.FilenameUtils.failIfNullBytePresent, org.apache.commons.io.FilenameUtils.indexOfExtension, org.apache.commons.io.FilenameUtils.getExtension, java.lang.String.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isExtension(java.lang.String arg0, java.util.Collection arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: org.apache.commons.io.FilenameUtils.failIfNullBytePresent, java.util.Collection.isEmpty, org.apache.commons.io.FilenameUtils.indexOfExtension, org.apache.commons.io.FilenameUtils.getExtension, java.util.Collection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean wildcardMatch(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.FilenameUtils.wildcardMatch
        // Доступ к полям: org.apache.commons.io.IOCase.SENSITIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean wildcardMatchOnSystem(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.FilenameUtils.wildcardMatch
        // Доступ к полям: org.apache.commons.io.IOCase.SYSTEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean wildcardMatch(java.lang.String arg0, java.lang.String arg1, org.apache.commons.io.IOCase arg2) {
        // Байткод инструкций: 174
        // Строковые константы: "?", "*"
        // Вызовы методов: org.apache.commons.io.FilenameUtils.splitOnTokens, java.util.Stack.<init>, java.util.Stack.size, java.util.Stack.pop, java.lang.String.equals и другие...
        // Доступ к полям: org.apache.commons.io.IOCase.SENSITIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.String[] splitOnTokens(java.lang.String arg0) {
        // Байткод инструкций: 109
        // Строковые константы: "?", "*"
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.toCharArray, java.util.ArrayList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
