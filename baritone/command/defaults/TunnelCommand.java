package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/TunnelCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class TunnelCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public boolean hiddenFromHelp() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.stream.Stream.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Копает туннель в вашем направл..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public TunnelCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "tunnel"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 338
        // Строковые константы: "Ширина и глубина должны быть н...", "Создание туннеля высотой %s бл...", "Goal: %s"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.command.argument.IArgConsumer.hasExactly, baritone.api.command.argument.IArgConsumer.getArgs, java.util.LinkedList.get, baritone.api.command.argument.ICommandArgument.getValue и другие...
        // Доступ к полям: baritone.command.defaults.TunnelCommand.ctx, baritone.command.defaults.TunnelCommand$1.$SwitchMap$net$minecraft$util$Direction, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 24
        // Строковые константы: "Команда "tunnel" копает туннел...", "", "Usage:" и еще 2
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
