package baritone.api;

// Декомпилировано с демаппингом из: baritone/api/IBaritone.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IBaritone {

    // ========== МЕТОДЫ ==========

    public abstract baritone.api.behavior.ILookBehavior getLookBehavior();

    public abstract baritone.api.cache.IWorldProvider getWorldProvider();

    public abstract baritone.api.process.IExploreProcess getExploreProcess();

    public abstract baritone.api.process.IFollowProcess getFollowProcess();

    public abstract baritone.api.behavior.IPathingBehavior getPathingBehavior();

    public abstract baritone.api.process.ICustomGoalProcess getCustomGoalProcess();

    public abstract baritone.api.event.listener.IEventBus getGameEventHandler();

    public abstract baritone.api.command.manager.ICommandManager getCommandManager();

    public abstract baritone.api.process.IMineProcess getMineProcess();

    public abstract void openClick();

    public abstract baritone.api.process.IFarmProcess getFarmProcess();

    public abstract baritone.api.utils.IPlayerContext getPlayerContext();

    public abstract baritone.api.utils.IInputOverrideHandler getInputOverrideHandler();

    public abstract baritone.api.pathing.calc.IPathingControlManager getPathingControlManager();

    public abstract baritone.api.process.IGetToBlockProcess getGetToBlockProcess();

    public abstract baritone.api.process.IBuilderProcess getBuilderProcess();

    public abstract baritone.api.selection.ISelectionManager getSelectionManager();

}
