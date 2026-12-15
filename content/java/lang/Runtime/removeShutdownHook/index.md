---
title: removeShutdownHook()
compat: java.lang.Runtime#removeShutdownHook
generated: true
---

# removeShutdownHook()

`Runtime` 的 `removeShutdownHook` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean removeShutdownHook(Thread hook)
```

> 规范原文：De-registers a previously-registered virtual-machine shutdown hook

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>hook</code></dt>
<dd>the hook to remove</dd>
</dl>

## 返回值

true if the specified hook had previously been registered and was successfully de-registered, false otherwise

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If the virtual machine is already in the process of shutting down | `IllegalStateException` |
| If a security manager is present and it denies RuntimePermission("shut… | `SecurityException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Runtime#removeShutdownHook}}

## 参见

- {{Jref java.lang.Runtime#addShutdownHook}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Runtime#availableProcessors}} —— 同类的方法，放在一起看更清楚
- [`Runtime`](../index.md) —— 这个类型的全部成员