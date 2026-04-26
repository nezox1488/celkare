package baritone;

// Декомпилировано с демаппингом из: baritone/BaritoneEventBridge.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final enum BaritoneEventBridge extends java.lang.Enum implements switch.aAv {

    // ========== ПОЛЯ ==========
    private static final baritone.BaritoneEventBridge[] $VALUES;
    public static final baritone.BaritoneEventBridge INSTANCE;

    // ========== МЕТОДЫ ==========

    public void onConnection(switch.aBX arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getAllBaritones, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void preChunkUnload(switch.my arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getAllBaritones, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: switch.Ay.super, switch.aAv.a_, switch.vm.volatile, baritone.api.event.events.type.EventState.PRE, baritone.api.event.events.ChunkEvent$Type.UNLOAD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isKeyDown(switch.ee arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getBaritone, switch.ee.else, baritone.api.event.events.SprintStateEvent.updateEvent, switch.aBQ.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAllowFlying(switch.le arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getBaritone, baritone.api.IBaritone.getPathingBehavior, baritone.api.behavior.IPathingBehavior.isPathing
        // Доступ к полям: switch.le.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void postChunkUnload(switch.my arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getAllBaritones, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: switch.Ay.super, switch.aAv.a_, switch.vm.volatile, baritone.api.event.events.type.EventState.POST, baritone.api.event.events.ChunkEvent$Type.UNLOAD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean preUpdateSuggestion(switch.FX arg0) {
        // Байткод инструкций: 104
        // Строковые константы: " ", " "
        // Вызовы методов: switch.FX.volatile, switch.ZS.static, java.lang.String.length, switch.ZS.super, java.lang.Math.min и другие...
        // Доступ к полям: baritone.api.event.events.TabCompleteEvent.completions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void lambda$postHandleMultiBlockChange$0(switch.acD[] arg0, switch.acA arg1, switch.sP arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: switch.sP.default, com.google.common.collect.ImmutableSet.contains, switch.acD.<init>
        // Доступ к полям: baritone.cache.CachedChunk.BLOCKS_TO_KEEP_TRACK_OF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPlayerDeath() {
        // Байткод инструкций: 43
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getAllBaritones, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: switch.Ay.super, switch.aAv.a_, switch.vm.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPostLoadWorld(switch.On arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getPrimaryBaritone, baritone.api.IBaritone.getGameEventHandler, baritone.api.event.events.WorldEvent.<init>, baritone.api.event.listener.IEventBus.onWorldEvent
        // Доступ к полям: baritone.api.event.events.type.EventState.POST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPostDispatchPacket(switch.Ci arg0, switch.SJ arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getAllBaritones, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: switch.SJ.class, switch.Ay.super, switch.aAv.a_, switch.vm.volatile, baritone.api.event.events.type.EventState.POST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void moveRelativeHead(switch.yL arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Float.floatValue, java.lang.Float.valueOf, java.lang.Class.isInstance, baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getBaritone
        // Доступ к полям: switch.yL.continue, baritone.api.event.events.RotationMoveEvent.INSTANCE, baritone.api.event.events.RotationMoveEvent$Type.MOTION_UPDATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onRayTrace(switch.aCB arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getBaritone, baritone.api.IBaritone.getGameEventHandler, baritone.api.event.listener.IEventBus.onRayTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPlayerUpdate(baritone.api.event.events.PlayerUpdateEvent arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getBaritone, baritone.api.IBaritone.getGameEventHandler, baritone.api.event.listener.IEventBus.onPlayerUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static baritone.BaritoneEventBridge[] $values() {
        // Байткод инструкций: 7
        // Доступ к полям: baritone.BaritoneEventBridge.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onPreLoadWorld(switch.On arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getPrimaryBaritone, baritone.api.IBaritone.getGameEventHandler, baritone.api.event.events.WorldEvent.<init>, baritone.api.event.listener.IEventBus.onWorldEvent
        // Доступ к полям: switch.aAv.a_, switch.vm.volatile, baritone.api.event.events.type.EventState.PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPreJump(switch.yw arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Class.isInstance, baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getBaritone, baritone.api.event.events.RotationMoveEvent.onRotationMoveHook, baritone.api.IBaritone.getGameEventHandler
        // Доступ к полям: baritone.api.event.events.RotationMoveEvent.INSTANCE, baritone.api.event.events.RotationMoveEvent$Type.MOTION_UPDATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void postHandleMultiBlockChange(switch.Jw arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, switch.Jw.class, baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getAllBaritones и другие...
        // Доступ к полям: baritone.api.Settings.repackOnAnyBlockChange, baritone.api.Settings$Setting.value, switch.Ay.super, switch.aAv.a_, switch.vm.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean onPreSendChatMessage(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: baritone.api.event.events.ChatEvent.<init>, baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getBaritone, baritone.api.IBaritone.getGameEventHandler, baritone.api.event.listener.IEventBus.onSendChatMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void onPostProcessPacket(switch.Ci arg0, switch.SJ arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getAllBaritones, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: switch.SJ.class, switch.Ay.super, switch.aAv.a_, switch.vm.volatile, baritone.api.event.events.type.EventState.POST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int lambda$preUpdateSuggestion$2(com.mojang.brigadier.suggestion.Suggestion arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.suggestion.Suggestion.getText, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void updateRidden() {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getBaritone, baritone.api.IBaritone.getLookBehavior, baritone.behavior.impl.LookBehavior.pig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onRunTick() {
        // Байткод инструкций: 39
        // Вызовы методов: baritone.api.event.events.TickEvent.createNextProvider, baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getAllBaritones, java.util.List.iterator, java.util.Iterator.hasNext
        // Доступ к полям: baritone.api.event.events.TickEvent$Type.IN, baritone.api.event.events.TickEvent$Type.OUT, baritone.api.event.events.type.EventState.PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPlayerUpdateOffsets(switch.aCy arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getBaritone, baritone.api.IBaritone.getGameEventHandler, baritone.api.event.listener.IEventBus.onPlayerUpdateOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPlayerRotationMove(baritone.api.event.events.RotationMoveEvent arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getBaritone, baritone.api.IBaritone.getGameEventHandler, baritone.api.event.listener.IEventBus.onPlayerRotationMove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.mojang.brigadier.suggestion.Suggestion lambda$preUpdateSuggestion$1(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.String.length, com.mojang.brigadier.context.StringRange.between, com.mojang.brigadier.suggestion.Suggestion.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void postHandleChunkData(switch.Pg arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getAllBaritones, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: switch.Ay.super, switch.aAv.a_, switch.vm.volatile, baritone.api.event.events.type.EventState.POST, baritone.api.event.events.ChunkEvent$Type.POPULATE_FULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPreProcessPacket(switch.Ci arg0, switch.SJ arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getAllBaritones, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: switch.SJ.class, switch.Ay.super, switch.aAv.a_, switch.vm.volatile, baritone.api.event.events.type.EventState.PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void postHandleBlockChange(switch.SA arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, switch.SA.volatile, switch.sP.default, com.google.common.collect.ImmutableSet.contains и другие...
        // Доступ к полям: baritone.api.Settings.repackOnAnyBlockChange, baritone.api.Settings$Setting.value, baritone.cache.CachedChunk.BLOCKS_TO_KEEP_TRACK_OF, switch.Ay.super, switch.aAv.a_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPassEvents(switch.Zp arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getPrimaryBaritone, baritone.api.IBaritone.getPathingBehavior, baritone.api.behavior.IPathingBehavior.isPathing
        // Доступ к полям: switch.aAv.a_, switch.vm.volatile, switch.Zp.passEvents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static baritone.BaritoneEventBridge valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onPreDispatchPacket(switch.Ci arg0, switch.SJ arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getAllBaritones, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: switch.SJ.class, switch.Ay.super, switch.aAv.a_, switch.vm.volatile, baritone.api.event.events.type.EventState.PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static baritone.BaritoneEventBridge[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lbaritone.BaritoneEventBridge;.clone
        // Доступ к полям: baritone.BaritoneEventBridge.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onStartHand(switch.finally arg0, float arg1, switch.adn arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getAllBaritones, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private BaritoneEventBridge(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onOpenContainer(switch.aCQ arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getBaritone, baritone.api.IBaritone.getGameEventHandler, baritone.api.event.listener.IEventBus.onOpenContainer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
