package com.viaversion.viaversion.protocols.protocol1_17to1_16_4;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_17to1_16_4/ClientboundPackets1_17.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ClientboundPackets1_17 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 SPAWN_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 SPAWN_EXPERIENCE_ORB;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 SPAWN_MOB;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 SPAWN_PAINTING;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 SPAWN_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ADD_VIBRATION_SIGNAL;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ENTITY_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 STATISTICS;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ACKNOWLEDGE_PLAYER_DIGGING;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 BLOCK_BREAK_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 BLOCK_ENTITY_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 BLOCK_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 BOSSBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 SERVER_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 CLEAR_TITLES;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 DECLARE_COMMANDS;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 WINDOW_ITEMS;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 WINDOW_PROPERTY;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 SET_SLOT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 COOLDOWN;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 NAMED_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 DISCONNECT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ENTITY_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 EXPLOSION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 UNLOAD_CHUNK;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 GAME_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 OPEN_HORSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 WORLD_BORDER_INIT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 CHUNK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 SPAWN_PARTICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 UPDATE_LIGHT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 JOIN_GAME;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 MAP_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 TRADE_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ENTITY_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ENTITY_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ENTITY_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 OPEN_BOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 OPEN_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 OPEN_SIGN_EDITOR;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 PING;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 CRAFT_RECIPE_RESPONSE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 COMBAT_END;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 COMBAT_ENTER;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 COMBAT_KILL;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 PLAYER_INFO;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 FACE_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 UNLOCK_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 REMOVE_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 REMOVE_ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 RESOURCE_PACK;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 RESPAWN;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ENTITY_HEAD_LOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 MULTI_BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 SELECT_ADVANCEMENTS_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ACTIONBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 WORLD_BORDER_CENTER;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 WORLD_BORDER_LERP_SIZE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 WORLD_BORDER_SIZE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 WORLD_BORDER_WARNING_DELAY;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 WORLD_BORDER_WARNING_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 CAMERA;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 UPDATE_VIEW_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 UPDATE_VIEW_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 SPAWN_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 DISPLAY_SCOREBOARD;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ENTITY_METADATA;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ATTACH_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ENTITY_VELOCITY;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ENTITY_EQUIPMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 SET_EXPERIENCE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 UPDATE_HEALTH;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 SCOREBOARD_OBJECTIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 SET_PASSENGERS;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 TEAMS;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 UPDATE_SCORE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 TITLE_SUBTITLE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 TIME_UPDATE;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 TITLE_TEXT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 TITLE_TIMES;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ENTITY_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 STOP_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 TAB_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 NBT_QUERY;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 COLLECT_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ENTITY_TELEPORT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ADVANCEMENTS;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ENTITY_PROPERTIES;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 DECLARE_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 TAGS;
    private static final com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClientboundPackets1_17(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.ClientboundPackets1_17.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
