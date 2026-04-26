package baritone.api.pathing.calc;

// Декомпилировано с демаппингом из: baritone/api/pathing/calc/IPathingControlManager.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IPathingControlManager {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Optional mostRecentCommand();

    public abstract void registerProcess(baritone.api.process.IBaritoneProcess arg0);

    public abstract baritone.api.process.IBaritoneProcess getActiveProcess();

    public abstract java.util.HashSet getAllProcesses();

    public abstract java.util.Optional mostRecentInControl();

}
