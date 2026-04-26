package com.mojang.authlib.exceptions;

// Декомпилировано с демаппингом из: com/mojang/authlib/exceptions/MinecraftClientHttpException.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MinecraftClientHttpException extends com.mojang.authlib.exceptions.MinecraftClientException {

    // ========== ПОЛЯ ==========
    public static final int UNAUTHORIZED = 401;
    public static final int FORBIDDEN = 403;
    private final int status;
    private final com.mojang.authlib.yggdrasil.response.ErrorResponse response;

    // ========== МЕТОДЫ ==========

    public MinecraftClientHttpException(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.authlib.exceptions.MinecraftClientHttpException.getErrorMessage, com.mojang.authlib.exceptions.MinecraftClientException.<init>
        // Доступ к полям: com.mojang.authlib.exceptions.MinecraftClientException$ErrorType.HTTP_ERROR, com.mojang.authlib.exceptions.MinecraftClientHttpException.status, com.mojang.authlib.exceptions.MinecraftClientHttpException.response
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MinecraftClientHttpException(int arg0, com.mojang.authlib.yggdrasil.response.ErrorResponse arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.authlib.exceptions.MinecraftClientHttpException.getErrorMessage, com.mojang.authlib.exceptions.MinecraftClientException.<init>
        // Доступ к полям: com.mojang.authlib.exceptions.MinecraftClientException$ErrorType.HTTP_ERROR, com.mojang.authlib.exceptions.MinecraftClientHttpException.status, com.mojang.authlib.exceptions.MinecraftClientHttpException.response
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getStatus() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.authlib.exceptions.MinecraftClientHttpException.status
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Optional getResponse() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Optional.ofNullable
        // Доступ к полям: com.mojang.authlib.exceptions.MinecraftClientHttpException.response
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 46
        // Строковые константы: ", ", "[", "]" и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.StringJoiner.<init>
        // Доступ к полям: com.mojang.authlib.exceptions.MinecraftClientHttpException.type, com.mojang.authlib.exceptions.MinecraftClientHttpException.status, com.mojang.authlib.exceptions.MinecraftClientHttpException.response
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.authlib.exceptions.AuthenticationException toAuthenticationException() {
        // Байткод инструкций: 48
        // Строковые константы: "InsufficientPrivilegesExceptio..."
        // Вызовы методов: com.mojang.authlib.exceptions.MinecraftClientHttpException.hasError, com.mojang.authlib.exceptions.MinecraftClientHttpException.getMessage, com.mojang.authlib.exceptions.InvalidCredentialsException.<init>, com.mojang.authlib.exceptions.AuthenticationUnavailableException.<init>, com.mojang.authlib.exceptions.AuthenticationException.<init>
        // Доступ к полям: com.mojang.authlib.exceptions.MinecraftClientHttpException.status
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Optional getError() {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.authlib.exceptions.MinecraftClientHttpException.getResponse, java.util.Optional.map, java.util.Optional.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getErrorMessage(int arg0, com.mojang.authlib.yggdrasil.response.ErrorResponse arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "Status: ", "Status: "
        // Вызовы методов: com.mojang.authlib.yggdrasil.response.ErrorResponse.getErrorMessage, org.apache.commons.lang3.StringUtils.isNotEmpty, com.mojang.authlib.yggdrasil.response.ErrorResponse.getError, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean hasError(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.authlib.exceptions.MinecraftClientHttpException.getError, java.util.Optional.filter, java.util.Optional.isPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$hasError$0(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
