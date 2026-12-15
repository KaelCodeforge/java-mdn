---
title: forEachOrdered()
compat: java.util.stream.Stream#forEachOrdered
generated: true
---

# forEachOrdered()

按遇到顺序执行动作，并行也保序，代价是慢

`Stream` 的 `forEachOrdered` 是实例方法，接收 1 个参数。

```java
public abstract void forEachOrdered(java.util.function.Consumer<? super T> action)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>action</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.Stream#forEachOrdered}}

## 参见

- {{Jref java.util.stream.Stream#allMatch}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.Stream#anyMatch}} —— 同类的方法，放在一起看更清楚
- [`Stream`](../index.md) —— 这个类型的全部成员