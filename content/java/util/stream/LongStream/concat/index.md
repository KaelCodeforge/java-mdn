---
title: concat()
compat: java.util.stream.LongStream#concat
---

# concat()

```java
public static LongStream concat(java.util.stream.LongStream stream, java.util.stream.LongStream otherStream)
```

## 描述

创建一个惰性拼接的流：元素是第一个流的全部元素后面紧跟上第二个流的全部元素。

两个输入流都有序时结果有序；只要任一输入流是并行的，结果就是并行的。拼接是惰性的，直到终结操作才读取元素；当结果流被关闭时，两个输入流的关闭处理器都会被调用。

两个参数都必须非 `null`，否则立即抛 `NullPointerException`。

实现提示：不要靠反复拼接来构造超长的流。对深度拼接的流访问元素可能形成很深的调用链，严重时会引发 `StackOverflowError`。

## 参数

<dl class="api-list">
<dt><code>stream</code></dt>
<dd>第一个流，其元素排在结果流前面。</dd>
<dt><code>otherStream</code></dt>
<dd>第二个流，其元素排在结果流后面。</dd>
</dl>

## 返回值

返回拼接两个输入流得到的新 `LongStream`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `stream` 或 `otherStream` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasCore.java#concat-basic -->
```java
LongStream first = LongStream.of(1L, 2L);
LongStream second = LongStream.of(3L, 4L, 5L);
System.out.println("concat(first, second)：" + LongStream.concat(first, second).boxed().collect(Collectors.toList()));
// => concat(first, second)：[1, 2, 3, 4, 5]
System.out.println("与空流拼接：" + LongStream.concat(LongStream.empty(), LongStream.of(7L)).boxed().collect(Collectors.toList()));
// => 与空流拼接：[7]
try {
    LongStream.concat(null, LongStream.of(1L));
} catch (NullPointerException e) {
    System.out.println("任一参数为 null 抛：NullPointerException");
// => 任一参数为 null 抛：NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#concat}}

## 参见

- {{Jref java.util.stream.LongStream#builder}}：需要多次追加时用构建器
- {{Jref java.util.stream.LongStream#flatMap}}：把每个元素展开成流再拼接
- {{Jref java.util.stream.LongStream#empty}}：空的顺序流
- [`LongStream`](../index.md) —— 这个类型的全部成员
