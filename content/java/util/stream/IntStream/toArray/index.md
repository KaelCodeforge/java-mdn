---
title: toArray()
compat: java.util.stream.IntStream#toArray
---

# toArray()

```java
public abstract int[] toArray()
```

## 描述

`IntStream` 的 **`toArray()`** 把流中的元素收集到一个新分配的 `int[]` 里返回。它是**终端操作**，调用后流被消费。

因为要先知道长度，有界流会预分配；对无限流调用 `toArray()` 永远不会返回，必须先 `limit` 截断。

## 返回值

返回一个包含当前流全部元素（按遇到顺序）的新 `int[]`：

- 每次调用都分配新数组，两次调用不会共享同一个数组对象；
- 空流返回长度为 0 的数组，而不是 `null`；
- 数组长度等于流的元素个数。

## 示例

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#toArray-basic -->
```java
int[] arr1 = IntStream.of(3, 1, 2).toArray();
System.out.println("toArray(): " + Arrays.toString(arr1));
// => toArray(): [3, 1, 2]
System.out.println("长度: " + arr1.length);
// => 长度: 3
System.out.println("空流: " + Arrays.toString(IntStream.empty().toArray()));
// => 空流: []
int[] arr2 = IntStream.of(3, 1, 2).toArray();
System.out.println("两次调用得到不同数组对象: " + (arr1 != arr2));
// => 两次调用得到不同数组对象: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#toArray}}

## 参见

- {{Jref java.util.stream.IntStream#collect}}：收集成其他容器
- {{Jref java.util.stream.IntStream#boxed}}：装箱成 `Integer` 数组前的对象流
- {{Jref java.util.stream.IntStream#spliterator}}：逐元素遍历
- [`IntStream`](../index.md)：这个类型的全部成员
