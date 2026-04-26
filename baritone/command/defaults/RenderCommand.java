package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/RenderCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class RenderCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.stream.Stream.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 46
        // Строковые константы: "Done"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.utils.IPlayerContext.playerFeet, switch.i.class, baritone.command.defaults.RenderCommand.logDirect
        // Доступ к полям: baritone.command.defaults.RenderCommand.ctx, baritone.command.defaults.RenderCommand.mc, switch.vm.volatile, switch.v.JJ, baritone.api.utils.BetterBlockPos.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RenderCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "render"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 20
        // Строковые константы: "The render command fixes glitc...", "", "Usage:" и еще 1
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Fix glitched chunks"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
