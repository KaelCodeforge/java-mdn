---
title: inheritedChannel()
compat: java.lang.System#inheritedChannel
generated: true
---

# inheritedChannel()

`System` 的 `inheritedChannel` 是静态方法，不接收参数，返回 `Channel`。

```java
public static Channel inheritedChannel()
```

> 规范原文：Returns the channel inherited from the entity that created this Java virtual machine. This method returns the channel obtained by invoking the java.nio.channels.spi.SelectorProvider#inheritedChannel inheritedChannel method of the system-wide default java.nio.channels.spi.SelectorProvider object. In addition to the network-oriented channels described in java.nio.channels.spi.SelectorProvider#inheri…

## 返回值

The inherited channel, if any, otherwise null

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If an I/O error occurs | `IOException` |
| If a security manager is present and it does not permit access to the… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.System#inheritedChannel}}

## 参见

- {{Jref java.lang.System#arraycopy}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.System#clearProperty}} —— 同类的方法，放在一起看更清楚
- [`System`](../index.md) —— 这个类型的全部成员