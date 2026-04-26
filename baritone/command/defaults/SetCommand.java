package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/SetCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class SetCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    private static boolean lambda$execute$0(baritone.api.Settings$Setting arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.api.utils.SettingsUtil.javaOnlySetting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$execute$1(java.lang.String arg0, baritone.api.Settings$Setting arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.api.Settings$Setting.getName, java.lang.String.toLowerCase, java.lang.String.contains
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int lambda$execute$2(baritone.api.Settings$Setting arg0, baritone.api.Settings$Setting arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.api.Settings$Setting.getName, java.util.Comparator.compare
        // Доступ к полям: java.lang.String.CASE_INSENSITIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Изменение настроек баритона"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$execute$5(java.lang.String arg0, baritone.api.Settings$Setting arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.Settings$Setting.getName, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public SetCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "set", "setting", "settings"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 165
        // Строковые константы: "s", "save", "reset" и еще 11
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.hasAny, baritone.api.command.argument.IArgConsumer.getString, baritone.api.command.argument.IArgConsumer.hasExactlyOne, java.util.Arrays.asList, baritone.api.command.argument.IArgConsumer.peekString и другие...
        // Доступ к полям: java.util.Locale.US, baritone.api.Settings.byLowerName, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 52
        // Строковые константы: "Используя команду set, вы може...", "", "Использование:" и еще 9
        // Вызовы методов: java.util.Arrays.asList и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hiddenFromHelp() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 442
        // Строковые константы: "list", "s", "save" и еще 28
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.hasAny, baritone.api.command.argument.IArgConsumer.getString, java.lang.String.toLowerCase, java.util.Arrays.asList, java.util.List.contains и другие...
        // Доступ к полям: java.util.Locale.US, baritone.api.Settings.allSettings, baritone.api.Settings.prefix, baritone.api.Settings$Setting.value, switch.aek.native
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static switch.adZ lambda$execute$4(baritone.api.Settings$Setting arg0) {
        // Байткод инструкций: 124
        // Строковые константы: " (%s)", "", "\nТип: %s" и еще 3
        // Вызовы методов: baritone.api.utils.SettingsUtil.settingTypeToString, java.lang.String.format, switch.aeg.<init>, switch.aei.class, switch.aeh.float и другие...
        // Доступ к полям: switch.aek.protected, switch.aek.native, baritone.api.Settings.prefix, baritone.api.Settings$Setting.value, switch.aeq$class.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$execute$3(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "All %ssettings containing the ...", "modified ", "" и еще 3
        // Вызовы методов: java.lang.String.isEmpty, java.lang.String.format, baritone.command.defaults.SetCommand.logDirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
