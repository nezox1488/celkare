package baritone.api.cache;

// Декомпилировано с демаппингом из: baritone/api/cache/ICachedRegion.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface ICachedRegion implements baritone.api.cache.IBlockTypeAccess {

    // ========== МЕТОДЫ ==========

    public abstract boolean isCached(int arg0, int arg1);

    public abstract int getX();

    public abstract int getZ();

}
