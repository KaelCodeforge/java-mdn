---
title: EnumMap(...)
compat: java.util.EnumMap#constructors
generated: true
---

# EnumMap(...)

`EnumMap` 的构造器重载组，共 3 个重载，参数形状见下面的签名块。

```java
public EnumMap(Class<K> keyType)
public EnumMap(java.util.EnumMap<K, ? extends V> map)
public EnumMap(java.util.Map<K, ? extends V> map)
```

> 规范原文：Creates an empty enum map with the specified key type

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>keyType</code></dt>
<dd>the class object of the key type for this enum map</dd>
<dt><code>map</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if keyType is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.EnumMap#EnumMap-Class, java.util.EnumMap#EnumMap-EnumMapK-extendsV, java.util.EnumMap#EnumMap-MapK-extendsV}}

## 参见

- {{Jref java.util.EnumMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.EnumMap#clone}} —— 同类的方法，放在一起看更清楚
- [`EnumMap`](../index.md) —— 这个类型的全部成员