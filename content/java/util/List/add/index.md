---
title: add()
compat: java.util.List#add
generated: true
---

# add()

追加到末尾，或插到指定下标、把后面的元素往后挤

`List` 的 `add` 是实例方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public abstract boolean add(E element)
public abstract void add(int index, E element)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>element</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>index</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.List#add-T, java.util.List#add-int-T}}

## 参见

- {{Jref java.util.List#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.List#clear}} —— 同类的方法，放在一起看更清楚
- [`List`](../index.md) —— 这个类型的全部成员