package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/PermissionHelper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PermissionHelper {

    // ========== ПОЛЯ ==========
    private static boolean awtInitialized;
    private static java.security.Permission awtClipboardPermission;

    // ========== МЕТОДЫ ==========

    private static synchronized java.security.Permission getAWTClipboardPermission() {
        // Байткод инструкций: 40
        // Строковые константы: "java.awt.AWTPermission", "accessClipboard"
        // Вызовы методов: java.lang.Class.getClassLoader, java.lang.Class.forName, java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance
        // Доступ к полям: com.sun.javafx.tk.PermissionHelper.awtInitialized, com.sun.javafx.tk.PermissionHelper.awtClipboardPermission
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void checkClipboardPermission() {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.System.getSecurityManager, java.lang.SecurityManager.checkPermission, com.sun.javafx.tk.PermissionHelper.getAWTClipboardPermission
        // Доступ к полям: com.sun.javafx.FXPermissions.ACCESS_CLIPBOARD_PERMISSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void checkClipboardPermission(java.security.AccessControlContext arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "AccessControlContext is null"
        // Вызовы методов: java.lang.System.getSecurityManager, java.security.AccessControlException.<init>, java.lang.SecurityManager.checkPermission, com.sun.javafx.tk.PermissionHelper.getAWTClipboardPermission
        // Доступ к полям: com.sun.javafx.FXPermissions.ACCESS_CLIPBOARD_PERMISSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private PermissionHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
