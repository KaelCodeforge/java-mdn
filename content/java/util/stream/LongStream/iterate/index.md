---
title: iterate()
compat: java.util.stream.LongStream#iterate
---

# iterate()

```java
public static LongStream iterate(long seed, java.util.function.LongUnaryOperator function)
```

## 描述

返回一个无限的、顺序的、有序的流，由函数 `f` 反复作用于初始元素 `seed` 产生：`seed`、`f(seed)`、`f(f(seed))`、……

位置 0 的元素是传入的 `seed`；对 n 大于 0，位置 n 的元素就是把 `function` 应用到位置 n - 1 的元素上的结果。

## 参数

<dl class="api-list">
<dt><code>seed</code></dt>
<dd>初始元素（位置 0 的元素）。</dd>
<dt><code>function</code></dt>
<dd>应用于前一个元素以产生新元素的函数，必须非 <code>null</code>。</dd>
</dl>

## 返回值

返回一个新的顺序有序的 `LongStream`，按上述递推规则无限生成元素。通常要配合 `limit` 之类的短路操作才能终结；`function` 为 `null` 时在创建流时立即抛 `NullPointerException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `function` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasCore.java#iterate-basic -->
```java
List<Long> powers = LongStream.iterate(1L, n -> n * 2L).limit(6L).boxed().collect(Collectors.toList());
System.out.println("iterate 1 -> n*2 前 6 项：" + powers);
// => iterate 1 -> n*2 前 6 项：[1, 2, 4, 8, 16, 32]
List<Long> countdown = LongStream.iterate(10L, n -> n - 3L).limit(4L).boxed().collect(Collectors.toList());
System.out.println("iterate 10 -> n-3 前 4 项：" + countdown);
// => iterate 10 -> n-3 前 4 项：[10, 7, 4, 1]
try {
    LongStream.iterate(1L, null);
} catch (NullPointerException e) {
    System.out.println("function 为 null 抛：NullPointerException");
// => function 为 null 抛：NullPointerException
}
```
<!-- /doctest -->

`iterate(1L, n -> n * 2L).limit(6)` 依次得到 1、2、4、8、16、32；步长不一定是正增长，函数返回更小的值同样可以。

## 版本兼容性

{{Compat java.util.stream.LongStream#iterate}}

## 参见

- {{Jref java.util.stream.LongStream#generate}}：不依赖前一个元素的无序无限流
- {{Jref java.util.stream.LongStream#limit}}：截断无限流
- {{Jref java.util.stream.LongStream#rangeClosed}}：有界的连续整数流
- [`LongStream`](../index.md) —— 这个类型的全部成员
