package baritone.api.cache;

// Декомпилировано с демаппингом из: baritone/api/cache/ICachedWorld.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface ICachedWorld {

    // ========== МЕТОДЫ ==========

    public abstract void save();

    public abstract baritone.api.cache.ICachedRegion getRegion(int arg0, int arg1);

    public abstract void reloadAllFromDisk();

    public abstract void queueForPacking(switch.afX arg0);

    public abstract boolean isCached(int arg0, int arg1);

    public abstract java.util.ArrayList getLocationsOf(java.lang.String arg0, int arg1, int arg2, int arg3, int arg4);

}
