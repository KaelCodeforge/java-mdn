---
title: addAll()
compat: java.util.List#addAll
generated: true
---

# addAll()

把另一个集合整体追加到末尾，或插到指定下标

`List` 的 `addAll` 是实例方法，接收 1 个参数，返回 `boolean`，共 2 个重载。

```java
public abstract boolean addAll(java.util.Collection<? extends E> collection)
public abstract boolean addAll(int index, java.util.Collection<? extends E> collection)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>collection</code></dt>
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

{{Compat java.util.List#addAll-Collection, java.util.List#addAll-int-Collection}}

## 参见

- {{Jref java.util.List#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.List#clear}} —— 同类的方法，放在一起看更清楚
- [`List`](../index.md) —— 这个类型的全部成员