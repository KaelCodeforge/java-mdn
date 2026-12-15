---
title: higherEntry()
compat: java.util.TreeMap#higherEntry
generated: true
---

# higherEntry()

`TreeMap` 的 `higherEntry` 是实例方法，接收 1 个参数，返回 `Map.Entry<K, V>`。

```java
public Map.Entry<K, V> higherEntry(K key)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `Map.Entry<K, V>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `ClassCastException` |
| if the specified key is null and this map uses natural ordering, or it… | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TreeMap#higherEntry}}

## 参见

- {{Jref java.util.TreeMap#ceilingEntry}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TreeMap#ceilingKey}} —— 同类的方法，放在一起看更清楚
- [`TreeMap`](../index.md) —— 这个类型的全部成员