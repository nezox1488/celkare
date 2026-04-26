package baritone.selection;

// Декомпилировано с демаппингом из: baritone/selection/SelectionRenderer.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class SelectionRenderer implements baritone.api.event.listener.AbstractGameEventListener, baritone.utils.IRenderer {

    // ========== ПОЛЯ ==========
    private final baritone.selection.SelectionManager manager;
    public static final double SELECTION_BOX_EXPANSION = 0.005;

    // ========== МЕТОДЫ ==========

    public void onRenderPass(baritone.api.event.events.RenderEvent arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.api.event.events.RenderEvent.getModelViewStack, baritone.selection.SelectionManager.getSelections, baritone.selection.SelectionRenderer.renderSelections
        // Доступ к полям: baritone.selection.SelectionRenderer.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SelectionRenderer(baritone.Baritone arg0, baritone.selection.SelectionManager arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, baritone.Baritone.getGameEventHandler, baritone.api.event.listener.IEventBus.registerEventListener
        // Доступ к полям: baritone.selection.SelectionRenderer.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void renderSelections(switch.finally arg0, baritone.api.selection.ISelection[] arg1) {
        // Байткод инструкций: 140
        // Числовые константы: 0.005
        // Вызовы методов: java.lang.Float.floatValue, java.lang.Boolean.booleanValue, baritone.utils.IRenderer.startLines, baritone.api.selection.ISelection.aabb, baritone.utils.IRenderer.drawAABB и другие...
        // Доступ к полям: baritone.selection.SelectionRenderer.settings, baritone.api.Settings.selectionOpacity, baritone.api.Settings$Setting.value, baritone.api.Settings.renderSelectionIgnoreDepth, baritone.api.Settings.selectionLineWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
