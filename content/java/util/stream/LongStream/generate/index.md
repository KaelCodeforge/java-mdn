---
title: generate()
compat: java.util.stream.LongStream#generate
---

# generate()

```java
public static LongStream generate(java.util.function.LongSupplier supplier)
```

## 描述

返回一个无限的、顺序的、无序的流，每个元素由给定的 `LongSupplier` 生成。适合生成常量流、随机元素流等。

每次请求元素都会调用 `supplier`，并采用它返回的 `long`；因为是无限流，必须配合 `limit` 或其他短路操作来限制元素个数，否则终结操作不会结束。`supplier` 必须非 `null`，否则在创建流时立即抛 `NullPointerException`。

生成的流是无序的，没有有意义的遇到顺序；`limit(n)` 等依赖顺序的操作在并行管道里可能不会取到“前 n 次生成”的值（顺序管道通常按调用顺序取）。

## 参数

<dl class="api-list">
<dt><code>supplier</code></dt>
<dd>生成元素的 <code>LongSupplier</code>，每需要一个新元素时调用一次。</dd>
</dl>

## 返回值

返回一个新的、无限的、顺序的、无序的 `LongStream`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `supplier` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasCore.java#generate-basic -->
```java
long[] state = {0L};
List<Long> generated = LongStream.generate(() -> ++state[0]).limit(5L).boxed().collect(Collectors.toList());
System.out.println("generate 计数前 5 个：" + generated);
// => generate 计数前 5 个：[1, 2, 3, 4, 5]
System.out.println("generate 常量 3 个求和：" + LongStream.generate(() -> 7L).limit(3L).sum());
// => generate 常量 3 个求和：21
try {
    LongStream.generate(null);
} catch (NullPointerException e) {
    System.out.println("supplier 为 null 抛：NullPointerException");
// => supplier 为 null 抛：NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#generate}}

## 参见

- {{Jref java.util.stream.LongStream#iterate}}：由前一个元素递推的有序无限流
- {{Jref java.util.stream.LongStream#limit}}：截断无限流
- {{Jref java.util.stream.LongStream#range}}：有界连续整数流
- [`LongStream`](../index.md) —— 这个类型的全部成员
