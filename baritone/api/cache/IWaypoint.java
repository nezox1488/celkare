package baritone.api.cache;

// Декомпилировано с демаппингом из: baritone/api/cache/IWaypoint.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IWaypoint {

    // ========== МЕТОДЫ ==========

    public abstract baritone.api.utils.BetterBlockPos getLocation();

    public abstract baritone.api.cache.IWaypoint$Tag getTag();

    public abstract long getCreationTimestamp();

    public abstract java.lang.String getName();

}
