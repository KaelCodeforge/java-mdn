---
title: of()
compat: java.util.stream.IntStream#of
---

# of()

```java
public static IntStream of(int value)
public static IntStream of(int[] values)
```

## 描述

`IntStream` 的 **`of`** 是创建 `IntStream` 的静态工厂，两个重载：`of(int)` 创建只含一个元素的顺序流，`of(int...)` 创建按给定次序包含全部元素的顺序流。

不带参数调用 `of()` 会命中可变参数重载，得到空流，等同于 `IntStream.empty()`。传入单个 `int` 时命中 `of(int)` 重载；如果手头是单个元素的数组，也能用 `of(arr)` 走可变参数重载。

`of(int...)` 等价于 `Arrays.stream(values)`。可变参数调用会构造临时数组，直接传入已有的 `int[]` 则不会复制，流与该数组共享数据。两个方法每次调用都返回新的流对象；流只能消费一次。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd><code>of(int)</code> 的唯一元素，结果流只包含它一个。</dd>
<dt><code>values</code></dt>
<dd><code>of(int...)</code> 的元素列表，结果流按数组次序包含这些元素；不传参数时得到空流。</dd>
</dl>

## 返回值

两个重载都返回**顺序**的 `IntStream`：

- `of(int)` 返回单元素的顺序流；
- `of(int...)` 返回以该数组为源的顺序流。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `of(int...)` 传入的数组为 `null` | `NullPointerException` |

## 示例

**单元素、多元素与空流**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#of-basic -->
```java
System.out.println("of(42): " + Arrays.toString(IntStream.of(42).toArray()));
// => of(42): [42]
System.out.println("of(1, 2, 3): " + Arrays.toString(IntStream.of(1, 2, 3).toArray()));
// => of(1, 2, 3): [1, 2, 3]
int[] arr = {7, 8, 9};
System.out.println("of(数组): " + Arrays.toString(IntStream.of(arr).toArray()));
// => of(数组): [7, 8, 9]
System.out.println("of() 空流元素个数: " + IntStream.of().count());
// => of() 空流元素个数: 0
```
<!-- /doctest -->

**null 数组抛 NullPointerException**

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#of-null -->
```java
try {
    IntStream.of((int[]) null);
} catch (NullPointerException ex) {
    System.out.println("of((int[]) null) -> " + ex.getClass().getName());
// => of((int[]) null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#of-int, java.util.stream.IntStream#of-int-2}}

## 参见

- {{Jref java.util.stream.IntStream#range}}：按区间生成整数流
- {{Jref java.util.stream.IntStream#empty}}：空流
- {{Jref java.util.stream.IntStream#builder}}：逐个添加元素构造流
- [`IntStream`](../index.md)：这个类型的全部成员
