package com.mojang.authlib.minecraft.report;

// Декомпилировано с демаппингом из: com/mojang/authlib/minecraft/report/ReportChatMessage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ReportChatMessage {

    // ========== ПОЛЯ ==========
    public com.mojang.authlib.minecraft.report.ReportChatMessageHeader header;
    public com.mojang.authlib.minecraft.report.ReportChatMessageBody body;
    public java.lang.String overriddenMessage;
    public boolean messageReported;
    public int index;
    public java.util.UUID profileId;
    public java.util.UUID sessionId;
    public java.time.Instant timestamp;
    public long salt;
    public java.util.List lastSeen;
    public java.lang.String message;
    public java.nio.ByteBuffer signature;

    // ========== МЕТОДЫ ==========

    public ReportChatMessage(com.mojang.authlib.minecraft.report.ReportChatMessageHeader arg0, com.mojang.authlib.minecraft.report.ReportChatMessageBody arg1, java.lang.String arg2, boolean arg3) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.<init>, java.util.UUID.<init>
        // Доступ к полям: com.mojang.authlib.minecraft.report.ReportChatMessage.header, com.mojang.authlib.minecraft.report.ReportChatMessage.body, com.mojang.authlib.minecraft.report.ReportChatMessage.overriddenMessage, com.mojang.authlib.minecraft.report.ReportChatMessage.messageReported, com.mojang.authlib.minecraft.report.ReportChatMessageHeader.profileId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReportChatMessage(int arg0, java.util.UUID arg1, java.util.UUID arg2, java.time.Instant arg3, long arg4, java.util.List arg5, java.lang.String arg6, java.nio.ByteBuffer arg7, boolean arg8) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.Object.<init>, java.nio.ByteBuffer.allocate, com.mojang.authlib.minecraft.report.ReportChatMessageHeader.<init>, com.mojang.authlib.minecraft.report.ReportChatMessageContent.<init>, com.mojang.authlib.minecraft.report.ReportChatMessageBody.<init> и другие...
        // Доступ к полям: com.mojang.authlib.minecraft.report.ReportChatMessage.header, com.mojang.authlib.minecraft.report.ReportChatMessage.body, com.mojang.authlib.minecraft.report.ReportChatMessage.overriddenMessage, com.mojang.authlib.minecraft.report.ReportChatMessage.messageReported, com.mojang.authlib.minecraft.report.ReportChatMessage.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
