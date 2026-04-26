package baritone.cache;

// Декомпилировано с демаппингом из: baritone/cache/WorldProvider.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class WorldProvider implements baritone.api.cache.IWorldProvider, baritone.api.utils.Helper {

    // ========== ПОЛЯ ==========
    private static final java.util.Map worldCache;
    private baritone.cache.WorldData currentWorld;
    private switch.afp mcWorld;

    // ========== МЕТОДЫ ==========

    public WorldProvider() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final baritone.cache.WorldData getCurrentWorld() {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.cache.WorldProvider.detectAndHandleBrokenLoading
        // Доступ к полям: baritone.cache.WorldProvider.currentWorld
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void initWorld(switch.FU arg0) {
        // Байткод инструкций: 176
        // Строковые константы: "baritone", "World seems to be a replay. No...", ":" и еще 3
        // Вызовы методов: switch.vm.short, switch.vm.public, switch.HQ.class, java.nio.file.Path.toFile, switch.aeJ.class и другие...
        // Доступ к полям: baritone.cache.WorldProvider.mc, switch.apb.finally, switch.vm.volatile, switch.Xw.else, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.cache.IWorldData getCurrentWorld() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.cache.WorldProvider.getCurrentWorld
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void closeWorld() {
        // Байткод инструкций: 16
        // Вызовы методов: baritone.cache.WorldData.onClose
        // Доступ к полям: baritone.cache.WorldProvider.currentWorld, baritone.cache.WorldProvider.mcWorld
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void detectAndHandleBrokenLoading() {
        // Байткод инструкций: 65
        // Строковые константы: "mc.world unloaded unnoticed! U...", "mc.world loaded unnoticed! Loa...", "Retrying to load Baritone cach..."
        // Вызовы методов: java.io.PrintStream.println, baritone.cache.WorldProvider.closeWorld, switch.On.bi, baritone.cache.WorldProvider.initWorld, switch.vm.public и другие...
        // Доступ к полям: baritone.cache.WorldProvider.mcWorld, baritone.cache.WorldProvider.mc, switch.vm.volatile, baritone.cache.WorldProvider.currentWorld, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void ifWorldLoaded(java.util.function.Consumer arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.cache.WorldProvider.detectAndHandleBrokenLoading, java.util.function.Consumer.accept
        // Доступ к полям: baritone.cache.WorldProvider.currentWorld
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static baritone.cache.WorldData lambda$initWorld$0(switch.FU arg0, java.nio.file.Path arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.cache.WorldData.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
