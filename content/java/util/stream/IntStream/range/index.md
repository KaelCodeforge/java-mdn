---
title: range()
compat: java.util.stream.IntStream#range
---

# range()

`IntStream` 的 **`range(int, int)`** 是静态工厂，返回一个从 `startInclusive`（含）到 `endExclusive`（不含）的顺序 `IntStream`，步长为 1。它等价于一段递增的 `for` 循环，只是把循环体交给流管道。

```java
public static IntStream range(int startInclusive, int endExclusive)
```

## 参数

<dl class="api-list">
<dt><code>startInclusive</code></dt>
<dd>下界，包含在结果中。</dd>
<dt><code>endExclusive</code></dt>
<dd>上界，不包含在结果中。</dd>
</dl>

## 返回值

返回**顺序且有序**的 `IntStream`，元素依次为 `startInclusive`、`startInclusive + 1`、……直到 `endExclusive - 1`，共 `endExclusive - startInclusive` 个。

- `startInclusive >= endExclusive` 时返回空流（不抛异常）；
- 支持负数区间；
- 结果流是有界的，但要注意 `endExclusive - startInclusive` 很大时元素个数也很多，通常应配合中间操作或终端操作按需使用。

## 说明

等价的普通循环写法：

```java
for (int i = startInclusive; i < endExclusive; i++) { ... }
```

流版本的区间是左闭右开，和数组下标习惯一致；如果两端都想包含，用 {{Jref java.util.stream.IntStream#rangeClosed}}。

## 示例

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#range-basic -->
```java
System.out.println("range(1, 5): " + Arrays.toString(IntStream.range(1, 5).toArray()));
// => range(1, 5): [1, 2, 3, 4]
System.out.println("range(0, 3): " + Arrays.toString(IntStream.range(0, 3).toArray()));
// => range(0, 3): [0, 1, 2]
System.out.println("range(5, 5) 为空: " + Arrays.toString(IntStream.range(5, 5).toArray()));
// => range(5, 5) 为空: []
System.out.println("range(5, 1) 为空: " + Arrays.toString(IntStream.range(5, 1).toArray()));
// => range(5, 1) 为空: []
System.out.println("range(-2, 2): " + Arrays.toString(IntStream.range(-2, 2).toArray()));
// => range(-2, 2): [-2, -1, 0, 1]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#range}}

## 参见

- {{Jref java.util.stream.IntStream#rangeClosed}}：两端都包含的区间
- {{Jref java.util.stream.IntStream#of}}：直接列出元素
- {{Jref java.util.stream.IntStream#iterate}}：无限递推流
- [`IntStream`](../index.md)：这个类型的全部成员
