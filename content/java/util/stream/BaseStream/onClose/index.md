---
title: onClose()
compat: java.util.stream.BaseStream#onClose
generated: true
---

# onClose()

注册一个「流关闭时执行」的动作，可串多个

`BaseStream` 的 `onClose` 是实例方法，接收 1 个参数，返回 `S`。

```java
public abstract S onClose(Runnable closeHandler)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>closeHandler</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `S`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.stream.BaseStream#onClose}}

## 参见

- {{Jref java.util.stream.BaseStream#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.stream.BaseStream#isParallel}} —— 同类的方法，放在一起看更清楚
- [`BaseStream`](../index.md) —— 这个类型的全部成员