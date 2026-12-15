---
title: sorted()
compat: java.util.stream.Stream#sorted
generated: true
---

# sorted()

排序：不传比较器按自然顺序，传了就按比较器

`Stream` 的 `sorted` 是实例方法，不接收参数，返回 `Stream<T>`，共 2 个重载。

```java
public abstract Stream<T> sorted()
public abstract Stream<T> sorted(java.util.Comparator<? super T> comparator)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>comparator</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `Stream<T>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Stream#sorted, java.util.stream.Stream#sorted-Comparator}}

## 参见

- {{Jref java.util.stream.Stream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Stream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`Stream`](../index.md) —— 这个类型的全部成员