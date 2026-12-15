---
title: merge()
compat: java.util.Map#merge
generated: true
---

# merge()

键有旧值就把新旧合并，没有就直接放进去，计数惯用法

`Map` 的 `merge` 是实例方法，接收 3 个参数，返回 `V`。

```java
public V merge(K key, V value, java.util.function.BiFunction<? super V, ? super V, ? extends V> remappingFunction)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>value</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>remappingFunction</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `V`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Map#merge}}

## 参见

- {{Jref java.util.Map#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Map#compute}} —— 同类的方法，放在一起看更清楚
- [`Map`](../index.md) —— 这个类型的全部成员