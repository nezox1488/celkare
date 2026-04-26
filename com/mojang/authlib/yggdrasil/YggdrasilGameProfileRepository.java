package com.mojang.authlib.yggdrasil;

// Декомпилировано с демаппингом из: com/mojang/authlib/yggdrasil/YggdrasilGameProfileRepository.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class YggdrasilGameProfileRepository implements com.mojang.authlib.GameProfileRepository {

    // ========== ПОЛЯ ==========
    private static final int ENTRIES_PER_PAGE = 100;
    private static final int DELAY_BETWEEN_PAGES = 100;
    private static final int DELAY_BETWEEN_FAILURES = 750;
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService authenticationService;
    private final java.lang.String searchPageUrl;
    static final boolean debug;

    // ========== МЕТОДЫ ==========

    public YggdrasilGameProfileRepository(com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.<init>
        // Доступ к полям: by.ely.authlib.ElyEnvironment.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public YggdrasilGameProfileRepository(com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService arg0, com.mojang.authlib.Environment arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "/profiles"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, com.mojang.authlib.Environment.getAccountsHost, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.authenticationService, com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.searchPageUrl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void findProfilesByNames(java.lang.String[] arg0, com.mojang.authlib.Agent arg1, com.mojang.authlib.ProfileLookupCallback arg2) {
        // Байткод инструкций: 88
        // Строковые константы: "Looking up profiles: {}", "Requesing: {}, names: {}, atte..."
        // Числовые константы: 750, 100
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.debug, com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.toLowercaseArray, com.google.common.collect.Iterables.partition, java.lang.Iterable.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.debug, com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.searchPageUrl, com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.authenticationService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lookupSuccessCallback(java.util.List arg0, com.mojang.authlib.yggdrasil.response.ProfileSearchResultsResponse arg1, com.mojang.authlib.ProfileLookupCallback arg2) {
        // Байткод инструкций: 79
        // Строковые константы: "Profiles looked up: {}", "Couldn't find profiles for nam..."
        // Вызовы методов: com.mojang.authlib.yggdrasil.response.ProfileSearchResultsResponse.getProfiles, java.util.Arrays.asList, com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.debug, java.util.HashSet.<init>, com.mojang.authlib.ProfileLookupCallback.onProfileLookupSucceeded и другие...
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lookupFailCallback(java.util.List arg0, com.mojang.authlib.ProfileLookupCallback arg1, java.lang.Exception arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "Couldn't look up profiles due ..."
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.error, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.ofUnknown
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void debug(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.Logger.info
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.debug, com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void error(java.lang.String arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.Logger.error
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void sleep(long arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "Interrupted"
        // Вызовы методов: java.lang.Thread.sleep, com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.error, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.List toLowercaseArray(java.lang.String[] arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.ArrayList.<init>, com.mojang.authlib.yggdrasil.YggdrasilGameProfileRepository.toLowercase, java.util.ArrayList.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String toLowercase(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.toLowerCase
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.authlib.GameProfile ofUnknown(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.authlib.GameProfile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
