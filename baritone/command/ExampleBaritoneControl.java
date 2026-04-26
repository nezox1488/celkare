package baritone.command;

// Декомпилировано с демаппингом из: baritone/command/ExampleBaritoneControl.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class ExampleBaritoneControl implements baritone.api.event.listener.AbstractGameEventListener, baritone.api.utils.Helper {

    // ========== ПОЛЯ ==========
    private final baritone.api.command.manager.ICommandManager manager;
    private static final baritone.api.Settings settings;

    // ========== МЕТОДЫ ==========

    private static java.lang.String[] lambda$onPreTabComplete$1(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ExampleBaritoneControl(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, baritone.api.IBaritone.getCommandManager, baritone.api.IBaritone.getGameEventHandler, baritone.api.event.listener.IEventBus.registerEventListener
        // Доступ к полям: baritone.command.ExampleBaritoneControl.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean runCommand(java.lang.String arg0) {
        // Байткод инструкций: 163
        // Строковые константы: "help", "set toggle %s", "set %s" и еще 1
        // Вызовы методов: java.lang.String.isEmpty, baritone.command.ExampleBaritoneControl.runCommand, baritone.command.manager.CommandManager.expand, switch.CD.volatile, java.lang.String.length и другие...
        // Доступ к полям: baritone.command.ExampleBaritoneControl.manager, baritone.command.ExampleBaritoneControl.settings, baritone.api.Settings.byLowerName, java.util.Locale.US, baritone.api.Settings.allSettings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void logRanCommand(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 69
        // Строковые константы: "> %s", "Click to rerun command"
        // Вызовы методов: java.lang.Boolean.booleanValue, java.lang.String.format, switch.aeg.<init>, switch.aei.class, switch.aeh.float и другие...
        // Доступ к полям: baritone.command.ExampleBaritoneControl.settings, baritone.api.Settings.echoCommands, baritone.api.Settings$Setting.value, baritone.api.Settings.censorRanCommands, switch.aek.catch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0) {
        // Байткод инструкций: 114
        // Строковые константы: "true", "false", "false" и еще 1
        // Вызовы методов: baritone.command.argument.CommandArguments.from, baritone.command.argument.ArgConsumer.<init>, baritone.command.argument.ArgConsumer.hasAtMost, baritone.command.argument.ArgConsumer.hasExactly, baritone.api.command.helpers.TabCompleteHelper.<init> и другие...
        // Доступ к полям: baritone.command.ExampleBaritoneControl.manager, baritone.command.ExampleBaritoneControl.settings, baritone.api.Settings.byLowerName, java.util.Locale.US, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onSendChatMessage(baritone.api.event.events.ChatEvent arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: baritone.api.event.events.ChatEvent.getMessage, java.lang.String.startsWith, baritone.api.event.events.ChatEvent.cancel, java.lang.String.length, java.lang.String.substring
        // Доступ к полям: baritone.command.ExampleBaritoneControl.settings, baritone.api.Settings.prefix, baritone.api.Settings$Setting.value, baritone.api.command.IBaritoneChatControl.FORCE_COMMAND_PREFIX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPreTabComplete(baritone.api.event.events.TabCompleteEvent arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Boolean.booleanValue, java.lang.String.startsWith, java.lang.String.length, java.lang.String.substring, baritone.command.argument.CommandArguments.from и другие...
        // Доступ к полям: baritone.command.ExampleBaritoneControl.settings, baritone.api.Settings.prefixControl, baritone.api.Settings$Setting.value, baritone.api.event.events.TabCompleteEvent.prefix, baritone.api.Settings.prefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String lambda$onPreTabComplete$0(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
