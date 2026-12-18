---
title: map()
compat: java.util.stream.LongStream#map
---

# map()

```java
public abstract LongStream map(java.util.function.LongUnaryOperator mapper)
```

## 描述

`map` 返回一个新的流，其元素是把给定函数 `mapper` 逐个应用到当前流元素上得到的结果。这是一个中间操作：调用时不会立即执行，遇到终结操作时才会沿流水线消费元素。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>无干扰、无状态的一元函数（<code>LongUnaryOperator</code>），接收一个 <code>long</code> 元素并返回映射后的 <code>long</code> 值。</dd>
</dl>

## 返回值

返回一个新的 `LongStream`，元素个数和顺序与原流一致，元素类型仍是 `long`。原流不会被修改。若映射结果不是 `long`，用 `mapToInt`、`mapToDouble` 或 `mapToObj`。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#map-basic -->
```java
System.out.println("平方: " + Arrays.toString(LongStream.of(1, 2, 3, 4).map(x -> x * x).toArray()));
// => 平方: [1, 4, 9, 16]
System.out.println("取绝对值: " + Arrays.toString(LongStream.of(-3, 4, -5).map(Math::abs).toArray()));
// => 取绝对值: [3, 4, 5]
System.out.println("空流: " + Arrays.toString(LongStream.empty().map(x -> x + 1).toArray()));
// => 空流: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#map}}

## 参见

- {{Jref java.util.stream.LongStream#mapToInt}}、{{Jref java.util.stream.LongStream#mapToDouble}} 与 {{Jref java.util.stream.LongStream#mapToObj}}：把元素映射成其它类型
- {{Jref java.util.stream.LongStream#flatMap}}：把每个元素展开成多个元素
- {{Jref java.util.stream.LongStream#filter}}：只保留满足条件的元素
- [`LongStream`](../index.md) —— 这个类型的全部成员
