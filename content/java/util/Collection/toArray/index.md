---
title: toArray()
compat: java.util.Collection#toArray
generated: true
---

# toArray()

转成数组，传不传目标数组决定返回的是 Object[] 还是具体类型

`Collection` 的 `toArray` 是实例方法，不接收参数，返回 `Object[]`，共 2 个重载。

```java
public abstract Object[] toArray()
public abstract T[] toArray(T[] array)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>array</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `Object[]`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collection#toArray, java.util.Collection#toArray-T}}

## 参见

- {{Jref java.util.Collection#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collection#addAll}} —— 同类的方法，放在一起看更清楚
- [`Collection`](../index.md) —— 这个类型的全部成员