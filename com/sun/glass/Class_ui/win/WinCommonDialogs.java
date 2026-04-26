package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinCommonDialogs.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class WinCommonDialogs {

    // ========== МЕТОДЫ ==========

    WinCommonDialogs() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native void _initIDs();

    private static native com.sun.glass.ui.CommonDialogs$FileChooserResult _showFileChooser(long arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, int arg4, boolean arg5, com.sun.glass.ui.CommonDialogs$ExtensionFilter[] arg6, int arg7);

    private static native java.lang.String _showFolderChooser(long arg0, java.lang.String arg1, java.lang.String arg2);

    static com.sun.glass.ui.CommonDialogs$FileChooserResult showFileChooser_impl(com.sun.glass.ui.Window arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, int arg4, boolean arg5, com.sun.glass.ui.CommonDialogs$ExtensionFilter[] arg6, int arg7) {
        // Байткод инструкций: 46
        // Вызовы методов: com.sun.glass.ui.win.WinWindow.setDeferredClosing, com.sun.glass.ui.Window.getNativeWindow, com.sun.glass.ui.win.WinCommonDialogs._showFileChooser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.io.File showFolderChooser_impl(com.sun.glass.ui.Window arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 52
        // Вызовы методов: com.sun.glass.ui.win.WinWindow.setDeferredClosing, com.sun.glass.ui.Window.getNativeWindow, com.sun.glass.ui.win.WinCommonDialogs._showFolderChooser, java.io.File.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
