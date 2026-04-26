package org.lwjgl.system;

// Декомпилировано с демаппингом из: org/lwjgl/system/SharedLibraryLoader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SharedLibraryLoader {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.locks.Lock EXTRACT_PATH_LOCK;
    private static java.nio.file.Path extractPath;

    // ========== МЕТОДЫ ==========

    private SharedLibraryLoader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.nio.channels.FileChannel load(java.lang.String arg0, java.lang.String arg1, java.net.URL arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "	Failed to extract ", " library"
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.nio.file.Path.resolve, org.lwjgl.system.SharedLibraryLoader.getExtractPath, org.lwjgl.system.Platform.get, org.lwjgl.system.SharedLibraryLoader.workaroundJDK8195129 и другие...
        // Доступ к полям: org.lwjgl.system.SharedLibraryLoader.EXTRACT_PATH_LOCK, org.lwjgl.system.SharedLibraryLoader.extractPath, org.lwjgl.system.Platform.WINDOWS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void initExtractPath(java.nio.file.Path arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.nio.file.Path.toAbsolutePath, java.nio.file.Path.toString, org.lwjgl.system.Configuration.get, java.lang.String.isEmpty, java.lang.StringBuilder.<init>
        // Доступ к полям: org.lwjgl.system.Configuration.LIBRARY_PATH, java.io.File.pathSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.nio.file.Path getExtractPath(java.lang.String arg0, java.net.URL arg1) {
        // Байткод инструкций: 208
        // Строковые константы: "lwjgl", "user.name", "java.io.tmpdir" и еще 10
        // Вызовы методов: org.lwjgl.system.Configuration.get, java.nio.file.Paths.get, org.lwjgl.Version.getVersion, java.lang.String.replace, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.lwjgl.system.Configuration.SHARED_LIBRARY_EXTRACT_PATH, org.lwjgl.system.Configuration.SHARED_LIBRARY_EXTRACT_DIRECTORY, org.lwjgl.system.Platform.WINDOWS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.channels.FileChannel extract(java.nio.file.Path arg0, java.net.URL arg1) throws java.io.IOException {
        // Байткод инструкций: 181
        // Строковые константы: "	Found at: %s", "    Extracting: %s\n", "            to: %s\n"
        // Вызовы методов: java.nio.file.Files.exists, java.net.URL.openStream, java.nio.file.Files.newInputStream, org.lwjgl.system.SharedLibraryLoader.crc, java.lang.Boolean.valueOf и другие...
        // Доступ к полям: org.lwjgl.system.Configuration.DEBUG_LOADER, org.lwjgl.system.SharedLibraryLoader.extractPath, java.nio.file.StandardCopyOption.REPLACE_EXISTING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.channels.FileChannel lock(java.nio.file.Path arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "	File is locked by another pro...", "Failed to lock file."
        // Числовые константы: 9223372036854775807, 9223372036854775807
        // Вызовы методов: java.nio.channels.FileChannel.open, java.nio.channels.FileChannel.tryLock, java.lang.Boolean.valueOf, org.lwjgl.system.Configuration.get, java.lang.Boolean.booleanValue
        // Доступ к полям: org.lwjgl.system.Configuration.DEBUG_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long crc(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.zip.CRC32.<init>, java.io.InputStream.read, java.util.zip.CRC32.update, java.util.zip.CRC32.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static boolean canWrite(java.nio.file.Path arg0, java.nio.file.Path arg1, java.net.URL arg2) {
        // Байткод инструкций: 96
        // Строковые константы: ".lwjgl.test"
        // Вызовы методов: java.nio.file.Files.exists, java.nio.file.Files.isWritable, java.nio.file.Path.getParent, java.nio.file.Path.resolve, java.nio.file.Files.createDirectories и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void canWriteCleanup(java.nio.file.Path arg0, java.nio.file.Path arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: java.nio.file.Files.deleteIfExists, java.nio.file.Path.getParent, java.nio.file.Files.isSameFile, java.nio.file.Files.list, java.util.stream.Stream.findAny и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean workaroundJDK8195129(java.nio.file.Path arg0) {
        // Байткод инструкций: 14
        // Строковые константы: ".dll"
        // Вызовы методов: org.lwjgl.system.Platform.get, java.nio.file.Path.toString, java.lang.String.endsWith
        // Доступ к полям: org.lwjgl.system.Platform.WINDOWS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void $closeResource(java.lang.Throwable arg0, java.lang.AutoCloseable arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.AutoCloseable.close, java.lang.Throwable.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
