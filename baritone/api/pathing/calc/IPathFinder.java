package baritone.api.pathing.calc;

// Декомпилировано с демаппингом из: baritone/api/pathing/calc/IPathFinder.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IPathFinder {

    // ========== МЕТОДЫ ==========

    public abstract baritone.api.pathing.goals.Goal getGoal();

    public abstract java.util.Optional bestPathSoFar();

    public abstract baritone.api.utils.PathCalculationResult calculate(long arg0, long arg1);

    public abstract java.util.Optional pathToMostRecentNodeConsidered();

    public abstract boolean isFinished();

}
