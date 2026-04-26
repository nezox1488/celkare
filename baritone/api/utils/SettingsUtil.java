package baritone.api.utils;

// Декомпилировано с демаппингом из: baritone/api/utils/SettingsUtil.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class SettingsUtil {

    // ========== ПОЛЯ ==========
    private static final java.util.regex.Pattern SETTING_PATTERN;
    private static final java.lang.String[] JAVA_ONLY_SETTINGS;
    private static final java.nio.file.Path SETTINGS_PATH;

    // ========== МЕТОДЫ ==========

    public static java.lang.String settingToString(baritone.api.Settings$Setting arg0) throws java.lang.IllegalStateException {
        // Байткод инструкций: 13
        // Вызовы методов: baritone.api.utils.SettingsUtil.javaOnlySetting, baritone.api.Settings$Setting.getName, baritone.api.utils.SettingsUtil.settingValueToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized void save(baritone.api.Settings arg0) {
        // Байткод инструкций: 59
        // Строковые константы: "Exception thrown while saving ..."
        // Вызовы методов: java.nio.file.Files.newBufferedWriter, baritone.api.utils.SettingsUtil.modifiedSettings, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: baritone.api.utils.SettingsUtil.SETTINGS_PATH, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String settingValueToString(baritone.api.Settings$Setting arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.utils.SettingsUtil.settingValueToString
        // Доступ к полям: baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String maybeCensor(int arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "<censored>"
        // Вызовы методов: baritone.api.BaritoneAPI.getSettings, java.lang.Boolean.booleanValue, java.lang.Integer.toString
        // Доступ к полям: baritone.api.Settings.censorCoordinates, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void readAndApply(baritone.api.Settings arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Baritone settings file not fou...", "Exception while reading Barito..."
        // Вызовы методов: baritone.api.utils.SettingsUtil.forEachLine, java.io.PrintStream.println, java.lang.Exception.printStackTrace
        // Доступ к полям: baritone.api.utils.SettingsUtil.SETTINGS_PATH, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void forEachLine(java.nio.file.Path arg0, java.util.function.Consumer arg1) throws java.io.IOException {
        // Байткод инструкций: 46
        // Вызовы методов: java.nio.file.Files.newBufferedReader, java.io.BufferedReader.readLine, java.lang.String.isEmpty, baritone.api.utils.SettingsUtil.isComment, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String settingValueToString(baritone.api.Settings$Setting arg0, java.lang.Object arg1) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 24
        // Вызовы методов: baritone.api.Settings$Setting.getType, baritone.api.utils.SettingsUtil$Parser.getParser, baritone.api.Settings$Setting.getValueClass, baritone.api.Settings$Setting.getName, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List modifiedSettings(baritone.api.Settings arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, baritone.api.Settings$Setting.getName
        // Доступ к полям: baritone.api.Settings.allSettings, baritone.api.Settings$Setting.value, java.lang.System.out, baritone.api.Settings$Setting.defaultValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public SettingsUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean javaOnlySetting(baritone.api.Settings$Setting arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: baritone.api.Settings$Setting.getName, java.lang.String.equalsIgnoreCase
        // Доступ к полям: baritone.api.utils.SettingsUtil.JAVA_ONLY_SETTINGS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isComment(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "#", "//"
        // Вызовы методов: java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void lambda$readAndApply$0(baritone.api.Settings arg0, java.lang.String arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "setting", "value"
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches, java.io.PrintStream.println, java.util.regex.Matcher.group, java.lang.String.toLowerCase
        // Доступ к полям: baritone.api.utils.SettingsUtil.SETTING_PATTERN, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String settingTypeToString(baritone.api.Settings$Setting arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "(?:\w+\.)+(\w+)", "$1"
        // Вызовы методов: baritone.api.Settings$Setting.getType, java.lang.reflect.Type.getTypeName, java.lang.String.replaceAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void parseAndApply(baritone.api.Settings arg0, java.lang.String arg1, java.lang.String arg2) throws java.lang.NumberFormatException, java.lang.IllegalStateException {
        // Байткод инструкций: 48
        // Строковые константы: "No setting by that name"
        // Вызовы методов: java.util.Map.get, java.lang.IllegalStateException.<init>, baritone.api.Settings$Setting.getValueClass, baritone.api.Settings$Setting.getType, baritone.api.utils.SettingsUtil$Parser.getParser
        // Доступ к полям: baritone.api.Settings.byLowerName, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String settingDefaultToString(baritone.api.Settings$Setting arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.utils.SettingsUtil.settingValueToString
        // Доступ к полям: baritone.api.Settings$Setting.defaultValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
