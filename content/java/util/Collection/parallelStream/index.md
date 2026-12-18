---
title: parallelStream()
compat: java.util.Collection#parallelStream
---

# parallelStream()

```java
public Stream<E> parallelStream()
```

## 描述

返回以当前集合为源、可能并行的 `Stream`。这个方法允许返回顺序流——是否真正并行由实现决定。

当 `spliterator()` 无法返回 `IMMUTABLE`、`CONCURRENT` 或**延迟绑定**的 spliterator 时，应当覆写这个方法（细节见 `spliterator()`）。默认实现从集合的 `Spliterator` 创建一个并行流。

## 返回值

返回以这个集合元素为源的可能并行的 `Stream<E>`。并行流的终端操作遇到无序操作（如 `sum`、`sorted`）时结果与执行顺序无关；需要顺序或稳定性时要使用顺序操作或自己指定顺序。

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#parallel-stream -->
```java
Collection<Integer> numbers = Arrays.asList(5, 1, 4, 2, 3);
List<Integer> sorted = numbers.parallelStream().sorted().collect(Collectors.toList());
System.out.println("parallelStream sorted: " + sorted);
// => parallelStream sorted: [1, 2, 3, 4, 5]
System.out.println("parallelStream sum: " + numbers.parallelStream().mapToInt(Integer::intValue).sum());
// => parallelStream sum: 15
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#parallelStream}}

## 参见

- {{Jref java.util.Collection#stream}}：顺序流
- {{Jref java.util.Collection#spliterator}}：并行切分所依赖的 spliterator
- [`Collection`](../index.md)：这个接口的全部成员
