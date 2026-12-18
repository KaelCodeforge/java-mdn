---
title: toArray()
compat: java.util.stream.LongStream#toArray
---

# toArray()

```java
public abstract long[] toArray()
```

## 描述

`toArray` 返回一个包含本流全部元素的 `long` 数组。它是终结操作，调用后会消费流。

## 返回值

返回一个新的 `long[]`，元素顺序与本流的遇到顺序一致；空流返回长度为 0 的数组。每次调用都会返回新数组，数组元素是流中元素的副本。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#toArray-basic -->
```java
long[] array = LongStream.of(3, 1, 2).toArray();
System.out.println("内容: " + Arrays.toString(array));
// => 内容: [3, 1, 2]
System.out.println("数组长度: " + array.length);
// => 数组长度: 3
System.out.println("数组类型: " + array.getClass().getName());
// => 数组类型: [J
System.out.println("空流长度: " + LongStream.empty().toArray().length);
// => 空流长度: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#toArray}}

## 参见

- {{Jref java.util.stream.LongStream#iterator}}：用迭代器逐个取出元素
- {{Jref java.util.stream.LongStream#boxed}}：装箱为 <code>Stream&lt;Long&gt;</code>
- {{Jref java.util.stream.LongStream#collect}}：收集到自定义容器
- [`LongStream`](../index.md) —— 这个类型的全部成员
