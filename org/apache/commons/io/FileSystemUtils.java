package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/FileSystemUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FileSystemUtils {

    // ========== ПОЛЯ ==========
    private static final org.apache.commons.io.FileSystemUtils INSTANCE;
    private static final int INIT_PROBLEM = -1;
    private static final int OTHER = 0;
    private static final int WINDOWS = 1;
    private static final int UNIX = 2;
    private static final int POSIX_UNIX = 3;
    private static final int OS;
    private static final java.lang.String DF;

    // ========== МЕТОДЫ ==========

    public FileSystemUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long freeSpace(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Числовые константы: -1
        // Вызовы методов: org.apache.commons.io.FileSystemUtils.freeSpaceOS
        // Доступ к полям: org.apache.commons.io.FileSystemUtils.INSTANCE, org.apache.commons.io.FileSystemUtils.OS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long freeSpaceKb(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Числовые константы: -1
        // Вызовы методов: org.apache.commons.io.FileSystemUtils.freeSpaceKb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long freeSpaceKb(java.lang.String arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.FileSystemUtils.freeSpaceOS
        // Доступ к полям: org.apache.commons.io.FileSystemUtils.INSTANCE, org.apache.commons.io.FileSystemUtils.OS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long freeSpaceKb() throws java.io.IOException {
        // Байткод инструкций: 3
        // Числовые константы: -1
        // Вызовы методов: org.apache.commons.io.FileSystemUtils.freeSpaceKb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long freeSpaceKb(long arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Строковые константы: "."
        // Вызовы методов: java.io.File.<init>, java.io.File.getAbsolutePath, org.apache.commons.io.FileSystemUtils.freeSpaceKb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long freeSpaceOS(java.lang.String arg0, int arg1, boolean arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 55
        // Строковые константы: "Path must not be null", "Unsupported operating system", "Exception caught when determin..."
        // Числовые константы: 1024
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.io.FileSystemUtils.freeSpaceWindows, org.apache.commons.io.FileSystemUtils.freeSpaceUnix, java.lang.IllegalStateException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long freeSpaceWindows(java.lang.String arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 91
        // Строковые константы: """, """, "cmd.exe" и еще 4
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.commons.io.FilenameUtils.normalize, java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long parseDir(java.lang.String arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 110
        // Строковые константы: "Command line 'dir /-c' did not...", "'"
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.lang.Character.isDigit, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long freeSpaceUnix(java.lang.String arg0, boolean arg1, boolean arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 175
        // Строковые константы: "Path must not be empty", "-", "k" и еще 11
        // Вызовы методов: java.lang.String.isEmpty, java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.commons.io.FileSystemUtils.DF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    long parseBytes(java.lang.String arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 55
        // Строковые константы: "Command line '", "' did not find free space in r...", "for path '" и еще 5
        // Вызовы методов: java.lang.Long.parseLong, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.io.FileSystemUtils.DF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    java.util.List performCommand(java.lang.String[] arg0, int arg1, long arg2) throws java.io.IOException {
        // Байткод инструкций: 165
        // Строковые константы: "Command line returned OS error...", "' for command ", "Command line did not return an..." и еще 2
        // Вызовы методов: java.util.ArrayList.<init>, org.apache.commons.io.ThreadMonitor.start, org.apache.commons.io.FileSystemUtils.openProcess, java.lang.Process.getInputStream, java.lang.Process.getOutputStream и другие...
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Process openProcess(java.lang.String[] arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Runtime.getRuntime, java.lang.Runtime.exec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
