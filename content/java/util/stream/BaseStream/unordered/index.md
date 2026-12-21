---
title: unordered()
compat: java.util.stream.BaseStream#unordered
---

# unordered()

```java
public abstract S unordered()
```

## 描述

`BaseStream` 的 **`unordered()`** 返回一条等价的、声明为无序的流：它告诉后续管道「遇到顺序不再重要」。

这是**中间操作**。规范允许它返回流自身：可能因为流本来就已经无序，也可能因为底层流的状态被改成了无序。无序声明并不改变集合里有哪些元素，也不保证顺序流遍历时的实际输出顺序；它解除的是「必须按遇到顺序处理」的约束，从而让 `distinct()`、`limit()` 这类操作在并行管道中可以更自由地选择实现。若确实需要顺序，不要调用本方法。

## 返回值

返回 `S`（具体流类型），一条等价的、无序的流。它可能就是这个流对象本身，因此不要依赖身份判断。元素集合与 `isParallel()` 的并行状态都不受本方法改变。

## 示例

**无序声明下的去重与并行求和**

<!-- doctest java/util/stream/BaseStream/BaseStreamJob080.java#unordered-basic -->
```java
TreeSet<Integer> distinct = Stream.of(3, 1, 2, 1, 3)
        .unordered()
        .distinct()
        .collect(Collectors.toCollection(TreeSet::new));
System.out.println("unordered + distinct 的去重结果 = " + distinct);
// => unordered + distinct 的去重结果 = [1, 2, 3]
int total = IntStream.rangeClosed(1, 5)
        .boxed()
        .unordered()
        .parallel()
        .mapToInt(Integer::intValue)
        .sum();
System.out.println("parallel + unordered 求和 = " + total);
// => parallel + unordered 求和 = 15
System.out.println("unordered() 后 isParallel = " + Stream.of(1, 2).unordered().isParallel());
// => unordered() 后 isParallel = false
```
<!-- /doctest -->

`unordered()` 之后 `distinct()` 仍得到 `{1, 2, 3}`（这里用 `TreeSet` 排序后打印，避免依赖无序流的遍历顺序）；并行管道里的求和结果同样正确；调用 `unordered()` 不会把顺序流变成并行流。

## 版本兼容性

{{Compat java.util.stream.BaseStream#unordered}}

## 参见

- {{Jref java.util.stream.BaseStream#parallel}} —— 并行管道中无序声明更有意义
- {{Jref java.util.stream.BaseStream#sequential}} —— 返回顺序流
- [`BaseStream`](../index.md) —— 这个类型的全部成员
