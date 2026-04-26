package baritone;

// Декомпилировано с демаппингом из: baritone/Baritone.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class Baritone implements baritone.api.IBaritone {

    // ========== ПОЛЯ ==========
    private final baritone.process.ExploreProcess exploreProcess;
    private final baritone.process.BuilderProcess builderProcess;
    public baritone.utils.BlockStateInterface bsi;
    private final baritone.process.FarmProcess farmProcess;
    private final baritone.api.utils.IPlayerContext playerContext;
    private final baritone.utils.PathingControlManager pathingControlManager;
    private final baritone.command.manager.CommandManager commandManager;
    private static final java.io.File dir;
    private final baritone.behavior.impl.LookBehavior lookBehavior;
    private final baritone.behavior.impl.InventoryBehavior inventoryBehavior;
    private final baritone.selection.SelectionManager selectionManager;
    private final baritone.cache.WorldProvider worldProvider;
    private final baritone.process.MineProcess mineProcess;
    private final baritone.process.CustomGoalProcess customGoalProcess;
    private final baritone.process.BackfillProcess backfillProcess;
    private final baritone.process.InventoryPauserProcess inventoryPauserProcess;
    private final baritone.utils.InputOverrideHandler inputOverrideHandler;
    private final baritone.process.FollowProcess followProcess;
    private final baritone.behavior.impl.reconnect.ReconnectBehavior reconnectBehavior;
    private final baritone.event.GameEventHandler gameEventHandler;
    private final baritone.behavior.impl.PathingBehavior pathingBehavior;
    private final baritone.behavior.impl.ReallyWorldInfoBehavior reallyWorldInfoBehavior;
    private final baritone.behavior.impl.PVPBehavior PVPBehavior;
    private final baritone.process.GetToBlockProcess getToBlockProcess;
    private final baritone.behavior.impl.WaypointBehavior waypointBehavior;
    private static final java.util.concurrent.ThreadPoolExecutor threadPool;

    // ========== МЕТОДЫ ==========

    public baritone.cache.WorldProvider getWorldProvider() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.worldProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.behavior.impl.InventoryBehavior getInventoryBehavior() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.inventoryBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.selection.ISelectionManager getSelectionManager() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.Baritone.getSelectionManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.process.BackfillProcess getBackfillProcess() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.backfillProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.behavior.ILookBehavior getLookBehavior() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.Baritone.getLookBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.behavior.IPathingBehavior getPathingBehavior() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.Baritone.getPathingBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.behavior.impl.PathingBehavior getPathingBehavior() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.pathingBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.process.ICustomGoalProcess getCustomGoalProcess() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.Baritone.getCustomGoalProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.behavior.impl.WaypointBehavior getWaypointBehavior() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.waypointBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.process.MineProcess getMineProcess() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.mineProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.utils.IPlayerContext getPlayerContext() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.playerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.event.listener.IEventBus getGameEventHandler() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.gameEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.utils.PathingControlManager getPathingControlManager() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.pathingControlManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.command.manager.CommandManager getCommandManager() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.commandManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.process.ExploreProcess getExploreProcess() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.exploreProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.process.IGetToBlockProcess getGetToBlockProcess() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.Baritone.getGetToBlockProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.process.IExploreProcess getExploreProcess() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.Baritone.getExploreProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.concurrent.Executor getExecutor() {
        // Байткод инструкций: 2
        // Доступ к полям: baritone.Baritone.threadPool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$openClick$1() {
        // Байткод инструкций: 12
        // Числовые константы: 100
        // Вызовы методов: java.lang.Thread.sleep, switch.vm.execute
        // Доступ к полям: baritone.api.utils.Helper.mc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.process.IBuilderProcess getBuilderProcess() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.Baritone.getBuilderProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.behavior.impl.reconnect.ReconnectBehavior getReconnectBehavior() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.reconnectBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.process.IFarmProcess getFarmProcess() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.Baritone.getFarmProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void registerBehavior(baritone.behavior.Behavior arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.event.GameEventHandler.registerEventListener
        // Доступ к полям: baritone.Baritone.gameEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$openClick$0() {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.utils.GuiClick.<init>, switch.vm.volatile
        // Доступ к полям: baritone.api.utils.Helper.mc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.process.FollowProcess getFollowProcess() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.followProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.utils.InputOverrideHandler getInputOverrideHandler() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.inputOverrideHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.pathing.calc.IPathingControlManager getPathingControlManager() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.Baritone.getPathingControlManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void openClick() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Thread.<init>, java.lang.Thread.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.command.manager.ICommandManager getCommandManager() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.Baritone.getCommandManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.process.IMineProcess getMineProcess() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.Baritone.getMineProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.behavior.impl.LookBehavior getLookBehavior() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.lookBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.behavior.impl.ReallyWorldInfoBehavior getReallyWorldInfoBehavior() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.reallyWorldInfoBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.selection.SelectionManager getSelectionManager() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.selectionManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.process.IFollowProcess getFollowProcess() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.Baritone.getFollowProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Baritone() {
        // Байткод инструкций: 172
        // Вызовы методов: java.lang.Object.<init>, baritone.event.GameEventHandler.<init>, baritone.utils.player.PrimaryPlayerContext.<init>, baritone.behavior.impl.LookBehavior.<init>, baritone.behavior.impl.PathingBehavior.<init> и другие...
        // Доступ к полям: baritone.Baritone.gameEventHandler, baritone.Baritone.playerContext, baritone.Baritone.lookBehavior, baritone.Baritone.pathingBehavior, baritone.Baritone.reconnectBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.cache.IWorldProvider getWorldProvider() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.Baritone.getWorldProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.process.CustomGoalProcess getCustomGoalProcess() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.customGoalProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.process.BuilderProcess getBuilderProcess() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.builderProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.behavior.impl.PVPBehavior getPVPBehavior() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.PVPBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.utils.IInputOverrideHandler getInputOverrideHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.Baritone.getInputOverrideHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.process.FarmProcess getFarmProcess() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.farmProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.Settings settings() {
        // Байткод инструкций: 2
        // Вызовы методов: baritone.api.BaritoneAPI.getSettings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.process.GetToBlockProcess getGetToBlockProcess() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.getToBlockProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.File getDir() {
        // Байткод инструкций: 2
        // Доступ к полям: baritone.Baritone.dir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.process.InventoryPauserProcess getInventoryPauserProcess() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.Baritone.inventoryPauserProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
