package com.sun.jna.platform;

// Декомпилировано с демаппингом из: com/sun/jna/platform/FileUtils$DefaultFileUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class FileUtils$DefaultFileUtils extends com.sun.jna.platform.FileUtils {

    // ========== МЕТОДЫ ==========

    private FileUtils$DefaultFileUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.FileUtils.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.io.File getTrashDirectory() {
        // Байткод инструкций: 61
        // Строковые константы: "user.home", ".Trash", "Trash" и еще 5
        // Вызовы методов: java.lang.System.getProperty, java.io.File.<init>, java.io.File.exists и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasTrash() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.FileUtils$DefaultFileUtils.getTrashDirectory, java.io.File.exists
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void moveToTrash(java.io.File[] arg0) throws java.io.IOException {
        // Байткод инструкций: 63
        // Строковые константы: "No trash location found (defin...", "The following files could not ..."
        // Вызовы методов: com.sun.jna.platform.FileUtils$DefaultFileUtils.getTrashDirectory, java.io.File.exists, java.io.IOException.<init>, java.util.ArrayList.<init>, java.io.File.getName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    FileUtils$DefaultFileUtils(com.sun.jna.platform.FileUtils$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.FileUtils$DefaultFileUtils.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
