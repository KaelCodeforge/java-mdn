---
title: peek()
compat: java.util.stream.Stream#peek
generated: true
---

# peek()

顺手看一眼每个元素，调试用，正式代码别靠它产生副作用

`Stream` 的 `peek` 是实例方法，接收 1 个参数，返回 `Stream<T>`。

```java
public abstract Stream<T> peek(java.util.function.Consumer<? super T> action)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>action</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `Stream<T>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Stream#peek}}

## 参见

- {{Jref java.util.stream.Stream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Stream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`Stream`](../index.md) —— 这个类型的全部成员