package io.netty.handler.ipfilter;

// Декомпилировано с демаппингом из: io/netty/handler/ipfilter/IpFilterRule.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface IpFilterRule {

    // ========== МЕТОДЫ ==========

    public abstract boolean matches(java.net.InetSocketAddress arg0);

    public abstract io.netty.handler.ipfilter.IpFilterRuleType ruleType();

}
