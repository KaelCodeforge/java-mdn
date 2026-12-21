---
title: concat()
compat: java.util.stream.DoubleStream#concat
---

# concat()

```java
public static DoubleStream concat(java.util.stream.DoubleStream stream, java.util.stream.DoubleStream otherStream)
```

## 描述

`concat` 创建一个延迟拼接的流：先包含第一个流的全部元素，再紧跟第二个流的全部元素。结果流在两个输入流都有序时有序；只要任一输入流是并行流，结果流就是并行流。关闭结果流时会调用两个输入流的关闭处理程序。

## 参数

<dl class="api-list">
<dt><code>stream</code></dt>
<dd>第一个流，其元素排在前面。</dd>
<dt><code>otherStream</code></dt>
<dd>第二个流，其元素排在第一个流之后。</dd>
</dl>

## 返回值

返回拼接后的 `DoubleStream`：先按 `stream` 的顺序，再按 `otherStream` 的顺序。若两边都为空则结果为空流。结果流是惰性的，创建时不会消费输入流。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `stream` 为 `null` | `NullPointerException` |
| `otherStream` 为 `null` | `NullPointerException` |

反复通过 `concat` 拼接流要小心：访问深度拼接流中的元素可能导致很深的调用链，甚至抛出 `StackOverflowError`。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#concat-basic -->
```java
System.out.println("拼接: " + Arrays.toString(DoubleStream.concat(DoubleStream.of(1.5, 2.5), DoubleStream.of(3.5)).toArray()));
// => 拼接: [1.5, 2.5, 3.5]
System.out.println("左边为空: " + Arrays.toString(DoubleStream.concat(DoubleStream.empty(), DoubleStream.of(4.5)).toArray()));
// => 左边为空: [4.5]
System.out.println("两边都为空长度: " + DoubleStream.concat(DoubleStream.empty(), DoubleStream.empty()).toArray().length);
// => 两边都为空长度: 0
DoubleStream mixed = DoubleStream.concat(DoubleStream.of(1.0).parallel(), DoubleStream.of(2.0));
System.out.println("任一边并行则并行: " + mixed.isParallel());
// => 任一边并行则并行: true
```
<!-- /doctest -->

**传入 null**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#concat-null -->
```java
try {
    DoubleStream.concat(null, DoubleStream.of(1.0));
} catch (NullPointerException ex) {
    System.out.println("concat(null, stream) -> " + ex.getClass().getSimpleName());
// => concat(null, stream) -> NullPointerException
}
try {
    DoubleStream.concat(DoubleStream.of(1.0), null);
} catch (NullPointerException ex) {
    System.out.println("concat(stream, null) -> " + ex.getClass().getSimpleName());
// => concat(stream, null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#concat}}

## 参见

- {{Jref java.util.stream.DoubleStream#flatMap}}：把每个元素展开成一段流，实现一对多拼接
- {{Jref java.util.stream.DoubleStream#of}}：创建给定元素的流
- {{Jref java.util.stream.DoubleStream#builder}}：逐个添加元素构建流
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
