package baritone.api.cache;

// Декомпилировано с демаппингом из: baritone/api/cache/IWorldScanner.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IWorldScanner {

    // ========== МЕТОДЫ ==========

    public java.util.List scanChunkRadius(baritone.api.utils.IPlayerContext arg0, java.util.List arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.List.toArray, baritone.api.utils.BlockOptionalMetaLookup.<init>, baritone.api.cache.IWorldScanner.scanChunkRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract int repack(baritone.api.utils.IPlayerContext arg0, int arg1);

    public java.util.List scanChunk(baritone.api.utils.IPlayerContext arg0, java.util.List arg1, switch.acD arg2, int arg3, int arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.utils.BlockOptionalMetaLookup.<init>, baritone.api.cache.IWorldScanner.scanChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.util.List scanChunk(baritone.api.utils.IPlayerContext arg0, baritone.api.utils.BlockOptionalMetaLookup arg1, switch.acD arg2, int arg3, int arg4);

    public abstract int repack(baritone.api.utils.IPlayerContext arg0);

    public abstract java.util.List scanChunkRadius(baritone.api.utils.IPlayerContext arg0, baritone.api.utils.BlockOptionalMetaLookup arg1, int arg2, int arg3, int arg4);

}
