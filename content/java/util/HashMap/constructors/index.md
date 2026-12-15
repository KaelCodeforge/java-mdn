---
title: HashMap(...)
compat: java.util.HashMap#constructors
generated: true
---

# HashMap(...)

`HashMap` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public HashMap()
public HashMap(java.util.Map<? extends K, ? extends V> map)
public HashMap(int initialCapacity)
public HashMap(int initialCapacity, float loadFactor)
```

> 规范原文：Constructs an empty HashMap with the default initial capacity (16) and the default load factor (0.75)

> 其余重载：Constructs an empty HashMap with the specified initial capacity and load factor

> 其余重载：Constructs an empty HashMap with the specified initial capacity and the default load factor (0.75)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>map</code></dt>
<dd>the initial capacity</dd>
<dt><code>initialCapacity</code></dt>
<dd>the initial capacity</dd>
<dt><code>loadFactor</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the initial capacity is negative or the load factor is nonpositive | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.HashMap#HashMap, java.util.HashMap#HashMap-MapextendsK-extendsV, java.util.HashMap#HashMap-int, java.util.HashMap#HashMap-int-float}}

## 参见

- {{Jref java.util.HashMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.HashMap#clone}} —— 同类的方法，放在一起看更清楚
- [`HashMap`](../index.md) —— 这个类型的全部成员