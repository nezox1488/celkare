package baritone.api.cache;

// Декомпилировано с демаппингом из: baritone/api/cache/IWaypointCollection.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IWaypointCollection {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Set getAllWaypoints();

    public abstract baritone.api.cache.IWaypoint getMostRecentByTag(baritone.api.cache.IWaypoint$Tag arg0);

    public abstract void removeWaypoint(baritone.api.cache.IWaypoint arg0);

    public abstract java.util.Set getByTag(baritone.api.cache.IWaypoint$Tag arg0);

    public abstract void addWaypoint(baritone.api.cache.IWaypoint arg0);

}
