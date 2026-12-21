---
title: iterate()
compat: java.util.stream.Stream#iterate
---

# iterate()

```java
public static Stream<T> iterate(T seed, java.util.function.UnaryOperator<T> function)
```

## 描述

`Stream` 的静态方法 **`iterate`** 从一个初始种子开始，反复把同一个函数作用到前一个元素上，生成一条无限的顺序有序流：`seed`、`f(seed)`、`f(f(seed))`、……

## 参数

<dl class="api-list">
<dt><code>seed</code></dt>
<dd>初始元素，即流中位置 0 的元素。</dd>
<dt><code>function</code></dt>
<dd>应用到前一个元素上产生下一个元素的函数。不能为 <code>null</code>，否则调用 <code>iterate</code> 时立即抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回一条新的无限顺序 `Stream<T>`：位置 0 是 `seed`，对任意 n > 0，位置 n 的元素是函数作用在位置 n - 1 的元素上的结果。因为流是无限的，必须配合 `limit` 等短路操作使用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `function` 为 `null` | `NullPointerException` |

## 示例

**生成数字序列**

<!-- doctest java/util/stream/Stream/StreamJob033.java#iterate-basic -->
```java
System.out.println("iterate 翻倍: "
        + Stream.iterate(1, n -> n * 2).limit(6).collect(Collectors.toList()));
// => iterate 翻倍: [1, 2, 4, 8, 16, 32]
```
<!-- /doctest -->

**生成字符串序列**

<!-- doctest java/util/stream/Stream/StreamJob033.java#iterate-string -->
```java
System.out.println("iterate 字符串: "
        + Stream.iterate("a", s -> s + "b").limit(3).collect(Collectors.toList()));
// => iterate 字符串: [a, ab, abb]
```
<!-- /doctest -->

**函数为 null**

<!-- doctest java/util/stream/Stream/StreamJob033.java#iterate-null -->
```java
try {
    Stream.iterate("a", null);
} catch (NullPointerException e) {
    System.out.println("iterate(seed, null): " + e.getClass().getName());
// => iterate(seed, null): java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#iterate}}

## 参见

- {{Jref java.util.stream.Stream#generate}}：无序地按需生成元素
- {{Jref java.util.stream.Stream#limit}}：截断无限流的长度
- {{Jref java.util.stream.Stream#of}}：元素已经确定时直接构造有限流
- [`Stream`](../index.md)：这个类型的全部成员
