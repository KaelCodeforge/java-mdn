---
title: setClassAssertionStatus()
compat: java.lang.ClassLoader#setClassAssertionStatus
generated: true
---

# setClassAssertionStatus()

`ClassLoader` 的 `setClassAssertionStatus` 是实例方法，接收 2 个参数。

```java
public void setClassAssertionStatus(String className, boolean enabled)
```

> 规范原文：Sets the desired assertion status for the named top-level class in this class loader and any nested classes contained therein. This setting takes precedence over the class loader's default assertion status, and over any applicable per-package default. This method has no effect if the named class has already been initialized. (Once a class is initialized, its assertion status cannot change.) If the…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>className</code></dt>
<dd>The fully qualified class name of the top-level class whose assertion status is to be set</dd>
<dt><code>enabled</code></dt>
<dd>true if the named class is to have assertions enabled when (and if) it is initialized, fal…</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ClassLoader#setClassAssertionStatus}}

## 参见

- {{Jref java.lang.ClassLoader#clearAssertionStatus}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain}} —— 同类的方法，放在一起看更清楚
- [`ClassLoader`](../index.md) —— 这个类型的全部成员