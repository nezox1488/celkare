package baritone.cache;

// Декомпилировано с демаппингом из: baritone/cache/WorldScanner.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final enum WorldScanner extends java.lang.Enum implements baritone.api.cache.IWorldScanner {

    // ========== ПОЛЯ ==========
    private static final int[] DEFAULT_COORDINATE_ITERATION_ORDER;
    private static final baritone.cache.WorldScanner[] $VALUES;
    public static final baritone.cache.WorldScanner INSTANCE;

    // ========== МЕТОДЫ ==========

    private boolean scanChunkInto(int arg0, int arg1, switch.afX arg2, baritone.api.utils.BlockOptionalMetaLookup arg3, java.util.Collection arg4, int arg5, int arg6, int arg7, int[] arg8) {
        // Байткод инструкций: 113
        // Вызовы методов: switch.afX.native, switch.agc.class, switch.agc.instanceof, switch.adE.class, baritone.api.utils.BlockOptionalMetaLookup.has и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int repack(baritone.api.utils.IPlayerContext arg0, int arg1) {
        // Байткод инструкций: 75
        // Вызовы методов: baritone.api.utils.IPlayerContext.world, switch.afp.transient, baritone.api.utils.IPlayerContext.worldData, baritone.api.cache.IWorldData.getCachedWorld, baritone.api.utils.IPlayerContext.playerFeet и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static baritone.cache.WorldScanner[] $values() {
        // Байткод инструкций: 7
        // Доступ к полям: baritone.cache.WorldScanner.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List scanChunk(baritone.api.utils.IPlayerContext arg0, baritone.api.utils.BlockOptionalMetaLookup arg1, switch.acD arg2, int arg3, int arg4) {
        // Байткод инструкций: 58
        // Вызовы методов: baritone.api.utils.BlockOptionalMetaLookup.blocks, java.util.List.isEmpty, java.util.Collections.emptyList, baritone.api.utils.IPlayerContext.world, switch.afp.transient и другие...
        // Доступ к полям: switch.acD.float, switch.acD.volatile, baritone.cache.WorldScanner.DEFAULT_COORDINATE_ITERATION_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.cache.WorldScanner[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lbaritone.cache.WorldScanner;.clone
        // Доступ к полям: baritone.cache.WorldScanner.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int lambda$scanChunkRadius$0(int arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.intValue, java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int repack(baritone.api.utils.IPlayerContext arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.cache.WorldScanner.repack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private WorldScanner(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int lambda$scanChunkRadius$1(java.lang.Integer arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List scanChunkRadius(baritone.api.utils.IPlayerContext arg0, baritone.api.utils.BlockOptionalMetaLookup arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 159
        // Вызовы методов: java.util.ArrayList.<init>, baritone.api.utils.BlockOptionalMetaLookup.blocks, java.util.List.isEmpty, baritone.api.utils.IPlayerContext.world, switch.afp.transient и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.cache.WorldScanner valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
