package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/W32FileUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class W32FileUtils extends com.sun.jna.platform.FileUtils {

    // ========== МЕТОДЫ ==========

    public W32FileUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.FileUtils.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasTrash() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void moveToTrash(java.io.File[] arg0) throws java.io.IOException {
        // Байткод инструкций: 76
        // Строковые константы: "Move to trash failed: ", ": ", "Move to trash aborted"
        // Вызовы методов: com.sun.jna.platform.win32.ShellAPI$SHFILEOPSTRUCT.<init>, java.io.File.getAbsolutePath, com.sun.jna.platform.win32.ShellAPI$SHFILEOPSTRUCT.encodePaths, com.sun.jna.WString.<init>, com.sun.jna.platform.win32.Shell32.SHFileOperation и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Shell32.INSTANCE, com.sun.jna.platform.win32.ShellAPI$SHFILEOPSTRUCT.wFunc, com.sun.jna.platform.win32.ShellAPI$SHFILEOPSTRUCT.pFrom, com.sun.jna.platform.win32.ShellAPI$SHFILEOPSTRUCT.fFlags, com.sun.jna.platform.win32.ShellAPI$SHFILEOPSTRUCT.fAnyOperationsAborted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
