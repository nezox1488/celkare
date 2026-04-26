package baritone.api.command.helpers;

// Декомпилировано с демаппингом из: baritone/api/command/helpers/TabCompleteHelper.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class TabCompleteHelper {

    // ========== ПОЛЯ ==========
    private java.util.stream.Stream stream;

    // ========== МЕТОДЫ ==========

    public baritone.api.command.helpers.TabCompleteHelper filterPrefix(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.command.helpers.TabCompleteHelper.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.helpers.TabCompleteHelper sortAlphabetically() {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.api.command.helpers.TabCompleteHelper.sort
        // Доступ к полям: java.lang.String.CASE_INSENSITIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.helpers.TabCompleteHelper prepend(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.stream.Stream.of, baritone.api.command.helpers.TabCompleteHelper.prepend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$addSettings$3(baritone.api.Settings$Setting arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.api.utils.SettingsUtil.javaOnlySetting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public TabCompleteHelper() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.util.stream.Stream.empty
        // Доступ к полям: baritone.api.command.helpers.TabCompleteHelper.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.command.helpers.TabCompleteHelper addCommands(baritone.api.command.manager.ICommandManager arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.api.command.manager.ICommandManager.getRegistry, baritone.api.command.registry.Registry.descendingStream, java.util.stream.Stream.flatMap, java.util.stream.Stream.distinct, baritone.api.command.helpers.TabCompleteHelper.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$filterPrefix$0(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.toLowerCase, java.lang.String.startsWith
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.api.command.helpers.TabCompleteHelper map(java.util.function.Function arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.stream.Stream.map
        // Доступ к полям: baritone.api.command.helpers.TabCompleteHelper.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.helpers.TabCompleteHelper addSettings() {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.api.BaritoneAPI.getSettings, java.util.List.stream, java.util.stream.Stream.filter, java.util.stream.Stream.map, java.util.stream.Stream.sorted
        // Доступ к полям: baritone.api.Settings.allSettings, java.lang.String.CASE_INSENSITIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.helpers.TabCompleteHelper addModifiedSettings() {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.api.BaritoneAPI.getSettings, baritone.api.utils.SettingsUtil.modifiedSettings, java.util.List.stream, java.util.stream.Stream.map, java.util.stream.Stream.sorted
        // Доступ к полям: java.lang.String.CASE_INSENSITIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.helpers.TabCompleteHelper sort(java.util.Comparator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.stream.Stream.sorted
        // Доступ к полям: baritone.api.command.helpers.TabCompleteHelper.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.helpers.TabCompleteHelper append(java.util.stream.Stream arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.stream.Stream.concat
        // Доступ к полям: baritone.api.command.helpers.TabCompleteHelper.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public TabCompleteHelper(java.lang.String[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, java.util.stream.Stream.of
        // Доступ к полям: baritone.api.command.helpers.TabCompleteHelper.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.command.helpers.TabCompleteHelper append(java.lang.Class arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Class.getEnumConstants, java.util.stream.Stream.of, java.util.stream.Stream.map, baritone.api.command.helpers.TabCompleteHelper.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.helpers.TabCompleteHelper prepend(java.util.stream.Stream arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.stream.Stream.concat
        // Доступ к полям: baritone.api.command.helpers.TabCompleteHelper.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] build() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.stream.Stream.toArray
        // Доступ к полям: baritone.api.command.helpers.TabCompleteHelper.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream stream() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.api.command.helpers.TabCompleteHelper.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.helpers.TabCompleteHelper filter(java.util.function.Predicate arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.stream.Stream.filter
        // Доступ к полям: baritone.api.command.helpers.TabCompleteHelper.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.helpers.TabCompleteHelper append(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.stream.Stream.of, baritone.api.command.helpers.TabCompleteHelper.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.helpers.TabCompleteHelper prepend(java.lang.Class arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Class.getEnumConstants, java.util.stream.Stream.of, java.util.stream.Stream.map, baritone.api.command.helpers.TabCompleteHelper.prepend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.stream.Stream lambda$addCommands$2(baritone.api.command.ICommand arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.api.command.ICommand.getNames, java.util.List.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String[] lambda$build$1(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.helpers.TabCompleteHelper filterPrefixNamespaced(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: switch.Me.<init>, switch.Me.toString, baritone.api.command.helpers.TabCompleteHelper.filterPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public TabCompleteHelper(java.util.List arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, java.util.List.stream
        // Доступ к полям: baritone.api.command.helpers.TabCompleteHelper.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.command.helpers.TabCompleteHelper addToggleableSettings() {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.BaritoneAPI.getSettings, baritone.api.Settings.getAllValuesByType, java.util.List.stream, java.util.stream.Stream.map, java.util.stream.Stream.sorted
        // Доступ к полям: java.lang.String.CASE_INSENSITIVE_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
