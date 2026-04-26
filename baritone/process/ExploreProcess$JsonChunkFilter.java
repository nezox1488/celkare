package baritone.process;

// Декомпилировано с демаппингом из: baritone/process/ExploreProcess$JsonChunkFilter.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

class ExploreProcess$JsonChunkFilter implements baritone.process.ExploreProcess$IChunkFilter {

    // ========== ПОЛЯ ==========
    private final boolean invert;
    final baritone.process.ExploreProcess this$0;
    private final baritone.api.utils.MyChunkPos[] positions;
    private final it.unimi.dsi.fastutil.longs.LongOpenHashSet inFilter;

    // ========== МЕТОДЫ ==========

    ExploreProcess$JsonChunkFilter(baritone.process.ExploreProcess arg0, java.nio.file.Path arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.Object.<init>, com.google.gson.GsonBuilder.<init>, com.google.gson.GsonBuilder.create, java.nio.file.Files.newInputStream, java.io.InputStreamReader.<init> и другие...
        // Доступ к полям: baritone.process.ExploreProcess$JsonChunkFilter.this$0, baritone.process.ExploreProcess$JsonChunkFilter.invert, baritone.process.ExploreProcess$JsonChunkFilter.positions, baritone.process.ExploreProcess$JsonChunkFilter.inFilter, baritone.api.utils.MyChunkPos.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int countRemain() {
        // Байткод инструкций: 54
        // Числовые константы: 2147483647
        // Вызовы методов: baritone.process.ExploreProcess$BaritoneChunkCache.<init>, baritone.process.ExploreProcess$BaritoneChunkCache.isAlreadyExplored, baritone.Baritone.settings, java.lang.Integer.intValue и другие...
        // Доступ к полям: baritone.process.ExploreProcess$JsonChunkFilter.invert, baritone.process.ExploreProcess$JsonChunkFilter.this$0, baritone.process.ExploreProcess$JsonChunkFilter.positions, baritone.api.utils.MyChunkPos.x, baritone.api.utils.MyChunkPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public baritone.process.ExploreProcess$Status isAlreadyExplored(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: switch.acD.class, it.unimi.dsi.fastutil.longs.LongOpenHashSet.contains
        // Доступ к полям: baritone.process.ExploreProcess$JsonChunkFilter.inFilter, baritone.process.ExploreProcess$JsonChunkFilter.invert, baritone.process.ExploreProcess$Status.EXPLORED, baritone.process.ExploreProcess$Status.UNKNOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
