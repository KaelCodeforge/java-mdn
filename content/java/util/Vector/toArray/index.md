---
title: toArray()
compat: java.util.Vector#toArray
generated: true
---

# toArray()

`Vector` 的 `toArray` 是实例方法，不接收参数，返回 `Object[]`，共 2 个重载。

```java
public Object[] toArray()
public T[] toArray(T[] array)
```

> 规范原文：Returns an array containing all of the elements in this Vector in the correct order

> 其余重载：Returns an array containing all of the elements in this Vector in the correct order; the runtime type of the returned array is that of the specified array. If the Vector fits in the specified array, it is returned therein. Otherwise, a new array is allocated with the runtime type of the specified ar…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>array</code></dt>
<dd>the array into which the elements of the Vector are to be stored, if it is big enough; oth…</dd>
</dl>

## 返回值

an array containing the elements of the Vector

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the runtime type of a is not a supertype of the runtime type of eve… | `ArrayStoreException` |
| if the given array is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#toArray, java.util.Vector#toArray-T}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员