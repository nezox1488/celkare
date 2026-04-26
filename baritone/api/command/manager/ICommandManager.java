package baritone.api.command.manager;

// Декомпилировано с демаппингом из: baritone/api/command/manager/ICommandManager.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface ICommandManager {

    // ========== МЕТОДЫ ==========

    public abstract baritone.api.command.registry.Registry getRegistry();

    public abstract java.util.stream.Stream tabComplete(switch.CD arg0);

    public abstract baritone.api.IBaritone getBaritone();

    public abstract boolean execute(switch.CD arg0);

    public abstract baritone.api.command.ICommand getCommand(java.lang.String arg0);

    public abstract boolean execute(java.lang.String arg0);

    public abstract java.util.stream.Stream tabComplete(java.lang.String arg0);

}
