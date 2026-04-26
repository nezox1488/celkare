package com.viaversion.viaversion.libs.kyori.adventure.bossbar;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/bossbar/BossBar.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface BossBar implements com.viaversion.viaversion.libs.kyori.examination.Examinable {

    // ========== ПОЛЯ ==========
    public static final float MIN_PROGRESS = 0.0;
    public static final float MAX_PROGRESS = 1.0;
    public static final float MIN_PERCENT = 0.0;
    public static final float MAX_PERCENT = 1.0;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar bossBar(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0, float arg1, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Color arg2, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Overlay arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.checkProgress, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar.bossBar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar bossBar(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, float arg1, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Color arg2, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Overlay arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.checkProgress, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar bossBar(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0, float arg1, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Color arg2, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Overlay arg3, java.util.Set arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.checkProgress, com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar.bossBar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar bossBar(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0, float arg1, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Color arg2, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Overlay arg3, java.util.Set arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.checkProgress, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBarImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component name();

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar name(com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.ComponentLike.asComponent, com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar name(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0);

    public abstract float progress();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar progress(float arg0);

    public float percent() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar.progress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar percent(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar.progress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Color color();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar color(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Color arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Overlay overlay();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar overlay(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Overlay arg0);

    public abstract java.util.Set flags();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar flags(java.util.Set arg0);

    public abstract boolean hasFlag(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Flag arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar addFlag(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Flag arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar removeFlag(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Flag arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar addFlags(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Flag[] arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar removeFlags(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Flag[] arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar addFlags(java.lang.Iterable arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar removeFlags(java.lang.Iterable arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar addListener(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar removeListener(com.viaversion.viaversion.libs.kyori.adventure.bossbar.BossBar$Listener arg0);

}
