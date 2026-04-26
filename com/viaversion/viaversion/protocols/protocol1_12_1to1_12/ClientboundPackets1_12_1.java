package com.viaversion.viaversion.protocols.protocol1_12_1to1_12;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_12_1to1_12/ClientboundPackets1_12_1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ClientboundPackets1_12_1 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SPAWN_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SPAWN_EXPERIENCE_ORB;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SPAWN_GLOBAL_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SPAWN_MOB;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SPAWN_PAINTING;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SPAWN_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ENTITY_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 STATISTICS;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 BLOCK_BREAK_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 BLOCK_ENTITY_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 BLOCK_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 BOSSBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SERVER_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 MULTI_BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 WINDOW_CONFIRMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 OPEN_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 WINDOW_ITEMS;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 WINDOW_PROPERTY;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SET_SLOT;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 COOLDOWN;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 NAMED_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 DISCONNECT;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ENTITY_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 EXPLOSION;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 UNLOAD_CHUNK;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 GAME_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 CHUNK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SPAWN_PARTICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 JOIN_GAME;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 MAP_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ENTITY_MOVEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ENTITY_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ENTITY_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ENTITY_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 OPEN_SIGN_EDITOR;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 CRAFT_RECIPE_RESPONSE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 COMBAT_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 PLAYER_INFO;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 USE_BED;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 UNLOCK_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 DESTROY_ENTITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 REMOVE_ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 RESOURCE_PACK;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 RESPAWN;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ENTITY_HEAD_LOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SELECT_ADVANCEMENTS_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 WORLD_BORDER;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 CAMERA;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 DISPLAY_SCOREBOARD;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ENTITY_METADATA;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ATTACH_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ENTITY_VELOCITY;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ENTITY_EQUIPMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SET_EXPERIENCE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 UPDATE_HEALTH;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SCOREBOARD_OBJECTIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SET_PASSENGERS;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 TEAMS;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 UPDATE_SCORE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SPAWN_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 TIME_UPDATE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 TITLE;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 TAB_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 COLLECT_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ENTITY_TELEPORT;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ADVANCEMENTS;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ENTITY_PROPERTIES;
    public static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 ENTITY_EFFECT;
    private static final com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClientboundPackets1_12_1(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ClientboundPackets1_12_1.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
