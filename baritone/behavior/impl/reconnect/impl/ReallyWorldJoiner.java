package baritone.behavior.impl.reconnect.impl;

// Декомпилировано с демаппингом из: baritone/behavior/impl/reconnect/impl/ReallyWorldJoiner.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class ReallyWorldJoiner extends baritone.behavior.impl.reconnect.AbstractReconnectJoiner {

    // ========== ПОЛЯ ==========
    private boolean wasInGriefMenu;

    // ========== МЕТОДЫ ==========

    private void resetFields() {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.behavior.impl.reconnect.impl.ReallyWorldJoiner.getReconnectBehavior, baritone.behavior.impl.reconnect.ReconnectBehavior.reset
        // Доступ к полям: baritone.behavior.impl.reconnect.impl.ReallyWorldJoiner.wasInGriefMenu
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String getScreenTitle() {
        // Байткод инструкций: 24
        // Вызовы методов: switch.Yf.getTitle, switch.adZ.volatile, java.lang.String.toLowerCase
        // Доступ к полям: switch.aAv.a_, switch.vm.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean useCompass() {
        // Байткод инструкций: 58
        // Вызовы методов: baritone.behavior.impl.reconnect.impl.ReallyWorldJoiner.isGriefMenuScreen, switch.aHq.volatile, java.lang.Integer.valueOf, switch.ee.class и другие...
        // Доступ к полям: baritone.behavior.impl.reconnect.impl.ReallyWorldJoiner.wasInGriefMenu, switch.sK.MH, switch.aAv.a_, switch.vm.volatile, switch.qs.this
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void doClickInWindow(switch.Yf arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 45
        // Вызовы методов: switch.Yf.getTicksInScreen, switch.lG.class, baritone.behavior.impl.reconnect.impl.ReallyWorldJoiner.resetFields
        // Доступ к полям: switch.aAv.a_, switch.vm.volatile, switch.qs.this, switch.Xb.instanceof, switch.qH.super
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private switch.VB getGriefSlot(baritone.behavior.impl.reconnect.ReconnectRequest arg0, java.util.List arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.List.get, baritone.behavior.impl.reconnect.ReconnectRequest.getId, java.lang.Integer.parseInt, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onPlayerUpdate(baritone.api.event.events.PlayerUpdateEvent arg0) {
        // Байткод инструкций: 81
        // Строковые константы: "mega", "выбор сервера"
        // Вызовы методов: baritone.api.event.events.PlayerUpdateEvent.getState, baritone.behavior.impl.reconnect.impl.ReallyWorldJoiner.useCompass, baritone.behavior.impl.reconnect.impl.ReallyWorldJoiner.getReconnectBehavior, baritone.behavior.impl.reconnect.ReconnectBehavior.getReconnectRequest, baritone.behavior.impl.reconnect.impl.ReallyWorldJoiner.getScreenTitle и другие...
        // Доступ к полям: baritone.api.event.events.type.EventState.PRE, switch.aAv.a_, switch.vm.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReallyWorldJoiner(baritone.behavior.impl.reconnect.ReconnectBehavior arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.behavior.impl.reconnect.AbstractReconnectJoiner.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isGriefMenuScreen() {
        // Байткод инструкций: 15
        // Строковые константы: "выбор"
        // Вызовы методов: baritone.behavior.impl.reconnect.impl.ReallyWorldJoiner.getScreenTitle, java.lang.String.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
