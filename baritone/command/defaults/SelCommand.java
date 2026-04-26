package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/SelCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class SelCommand extends baritone.api.command.Command {

    // ========== ПОЛЯ ==========
    private baritone.api.schematic.ISchematic clipboard;
    baritone.api.utils.BetterBlockPos pos1;
    private baritone.api.selection.ISelectionManager manager;
    private switch.adv clipboardOffset;

    // ========== МЕТОДЫ ==========

    public SelCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "sel", "selection", "s"
        // Вызовы методов: baritone.api.command.Command.<init>, baritone.api.IBaritone.getSelectionManager, baritone.api.IBaritone.getGameEventHandler, baritone.command.defaults.SelCommand$1.<init>, baritone.api.event.listener.IEventBus.registerEventListener
        // Доступ к полям: baritone.command.defaults.SelCommand.baritone, baritone.command.defaults.SelCommand.manager, baritone.command.defaults.SelCommand.pos1, baritone.command.defaults.SelCommand.clipboard, baritone.command.defaults.SelCommand.clipboardOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hiddenFromHelp() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 806
        // Строковые константы: "действие", "Сначала установите pos1, прежд...", "Первая позиция была установлен..." и еще 16
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.getString, baritone.command.defaults.SelCommand$Action.getByName, baritone.api.command.argument.IArgConsumer.consumed, baritone.api.command.exception.CommandInvalidTypeException.<init>, baritone.api.command.exception.CommandInvalidStateException.<init> и другие...
        // Доступ к полям: baritone.command.defaults.SelCommand$Action.POS1, baritone.command.defaults.SelCommand$Action.POS2, baritone.command.defaults.SelCommand.pos1, baritone.command.defaults.SelCommand.mc, baritone.command.defaults.SelCommand.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Команда подобная WorldEdit"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 112
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.hasExactlyOne, baritone.api.command.helpers.TabCompleteHelper.<init>, baritone.command.defaults.SelCommand$Action.getAllNames, baritone.api.command.helpers.TabCompleteHelper.append, baritone.api.command.argument.IArgConsumer.getString и другие...
        // Доступ к полям: baritone.command.defaults.SelCommand$Action.POS1, baritone.command.defaults.SelCommand$Action.POS2, baritone.api.command.datatypes.RelativeBlockPos.INSTANCE, baritone.command.defaults.SelCommand$Action.SET, baritone.command.defaults.SelCommand$Action.WALLS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 104
        // Строковые константы: "Команда "sel" позволяет вам уп...", "", "С помощью этих выделений вы мо..." и еще 22
        // Вызовы методов: java.util.Arrays.asList и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
