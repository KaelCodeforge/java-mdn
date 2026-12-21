---
title: inheritedChannel()
compat: java.lang.System#inheritedChannel
---

# inheritedChannel()

```java
public static Channel inheritedChannel() throws IOException
```

## 描述

`System` 的 **`inheritedChannel()`** 返回从创建当前 Java 虚拟机的实体那里继承来的通道。它返回的通道是通过调用系统级默认 `java.nio.channels.spi.SelectorProvider` 对象的 `inheritedChannel` 方法获得的。除了 `SelectorProvider.inheritedChannel` 中描述的网络通道之外，这个方法将来也可能返回其他种类的通道。

## 返回值

返回继承的通道 `java.nio.channels.Channel`；如果没有继承的通道，返回 `null`。普通方式启动的虚拟机通常没有继承通道。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 发生 I/O 错误 | `IOException` |
| 存在安全管理器，且它不允许访问该通道 | `SecurityException` |

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#inheritedChannel-basic -->
```java
Channel channel = System.inheritedChannel();
System.out.println("inheritedChannel() 返回 -> " + channel);
// => inheritedChannel() 返回 -> null
System.out.println("没有继承通道时结果为 null -> " + (channel == null));
// => 没有继承通道时结果为 null -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#inheritedChannel}}

## 参见

- {{Jref java.lang.System#console}}：当前虚拟机关联的控制台
- {{Jref java.lang.System#in}}：标准输入流
- [`System`](../index.md)：这个类型的全部成员
