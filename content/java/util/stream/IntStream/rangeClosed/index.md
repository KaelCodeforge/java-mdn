---
title: rangeClosed()
compat: java.util.stream.IntStream#rangeClosed
---

# rangeClosed()

```java
public static IntStream rangeClosed(int, int)
```

## 描述

`IntStream` 的 **`rangeClosed(int, int)`** 是静态工厂，返回从 `startInclusive`（含）到 `endInclusive`（含）的顺序 `IntStream`，步长为 1。和 {{Jref java.util.stream.IntStream#range}} 的区别只在**上界包含**。

等价的普通循环写法：

```java
for (int i = startInclusive; i <= endInclusive; i++) { ... }
```

因为两端都包含，`rangeClosed(1, 5)` 是 1 到 5 共 5 个元素；同样的循环条件写成 `<` 就是 `range`。

## 参数

<dl class="api-list">
<dt><code>startInclusive</code></dt>
<dd>下界，包含在结果中。</dd>
<dt><code>endInclusive</code></dt>
<dd>上界，也包含在结果中。</dd>
</dl>

## 返回值

返回**顺序且有序**的 `IntStream`，元素依次为 `startInclusive` 到 `endInclusive`，共 `endInclusive - startInclusive + 1` 个。

- `startInclusive > endInclusive` 时返回空流（不抛异常）；
- `startInclusive == endInclusive` 时只含一个元素；
- 支持负数区间。

## 示例

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#rangeClosed-basic -->
```java
System.out.println("rangeClosed(1, 5): " + Arrays.toString(IntStream.rangeClosed(1, 5).toArray()));
// => rangeClosed(1, 5): [1, 2, 3, 4, 5]
System.out.println("rangeClosed(5, 5) 只有一个元素: " + Arrays.toString(IntStream.rangeClosed(5, 5).toArray()));
// => rangeClosed(5, 5) 只有一个元素: [5]
System.out.println("rangeClosed(5, 1) 为空: " + Arrays.toString(IntStream.rangeClosed(5, 1).toArray()));
// => rangeClosed(5, 1) 为空: []
System.out.println("rangeClosed(-1, 1): " + Arrays.toString(IntStream.rangeClosed(-1, 1).toArray()));
// => rangeClosed(-1, 1): [-1, 0, 1]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#rangeClosed}}

## 参见

- {{Jref java.util.stream.IntStream#range}}：上界不包含的区间
- {{Jref java.util.stream.IntStream#of}}：直接列出元素
- {{Jref java.util.stream.IntStream#iterate}}：无限递推流
- [`IntStream`](../index.md)：这个类型的全部成员
