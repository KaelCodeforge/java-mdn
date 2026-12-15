---
title: toArray()
compat: java.util.List#toArray
generated: true
---

# toArray()

转成数组，按顺序排

`List` 的 `toArray` 是实例方法，不接收参数，返回 `Object[]`，共 2 个重载。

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

{{Compat java.util.List#toArray, java.util.List#toArray-T}}

## 参见

- {{Jref java.util.List#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.List#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`List`](../index.md) —— 这个类型的全部成员