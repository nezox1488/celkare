package baritone.process;

// Декомпилировано с демаппингом из: baritone/process/ExploreProcess$BaritoneChunkCache.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

class ExploreProcess$BaritoneChunkCache implements baritone.process.ExploreProcess$IChunkFilter {

    // ========== ПОЛЯ ==========
    final baritone.process.ExploreProcess this$0;
    private final baritone.api.cache.ICachedWorld cache;

    // ========== МЕТОДЫ ==========

    ExploreProcess$BaritoneChunkCache(baritone.process.ExploreProcess arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, baritone.process.ExploreProcess.access$000, baritone.Baritone.getWorldProvider, baritone.cache.WorldProvider.getCurrentWorld, baritone.cache.WorldData.getCachedWorld
        // Доступ к полям: baritone.process.ExploreProcess$BaritoneChunkCache.this$0, baritone.process.ExploreProcess$BaritoneChunkCache.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.process.ExploreProcess$Status isAlreadyExplored(int arg0, int arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: baritone.api.cache.ICachedWorld.isCached, baritone.cache.CachedWorld.regionLoaded, baritone.Baritone.getExecutor, java.util.concurrent.Executor.execute
        // Доступ к полям: baritone.process.ExploreProcess$BaritoneChunkCache.cache, baritone.process.ExploreProcess$Status.EXPLORED, baritone.process.ExploreProcess$Status.UNKNOWN, baritone.process.ExploreProcess$Status.NOT_EXPLORED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int countRemain() {
        // Байткод инструкций: 2
        // Числовые константы: 2147483647
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void lambda$isAlreadyExplored$0(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.cache.CachedWorld.tryLoadFromDisk
        // Доступ к полям: baritone.process.ExploreProcess$BaritoneChunkCache.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
