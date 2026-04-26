package com.mojang.authlib.yggdrasil;

// Декомпилировано с демаппингом из: com/mojang/authlib/yggdrasil/YggdrasilUserApiService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class YggdrasilUserApiService extends com.mojang.authlib.yggdrasil.YggdrasilSocialInteractionsService implements com.mojang.authlib.minecraft.UserApiService {

    // ========== МЕТОДЫ ==========

    public YggdrasilUserApiService(java.lang.String arg0, java.net.Proxy arg1, com.mojang.authlib.Environment arg2) throws com.mojang.authlib.exceptions.AuthenticationException {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilSocialInteractionsService.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.authlib.minecraft.UserApiService$UserProperties properties() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilUserApiService.OFFLINE_PROPERTIES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void refreshBlockList() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.authlib.minecraft.TelemetrySession newTelemetrySession(java.util.concurrent.Executor arg0) {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.authlib.minecraft.TelemetrySession.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void reportAbuse(com.mojang.authlib.yggdrasil.request.AbuseReportRequest arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean canSendReports() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.mojang.authlib.minecraft.report.AbuseReportLimits getAbuseReportLimits() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.authlib.minecraft.report.AbuseReportLimits.DEFAULTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
