package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/FindCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class FindCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 54
        // Строковые константы: "No positions known, are you su..."
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMin, java.util.ArrayList.<init>, baritone.api.command.argument.IArgConsumer.hasAny, baritone.api.command.argument.IArgConsumer.getDatatypeFor, java.util.List.add и другие...
        // Доступ к полям: baritone.api.command.datatypes.BlockById.INSTANCE, baritone.command.defaults.FindCommand.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 24
        // Строковые константы: "The find command searches thro...", "Tab completion will suggest on...", "" и еще 2
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static switch.adZ[] lambda$execute$1(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$execute$2(baritone.command.defaults.FindCommand arg0, switch.adZ arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.command.defaults.FindCommand.logDirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 20
        // Вызовы методов: baritone.api.command.helpers.TabCompleteHelper.<init>, com.google.common.collect.ImmutableSet.stream, java.util.Objects.requireNonNull, java.util.stream.Stream.map, baritone.api.command.helpers.TabCompleteHelper.append
        // Доступ к полям: baritone.cache.CachedChunk.BLOCKS_TO_KEEP_TRACK_OF, switch.adL.mQ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public FindCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "find"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private switch.adZ positionToComponent(baritone.api.utils.BetterBlockPos arg0) {
        // Байткод инструкций: 70
        // Строковые константы: "%s %s %s", "%sgoal %s", "Click to set goal to this posi..."
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format, baritone.api.utils.BetterBlockPos.toString, switch.aeg.<init>, switch.adX.class и другие...
        // Доступ к полям: baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z, baritone.api.command.IBaritoneChatControl.FORCE_COMMAND_PREFIX, switch.aek.native
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.stream.Stream lambda$execute$0(baritone.api.utils.BetterBlockPos arg0, switch.zC arg1) {
        // Байткод инструкций: 17
        // Числовые константы: 2147483647
        // Вызовы методов: baritone.api.utils.IPlayerContext.worldData, baritone.api.cache.IWorldData.getCachedWorld, switch.adI.volatile, switch.Me.float, baritone.api.cache.ICachedWorld.getLocationsOf
        // Доступ к полям: baritone.command.defaults.FindCommand.ctx, switch.adL.mQ, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Find positions of a certain bl..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
