package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/NativeLibraryLoader$NoexecVolumeDetector.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class NativeLibraryLoader$NoexecVolumeDetector {

    // ========== МЕТОДЫ ==========

    private static boolean canExecuteExecutable(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, java.io.File.canExecute, java.io.File.toPath, java.nio.file.Files.getPosixFilePermissions, java.util.EnumSet.of
        // Доступ к полям: java.nio.file.attribute.PosixFilePermission.OWNER_EXECUTE, java.nio.file.attribute.PosixFilePermission.GROUP_EXECUTE, java.nio.file.attribute.PosixFilePermission.OTHERS_EXECUTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private NativeLibraryLoader$NoexecVolumeDetector() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$000(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.internal.NativeLibraryLoader$NoexecVolumeDetector.canExecuteExecutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
