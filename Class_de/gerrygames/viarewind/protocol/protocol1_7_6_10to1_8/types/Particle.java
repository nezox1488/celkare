package de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_7_6_10to1_8/types/Particle.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum Particle extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle EXPLOSION_NORMAL;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle EXPLOSION_LARGE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle EXPLOSION_HUGE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle FIREWORKS_SPARK;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle WATER_BUBBLE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle WATER_SPLASH;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle WATER_WAKE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle SUSPENDED;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle SUSPENDED_DEPTH;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle CRIT;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle CRIT_MAGIC;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle SMOKE_NORMAL;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle SMOKE_LARGE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle SPELL;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle SPELL_INSTANT;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle SPELL_MOB;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle SPELL_MOB_AMBIENT;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle SPELL_WITCH;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle DRIP_WATER;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle DRIP_LAVA;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle VILLAGER_ANGRY;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle VILLAGER_HAPPY;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle TOWN_AURA;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle NOTE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle PORTAL;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle ENCHANTMENT_TABLE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle FLAME;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle LAVA;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle FOOTSTEP;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle CLOUD;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle REDSTONE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle SNOWBALL;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle SNOW_SHOVEL;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle SLIME;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle HEART;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle BARRIER;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle ICON_CRACK;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle BLOCK_CRACK;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle BLOCK_DUST;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle WATER_DROP;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle ITEM_TAKE;
    public static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle MOB_APPEARANCE;
    public final java.lang.String name;
    public final int extra;
    private static final java.util.HashMap particleMap;
    private static final de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lde.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle;.clone
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Particle(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Particle(java.lang.String arg0, int arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle.name, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle.extra
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle find(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.HashMap.get
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle.particleMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle find(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle[] $values() {
        // Байткод инструкций: 171
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle.EXPLOSION_NORMAL, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle.EXPLOSION_LARGE, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle.EXPLOSION_HUGE, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle.FIREWORKS_SPARK, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Particle.WATER_BUBBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
