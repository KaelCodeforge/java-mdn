---
title: generate()
compat: java.util.stream.Stream#generate
---

# generate()

```java
public static Stream<T> generate(java.util.function.Supplier<T> supplier)
```

## 描述

`Stream` 的静态方法 **`generate`** 返回一个无限的顺序无序流，每个元素由传入的 `Supplier` 生成。它适合生成常量流、随机元素流以及其他按需计算的序列。

## 参数

<dl class="api-list">
<dt><code>supplier</code></dt>
<dd>为每个生成的元素提供值的 <code>Supplier</code>。不能为 <code>null</code>，否则调用 <code>generate</code> 时立即抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回一个新的无限顺序无序 `Stream<T>`，元素在消费时逐个向 `supplier` 索取。因为流是无限的，通常要用 `limit(n)` 等短路操作截断后再做终结操作；`supplier` 是惰性调用的，只对实际消费到的元素求值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `supplier` 为 `null` | `NullPointerException` |

## 示例

**生成常量流**

<!-- doctest java/util/stream/Stream/StreamJob033.java#generate-constant -->
```java
System.out.println("generate 常量: "
        + Stream.generate(() -> "x").limit(4).collect(Collectors.toList()));
// => generate 常量: [x, x, x, x]
```
<!-- /doctest -->

`supplier` 每次返回同一个常量，配合 `limit` 得到固定长度的常量序列。

**生成序列**

<!-- doctest java/util/stream/Stream/StreamJob033.java#generate-sequence -->
```java
final int[] counter = {0};
final int[] supplierCalls = {0};
List<Integer> generated = Stream.generate(() -> {
    supplierCalls[0]++;
    return ++counter[0];
}).limit(4).collect(Collectors.toList());
System.out.println("generate 序列: " + generated + "，supplier 调用次数: " + supplierCalls[0]);
// => generate 序列: [1, 2, 3, 4]，supplier 调用次数: 4
```
<!-- /doctest -->

`supplier` 捕获了一个可变计数器，每被调用一次就推进一次；`limit(4)` 只向它要 4 个元素，所以它正好被调用 4 次。

**惰性求值**

<!-- doctest java/util/stream/Stream/StreamJob033.java#generate-lazy -->
```java
final int[] lazyCalls = {0};
Stream<Integer> lazyStream = Stream.generate(() -> ++lazyCalls[0]);
System.out.println("创建 generate 后调用次数: " + lazyCalls[0]);
// => 创建 generate 后调用次数: 0
System.out.println("limit(3) 并消费: " + lazyStream.limit(3).collect(Collectors.toList())
        + "，supplier 调用次数: " + lazyCalls[0]);
// => limit(3) 并消费: [1, 2, 3]，supplier 调用次数: 3
```
<!-- /doctest -->

只创建 `generate` 流时 `supplier` 一次都不会被调用；消费前 3 个元素时才调用 3 次。

**supplier 为 null**

<!-- doctest java/util/stream/Stream/StreamJob033.java#generate-null -->
```java
try {
    Stream.generate(null);
} catch (NullPointerException e) {
    System.out.println("generate(null): " + e.getClass().getName());
// => generate(null): java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#generate}}

## 参见

- {{Jref java.util.stream.Stream#iterate}}：按函数反复变换 seed 生成有序无限流
- {{Jref java.util.stream.Stream#limit}}：截断无限流的长度
- {{Jref java.util.stream.Stream#builder}}：逐个添加元素构建有限流
- [`Stream`](../index.md)：这个类型的全部成员
