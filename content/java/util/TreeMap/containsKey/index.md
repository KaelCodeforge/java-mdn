---
title: containsKey()
compat: java.util.TreeMap#containsKey
generated: true
---

# containsKey()

`TreeMap` 的 `containsKey` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean containsKey(Object key)
```

> 规范原文：Returns true if this map contains a mapping for the specified key

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>key</code></dt>
<dd>key whose presence in this map is to be tested</dd>
</dl>

## 返回值

true if this map contains a mapping for the specified key

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified key cannot be compared with the keys currently in the… | `ClassCastException` |
| if the specified key is null and this map uses natural ordering, or it… | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TreeMap#containsKey}}

## 参见

- {{Jref java.util.TreeMap#ceilingEntry}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TreeMap#ceilingKey}} —— 同类的方法，放在一起看更清楚
- [`TreeMap`](../index.md) —— 这个类型的全部成员