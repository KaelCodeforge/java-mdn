---
title: childValue()
compat: java.lang.InheritableThreadLocal#childValue
generated: true
---

# childValue()

`InheritableThreadLocal` 的 `childValue` 是实例方法，接收 1 个参数，返回 `T`。

```java
protected T childValue(T value)
```

> 规范原文：This class extends ThreadLocal to provide inheritance of values from parent thread to child thread: when a child thread is created, the child receives initial values for all inheritable thread-local variables for which the parent has values. Normally the child's values will be identical to the parent's; however, the child's value can be made an arbitrary function of the parent's by overriding the…

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `T`。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.InheritableThreadLocal#childValue}}

## 参见

- {{Jref java.lang.InheritableThreadLocal#InheritableThreadLocal}} —— 同类的构造器，放在一起看更清楚
- [`InheritableThreadLocal`](../index.md) —— 这个类型的全部成员