package com.mojang.authlib.yggdrasil;

// Декомпилировано с демаппингом из: com/mojang/authlib/yggdrasil/YggdrassilTelemetrySession.class
// Версия Java: 61
// Обфусцированные имена заменены на читаемые

public class YggdrassilTelemetrySession implements com.mojang.authlib.minecraft.TelemetrySession {

    // ========== ПОЛЯ ==========
    private static final org.slf4j.Logger LOGGER;
    private static final java.lang.String SOURCE = "minecraft.java";
    private final com.mojang.authlib.minecraft.client.MinecraftClient minecraftClient;
    private final java.net.URL routeEvents;
    private final java.util.concurrent.Executor ioExecutor;

    // ========== МЕТОДЫ ==========

    YggdrassilTelemetrySession(com.mojang.authlib.minecraft.client.MinecraftClient arg0, com.mojang.authlib.Environment arg1, java.util.concurrent.Executor arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, com.mojang.authlib.Environment.getServicesHost, com.mojang.authlib.HttpAuthenticationService.constantURL
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrassilTelemetrySession.minecraftClient, com.mojang.authlib.yggdrasil.YggdrassilTelemetrySession.routeEvents, com.mojang.authlib.yggdrasil.YggdrassilTelemetrySession.ioExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEnabled() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.mojang.authlib.minecraft.TelemetryEvent createNewEvent(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrassilTelemetryEvent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void sendEvent(java.lang.String arg0, com.google.gson.JsonObject arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "minecraft.java"
        // Вызовы методов: java.time.Instant.now, com.mojang.authlib.yggdrasil.request.TelemetryEventsRequest$Event.<init>, java.util.concurrent.Executor.execute
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrassilTelemetrySession.ioExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$sendEvent$0(com.mojang.authlib.yggdrasil.request.TelemetryEventsRequest$Event arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Failed to send telemetry event..."
        // Вызовы методов: com.google.common.collect.ImmutableList.of, com.mojang.authlib.yggdrasil.request.TelemetryEventsRequest.<init>, com.mojang.authlib.minecraft.client.MinecraftClient.post, org.slf4j.Logger.debug
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrassilTelemetrySession.minecraftClient, com.mojang.authlib.yggdrasil.YggdrassilTelemetrySession.routeEvents, com.mojang.authlib.yggdrasil.YggdrassilTelemetrySession.LOGGER, com.mojang.authlib.yggdrasil.request.TelemetryEventsRequest$Event.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
