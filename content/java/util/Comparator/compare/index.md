---
title: compare()
compat: java.util.Comparator#compare
generated: true
---

# compare()

负数表示 a 排在 b 前，0 表示并列，正数表示 a 排在 b 后

`Comparator` 的 `compare` 是实例方法，接收 2 个参数，返回 `int`。

```java
public abstract int compare(T value, T other)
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

返回 `int`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Comparator#compare}}

## 参见

- {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Comparator#comparingDouble}} —— 同类的方法，放在一起看更清楚
- [`Comparator`](../index.md) —— 这个类型的全部成员