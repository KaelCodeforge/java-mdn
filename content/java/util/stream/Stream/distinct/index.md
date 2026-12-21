---
title: distinct()
compat: java.util.stream.Stream#distinct
---

# distinct()

```java
public abstract Stream<T> distinct()
```

## 描述

`Stream` 的 **`distinct`** 返回一条只包含不同元素的流，元素是否相同按 `Object.equals(Object)` 判断。它是有状态的中间操作：需要记住已经出现过的元素才能去重。

在并行管道里，`distinct` 要保持稳定性代价较高：需要作为全屏障并缓冲大量元素。如果业务语义允许，使用无序源（例如 `generate`）或用 `unordered()` 去掉顺序约束，并行去重可以明显更高效；如果必须保持遇到顺序、又在并行下遇到性能或内存问题，可以改用 `sequential()` 切回顺序执行。

这是惰性中间操作，调用时不消费原流，也不修改原流。

## 返回值

返回去重后的新流。

- 对**有序流**，去重的选择是稳定的：重复元素中保留遇到顺序里最先出现的那个。
- 对**无序流**，不做任何稳定性保证。

## 示例

**基本去重**

<!-- doctest java/util/stream/Stream/StreamJob033.java#distinct-basic -->
```java
System.out.println("去重后: " + Stream.of("a", "b", "a", "c", "b").distinct().collect(Collectors.toList()));
// => 去重后: [a, b, c]
System.out.println("数字去重: " + Stream.of(3, 1, 3, 2, 1).distinct().collect(Collectors.toList()));
// => 数字去重: [3, 1, 2]
```
<!-- /doctest -->

**有序流保留首次出现的位置**

<!-- doctest java/util/stream/Stream/StreamJob033.java#distinct-order -->
```java
System.out.println("有序流保留首次出现的顺序: "
        + Stream.of("b", "a", "b", "c", "a").distinct().collect(Collectors.toList()));
// => 有序流保留首次出现的顺序: [b, a, c]
```
<!-- /doctest -->

**按 equals 判断相同**

<!-- doctest java/util/stream/Stream/StreamJob033.java#distinct-objects -->
```java
System.out.println("按 equals 判断（两个 new String 内容相同）: "
        + Stream.of(new String("x"), new String("x"), new String("y"))
                .distinct()
                .collect(Collectors.toList()));
// => 按 equals 判断（两个 new String 内容相同）: [x, y]
```
<!-- /doctest -->

内容相同的两个不同 `String` 对象按 `equals` 视为重复，所以只保留一个 `x`。

## 版本兼容性

{{Compat java.util.stream.Stream#distinct}}

## 参见

- {{Jref java.util.stream.Stream#filter}}：按条件筛选元素
- {{Jref java.util.stream.Stream#sorted}}：对元素排序
- {{Jref java.util.stream.Stream#limit}}：只要前 n 个元素
- {{Jref java.util.stream.Stream#map}}：逐个映射元素
- [`Stream`](../index.md)：这个类型的全部成员
