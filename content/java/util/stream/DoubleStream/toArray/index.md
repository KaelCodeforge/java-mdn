---
title: toArray()
compat: java.util.stream.DoubleStream#toArray
---

# toArray()

```java
public abstract double[] toArray()
```

## 描述

`DoubleStream` 的 **`toArray`** 返回一个包含流中全部元素的 `double[]` 数组。

这是**终止操作**（terminal operation）。调用后流即被消费，不能再执行其他流操作。返回的是新分配的数组，修改它不会影响流本身或其它数据；元素按流的遍历顺序依次放入数组中。

## 返回值

返回一个包含流中元素的新 `double[]` 数组，类型为 `double[]`。空流返回长度为 0 的数组（不是 `null`）；数组长度等于流的元素个数。

## 示例

**收集为数组与空流**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#toArray-basic -->
```java
double[] array = DoubleStream.of(1.5, 2.5).toArray();
System.out.println("toArray: " + Arrays.toString(array));
// => toArray: [1.5, 2.5]
array[0] = 9.0;
System.out.println("修改返回数组: " + Arrays.toString(array));
// => 修改返回数组: [9.0, 2.5]
System.out.println("空流长度: " + DoubleStream.empty().toArray().length);
// => 空流长度: 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#toArray}}

## 参见

- {{Jref java.util.stream.DoubleStream#boxed}} —— 装箱为 `Stream<Double>`
- {{Jref java.util.stream.DoubleStream#count}} —— 统计元素个数
- {{Jref java.util.stream.DoubleStream#sum}} —— 求元素之和
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
