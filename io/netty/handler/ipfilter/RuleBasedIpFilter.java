package io.netty.handler.ipfilter;

// Декомпилировано с демаппингом из: io/netty/handler/ipfilter/RuleBasedIpFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class RuleBasedIpFilter extends io.netty.handler.ipfilter.AbstractRemoteAddressFilter {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ipfilter.IpFilterRule[] rules;

    // ========== МЕТОДЫ ==========

    public RuleBasedIpFilter(io.netty.handler.ipfilter.IpFilterRule[] arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "rules"
        // Вызовы методов: io.netty.handler.ipfilter.AbstractRemoteAddressFilter.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.ipfilter.RuleBasedIpFilter.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean accept(io.netty.channel.ChannelHandlerContext arg0, java.net.InetSocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 40
        // Вызовы методов: io.netty.handler.ipfilter.IpFilterRule.matches, io.netty.handler.ipfilter.IpFilterRule.ruleType
        // Доступ к полям: io.netty.handler.ipfilter.RuleBasedIpFilter.rules, io.netty.handler.ipfilter.IpFilterRuleType.ACCEPT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean accept(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ipfilter.RuleBasedIpFilter.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
