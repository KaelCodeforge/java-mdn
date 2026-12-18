---
title: findAny()
compat: java.util.stream.IntStream#findAny
---

# findAny()

```java
public abstract OptionalInt findAny()
```

## 描述

`IntStream` 的 **`findAny`** 返回一个 `OptionalInt`，描述当前流中的**某个**元素；流为空时返回空的 `OptionalInt`。这是短路终端操作。

这个操作的行为**显式不确定**：它可以自由选择流中的任意一个元素。这样做是为了让并行操作获得最大的性能，代价是对同一数据源的多次调用不一定返回相同的结果。如果需要稳定的结果（例如在有序流上取第一个元素），应改用 `findFirst`。

## 返回值

返回 `OptionalInt`：流非空时包含某个元素，流为空时是 `OptionalInt.empty()`。因为选中的是哪个元素不确定，串行短流里通常碰巧拿到第一个元素，但不应依赖这一点；拿到结果后要用 `isPresent()` 检查或 `orElse(...)` 提供默认值。

## 示例

**取出元素**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#findAny-basic -->
```java
OptionalInt any = IntStream.of(1, 2, 3).findAny();
System.out.println("findAny isPresent: " + any.isPresent() + "，getAsInt: " + any.getAsInt());
// => findAny isPresent: true，getAsInt: 1
```
<!-- /doctest -->

**空流**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#findAny-empty -->
```java
System.out.println("empty findAny isPresent: " + IntStream.empty().findAny().isPresent());
// => empty findAny isPresent: false
```
<!-- /doctest -->

**并行流中唯一的匹配**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#findAny-unique -->
```java
OptionalInt unique = IntStream.rangeClosed(1, 100).parallel().filter(value -> value == 42).findAny();
System.out.println("parallel 中唯一的匹配: " + unique.getAsInt());
// => parallel 中唯一的匹配: 42
```
<!-- /doctest -->

并行流上无法预知 `findAny` 会挑哪个元素；这里先用 `filter` 让流里只剩唯一的 `42`，结果就确定了。

**与 filter 配合**

<!-- doctest java/util/stream/IntStream/IntStreamJob023.java#findAny-filter -->
```java
OptionalInt greaterThanThree = IntStream.of(1, 2, 3, 4, 5).filter(value -> value > 3).findAny();
System.out.println("findAny 找到的元素在 (3, 5] 内: " + (greaterThanThree.getAsInt() > 3 && greaterThanThree.getAsInt() <= 5));
// => findAny 找到的元素在 (3, 5] 内: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#findAny}}

## 参见

- {{Jref java.util.stream.IntStream#findFirst}}：返回第一个元素，结果稳定
- {{Jref java.util.stream.IntStream#anyMatch}}：只判断是否存在匹配，不取元素
- {{Jref java.util.stream.IntStream#filter}}：先筛选再查找
- [`IntStream`](../index.md)：这个类型的全部成员
