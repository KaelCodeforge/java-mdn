---
title: accept()
compat: java.util.function.BiConsumer#accept
generated: true
---

# accept()

用两个参数执行一次，不返回结果

`BiConsumer` 的 `accept` 是实例方法，接收 2 个参数。

```java
public abstract void accept(T value, U other)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>other</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.BiConsumer#accept}}

## 参见

- {{Jref java.util.function.BiConsumer#andThen}} —— 同类的方法，放在一起看更清楚
- [`BiConsumer`](../index.md) —— 这个类型的全部成员