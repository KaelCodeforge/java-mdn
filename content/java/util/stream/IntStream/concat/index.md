---
title: concat()
compat: java.util.stream.IntStream#concat
---

# concat()

```java
public static IntStream concat(java.util.stream.IntStream stream, java.util.stream.IntStream otherStream)
```

## 描述

`IntStream` 的静态方法 **`concat`** 创建一个延迟拼接的流：元素依次是第一个流的全部元素，接着是第二个流的全部元素。

结果流在两个输入流都有序时是有序的，在两个输入流任一为并行流时是并行的。当结果流被关闭时，两个输入流的关闭处理器都会被调用。

## 参数

<dl class="api-list">
<dt><code>stream</code></dt>
<dd>第一个流，它的元素排在结果流前面。不能为 <code>null</code>。</dd>
<dt><code>otherStream</code></dt>
<dd>第二个流，它的元素接在第一个流之后。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回拼接两个输入流得到的**新** `IntStream`，类型为 `IntStream`。拼接是延迟的：调用 `concat` 本身不会消费两个输入流，直到对结果流执行终端操作时才按顺序消费。两个输入流为空时结果流为空。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `stream` 或 `otherStream` 为 `null` | `NullPointerException` |

## 示例

**拼接两个流**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#concat-basic -->
```java
int[] concatArray = IntStream.concat(IntStream.of(1, 2), IntStream.of(3, 4)).toArray();
System.out.println("concat: " + Arrays.toString(concatArray));
// => concat: [1, 2, 3, 4]
```
<!-- /doctest -->

**其中一个为空流**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#concat-empty -->
```java
int[] concatEmpty = IntStream.concat(IntStream.empty(), IntStream.of(8)).toArray();
System.out.println("empty 在前: " + Arrays.toString(concatEmpty));
// => empty 在前: [8]
```
<!-- /doctest -->

**保持各自的顺序**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#concat-order -->
```java
int[] concatOrder = IntStream.concat(IntStream.of(5, 4, 3), IntStream.of(1, 2)).toArray();
System.out.println("concat 保留各自顺序: " + Arrays.toString(concatOrder));
// => concat 保留各自顺序: [5, 4, 3, 1, 2]
```
<!-- /doctest -->

先排第一个流的元素，再接第二个流的元素，不会重新排序。

**有参数为 null**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#concat-null -->
```java
try {
    IntStream.concat(IntStream.of(1), null);
} catch (NullPointerException e) {
    System.out.println("concat(a, null): " + e.getClass().getSimpleName());
// => concat(a, null): NullPointerException
}
```
<!-- /doctest -->

**关闭结果流会触发两端的关闭处理器**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#concat-close -->
```java
final int[] closeCalls = {0};
int concatSum;
try (IntStream concatenated = IntStream.concat(
        IntStream.of(1, 2).onClose(() -> closeCalls[0]++),
        IntStream.of(3).onClose(() -> closeCalls[0] += 10))) {
    concatSum = concatenated.sum();
}
System.out.println("concat sum: " + concatSum + "，两端 close handler 累计: " + closeCalls[0]);
// => concat sum: 6，两端 close handler 累计: 11
```
<!-- /doctest -->

两个输入流各自通过 `onClose` 注册的处理器在结果流关闭时被调用，累计执行了两次（`1` 和 `10`，共 `11`）。

反复拼接构造很深的流要小心：访问深层拼接流中的元素可能产生很深的调用链，甚至导致栈溢出。元素不多时可以直接用 `IntStream.of(...)` 一次写全。

## 版本兼容性

{{Compat java.util.stream.IntStream#concat}}

## 参见

- {{Jref java.util.stream.IntStream#builder}}：逐个添加元素构造流
- {{Jref java.util.stream.IntStream#of}}：用给定元素创建流
- {{Jref java.util.stream.IntStream#empty}}：创建空流
- [`IntStream`](../index.md)：这个类型的全部成员
