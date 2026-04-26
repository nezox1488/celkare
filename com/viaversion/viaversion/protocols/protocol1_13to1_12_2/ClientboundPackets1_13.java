package com.viaversion.viaversion.protocols.protocol1_13to1_12_2;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/ClientboundPackets1_13.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ClientboundPackets1_13 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SPAWN_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SPAWN_EXPERIENCE_ORB;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SPAWN_GLOBAL_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SPAWN_MOB;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SPAWN_PAINTING;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SPAWN_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ENTITY_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 STATISTICS;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 BLOCK_BREAK_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 BLOCK_ENTITY_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 BLOCK_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 BOSSBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SERVER_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 MULTI_BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 DECLARE_COMMANDS;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 WINDOW_CONFIRMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 OPEN_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 WINDOW_ITEMS;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 WINDOW_PROPERTY;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SET_SLOT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 COOLDOWN;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 NAMED_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 DISCONNECT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ENTITY_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 NBT_QUERY;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 EXPLOSION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 UNLOAD_CHUNK;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 GAME_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 CHUNK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SPAWN_PARTICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 JOIN_GAME;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 MAP_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ENTITY_MOVEMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ENTITY_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ENTITY_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ENTITY_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 OPEN_SIGN_EDITOR;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 CRAFT_RECIPE_RESPONSE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 COMBAT_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 PLAYER_INFO;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 FACE_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 USE_BED;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 UNLOCK_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 DESTROY_ENTITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 REMOVE_ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 RESOURCE_PACK;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 RESPAWN;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ENTITY_HEAD_LOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SELECT_ADVANCEMENTS_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 WORLD_BORDER;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 CAMERA;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 DISPLAY_SCOREBOARD;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ENTITY_METADATA;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ATTACH_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ENTITY_VELOCITY;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ENTITY_EQUIPMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SET_EXPERIENCE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 UPDATE_HEALTH;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SCOREBOARD_OBJECTIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SET_PASSENGERS;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 TEAMS;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 UPDATE_SCORE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SPAWN_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 TIME_UPDATE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 TITLE;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 STOP_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 TAB_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 COLLECT_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ENTITY_TELEPORT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ADVANCEMENTS;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ENTITY_PROPERTIES;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 DECLARE_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 TAGS;
    private static final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClientboundPackets1_13(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ClientboundPackets1_13.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
