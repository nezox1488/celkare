package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinMenuItemDelegate$CommandIDManager.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class WinMenuItemDelegate$CommandIDManager {

    // ========== ПОЛЯ ==========
    private static final int FIRST_ID = 1;
    private static final int LAST_ID = 65535;
    private static java.util.List freeList;
    private static final java.util.Map map;
    private static int nextID;

    // ========== МЕТОДЫ ==========

    WinMenuItemDelegate$CommandIDManager() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static synchronized int getID(com.sun.glass.ui.win.WinMenuItemDelegate arg0) {
        // Байткод инструкций: 35
        // Числовые константы: 65535
        // Вызовы методов: java.util.List.isEmpty, java.lang.Integer.valueOf, java.util.List.size, java.util.List.remove, java.util.Map.put
        // Доступ к полям: com.sun.glass.ui.win.WinMenuItemDelegate$CommandIDManager.freeList, com.sun.glass.ui.win.WinMenuItemDelegate$CommandIDManager.nextID, com.sun.glass.ui.win.WinMenuItemDelegate$CommandIDManager.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static synchronized void freeID(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.remove, java.util.List.add
        // Доступ к полям: com.sun.glass.ui.win.WinMenuItemDelegate$CommandIDManager.map, com.sun.glass.ui.win.WinMenuItemDelegate$CommandIDManager.freeList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.glass.ui.win.WinMenuItemDelegate getHandler(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get
        // Доступ к полям: com.sun.glass.ui.win.WinMenuItemDelegate$CommandIDManager.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
