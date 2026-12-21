---
title: mapToInt()
compat: java.util.stream.LongStream#mapToInt
---

# mapToInt()

```java
public abstract IntStream mapToInt(java.util.function.LongToIntFunction mapper)
```

## 描述

`mapToInt` 返回一个 `IntStream`，其元素是把给定函数 `mapper` 应用到当前流每个 `long` 元素后的结果。这是一个中间操作。

映射函数把 `long` 收窄为 `int` 时会按 Java 的窄化转换截断高位，不会自动做范围检查；需要检测溢出请在函数里自行判断。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>无干扰、无状态的函数（<code>LongToIntFunction</code>），接收一个 <code>long</code> 元素并返回映射后的 <code>int</code> 值。</dd>
</dl>

## 返回值

返回一个新的 `IntStream`，元素个数和顺序与原流一致。原流不会被修改。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#mapToInt-basic -->
```java
System.out.println("强转成 int: " + Arrays.toString(LongStream.of(1, 2, 3).mapToInt(x -> (int) x).toArray()));
// => 强转成 int: [1, 2, 3]
System.out.println("截断高位: " + Arrays.toString(LongStream.of(0x1_0000_0001L).mapToInt(x -> (int) x).toArray()));
// => 截断高位: [1]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#mapToInt}}

## 参见

- {{Jref java.util.stream.LongStream#map}}：保持 <code>long</code> 类型的映射
- {{Jref java.util.stream.LongStream#mapToObj}}：映射成对象类型的流
- [`LongStream`](../index.md) —— 这个类型的全部成员
