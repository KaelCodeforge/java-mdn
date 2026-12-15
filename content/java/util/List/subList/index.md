---
title: subList()
compat: java.util.List#subList
generated: true
---

# subList()

取一段的视图，改视图就是改原列表

`List` 的 `subList` 是实例方法，接收 2 个参数，返回 `List<E>`。

```java
public abstract List<E> subList(int fromIndex, int toIndex)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>fromIndex</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>toIndex</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `List<E>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.List#subList}}

## 参见

- {{Jref java.util.List#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.List#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`List`](../index.md) —— 这个类型的全部成员