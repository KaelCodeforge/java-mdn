---
title: generate()
compat: java.util.stream.IntStream#generate
---

# generate()

```java
public static IntStream generate(java.util.function.IntSupplier supplier)
```

## 描述

`IntStream` 的静态方法 **`generate`** 返回一个无限的顺序无序流，每个元素由传入的 `IntSupplier` 生成。它适合生成常量流、随机元素流以及其他按需计算的序列。

## 参数

<dl class="api-list">
<dt><code>supplier</code></dt>
<dd>为每个生成的元素提供值的 <code>IntSupplier</code>。不能为 <code>null</code>，否则调用 <code>generate</code> 时立即抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回一个**新的**无限顺序无序 `IntStream`，元素在消费时逐个向 `supplier` 索取。因为流是无限的，通常要用 `limit(n)` 等手段截断后再做终端操作。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `supplier` 为 `null` | `NullPointerException` |

## 示例

**生成常量流**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#generate-constant -->
```java
int[] sevens = IntStream.generate(() -> 7).limit(5).toArray();
System.out.println("generate 常量: " + Arrays.toString(sevens));
// => generate 常量: [7, 7, 7, 7, 7]
```
<!-- /doctest -->

`supplier` 每次返回同一个常量，配合 `limit` 得到固定长度的常量序列。

**生成序列**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#generate-sequence -->
```java
final int[] counter = {0};
final int[] supplierCalls = {0};
int[] generated = IntStream.generate(() -> {
    supplierCalls[0]++;
    return counter[0] += 10;
}).limit(4).toArray();
System.out.println("generate 序列: " + Arrays.toString(generated) + "，supplier 调用次数: " + supplierCalls[0]);
// => generate 序列: [10, 20, 30, 40]，supplier 调用次数: 4
```
<!-- /doctest -->

`supplier` 捕获了一个可变计数器，每被调用一次就推进一次；`limit(4)` 只向它要 4 个元素，所以它正好被调用 4 次。

**supplier 为 null**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#generate-null -->
```java
try {
    IntStream.generate(null);
} catch (NullPointerException e) {
    System.out.println("generate(null): " + e.getClass().getSimpleName());
// => generate(null): NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#generate}}

## 参见

- {{Jref java.util.stream.IntStream#iterate}}：按函数反复变换 seed 生成有序无限流
- {{Jref java.util.stream.IntStream#range}}：生成有限整数范围
- {{Jref java.util.stream.IntStream#builder}}：逐个添加元素构建有限流
- [`IntStream`](../index.md)：这个类型的全部成员
