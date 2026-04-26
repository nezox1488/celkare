package com.sun.scenario;

// Декомпилировано с демаппингом из: com/sun/scenario/Settings.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Settings {

    // ========== ПОЛЯ ==========
    private final java.util.Map settings;
    private final java.util.concurrent.CopyOnWriteArrayList listeners;
    private static final java.lang.Object SETTINGS_KEY;

    // ========== МЕТОДЫ ==========

    private static synchronized com.sun.scenario.Settings getInstance() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getContextMap, java.util.Map.get, com.sun.scenario.Settings.<init>, java.util.Map.put
        // Доступ к полям: com.sun.scenario.Settings.SETTINGS_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void set(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.Settings.getInstance, com.sun.scenario.Settings.setImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setImpl(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.scenario.Settings.checkKeyArg, java.util.Map.put, java.util.concurrent.CopyOnWriteArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.sun.scenario.Settings.settings, com.sun.scenario.Settings.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String get(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.Settings.getInstance, com.sun.scenario.Settings.getImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getImpl(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.scenario.Settings.checkKeyArg, java.util.Map.get, java.lang.System.getProperty
        // Доступ к полям: com.sun.scenario.Settings.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean getBoolean(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.Settings.getInstance, com.sun.scenario.Settings.getBooleanImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean getBooleanImpl(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "true"
        // Вызовы методов: com.sun.scenario.Settings.getImpl, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean getBoolean(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.Settings.getInstance, com.sun.scenario.Settings.getBooleanImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean getBooleanImpl(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "false", "true"
        // Вызовы методов: com.sun.scenario.Settings.getImpl, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int getInt(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.Settings.getInstance, com.sun.scenario.Settings.getIntImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getIntImpl(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.scenario.Settings.getImpl, java.lang.Integer.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void addPropertyChangeListener(javafx.util.Callback arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.Settings.getInstance, com.sun.scenario.Settings.addPropertyChangeListenerImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addPropertyChangeListenerImpl(javafx.util.Callback arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.CopyOnWriteArrayList.add
        // Доступ к полям: com.sun.scenario.Settings.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void removePropertyChangeListener(javafx.util.Callback arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.Settings.getInstance, com.sun.scenario.Settings.removePropertyChangeListenerImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void removePropertyChangeListenerImpl(javafx.util.Callback arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.CopyOnWriteArrayList.remove
        // Доступ к полям: com.sun.scenario.Settings.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkKeyArg(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "", "null key not allowed"
        // Вызовы методов: java.lang.String.equals, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Settings() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.concurrent.CopyOnWriteArrayList.<init>
        // Доступ к полям: com.sun.scenario.Settings.settings, com.sun.scenario.Settings.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
