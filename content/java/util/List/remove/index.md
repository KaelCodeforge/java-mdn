---
title: remove()
compat: java.util.List#remove
generated: true
---

# remove()

按元素删第一个匹配的，或按下标删并返回被删的元素

`List` 的 `remove` 是实例方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public abstract boolean remove(Object obj)
public abstract E remove(int index)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>obj</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>index</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `boolean`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.List#remove-Object, java.util.List#remove-int}}

## 参见

- {{Jref java.util.List#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.List#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`List`](../index.md) —— 这个类型的全部成员