---
title: andThen()
compat: java.util.function.Function#andThen
generated: true
---

# andThen()

先算自己，再把结果喂给下一个函数

`Function` 的 `andThen` 是实例方法，接收 1 个参数，返回 `Function<T, V>`。

```java
public Function<T, V> andThen(java.util.function.Function<? super R, ? extends V> after)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>after</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `Function<T, V>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.function.Function#andThen}}

## 参见

- {{Jref java.util.function.Function#apply}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.function.Function#compose}} —— 同类的方法，放在一起看更清楚
- [`Function`](../index.md) —— 这个类型的全部成员