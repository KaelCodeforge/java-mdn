---
title: setDefaultAssertionStatus()
compat: java.lang.ClassLoader#setDefaultAssertionStatus
generated: true
---

# setDefaultAssertionStatus()

`ClassLoader` 的 `setDefaultAssertionStatus` 是实例方法，接收 1 个参数。

```java
public void setDefaultAssertionStatus(boolean enabled)
```

> 规范原文：Sets the default assertion status for this class loader. This setting determines whether classes loaded by this class loader and initialized in the future will have assertions enabled or disabled by default. This setting may be overridden on a per-package or per-class basis by invoking boolean) or boolean)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>enabled</code></dt>
<dd>true if classes loaded by this class loader will henceforth have assertions enabled by def…</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#setDefaultAssertionStatus}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员