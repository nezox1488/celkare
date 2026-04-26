package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/CommonDialogs.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class CommonDialogs {

    // ========== МЕТОДЫ ==========

    private CommonDialogs() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.glass.ui.CommonDialogs$FileChooserResult showFileChooser(com.sun.glass.ui.Window arg0, java.io.File arg1, java.lang.String arg2, java.lang.String arg3, int arg4, boolean arg5, java.util.List arg6, int arg7) {
        // Байткод инструкций: 59
        // Строковые константы: "", "Type parameter must be equal t..."
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.CommonDialogs.convertFolder, java.lang.IllegalArgumentException.<init>, java.util.List.size, java.util.List.toArray и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.File showFolderChooser(com.sun.glass.ui.Window arg0, java.io.File arg1, java.lang.String arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.CommonDialogs.convertFolder, com.sun.glass.ui.CommonDialogs.convertTitle, com.sun.glass.ui.Application.staticCommonDialogs_showFolderChooser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String convertFolder(java.io.File arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Unable to get a canonical path...", "Folder parameter must be a val...", ""
        // Вызовы методов: java.io.File.isDirectory, java.io.File.getCanonicalPath, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String convertTitle(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Строковые константы: ""
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static com.sun.glass.ui.CommonDialogs$FileChooserResult createFileChooserResult(java.lang.String[] arg0, com.sun.glass.ui.CommonDialogs$ExtensionFilter[] arg1, int arg2) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.ArrayList.<init>, java.io.File.<init>, java.util.List.add, com.sun.glass.ui.CommonDialogs$FileChooserResult.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
