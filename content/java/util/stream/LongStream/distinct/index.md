---
title: distinct()
compat: java.util.stream.LongStream#distinct
---

# distinct()

```java
public abstract LongStream distinct()
```

## 描述

返回去重后的流：每种不同的元素只保留一个。

这是有状态中间操作（需要记住已经出现过的元素），惰性执行，不消耗原流。

## 返回值

返回新的 `LongStream`，内容为当前流中的不同元素，相等性按 `long` 的数值判断。对于有序流，去重是稳定的：重复元素只保留第一次遇到的那个，其他元素的相对顺序不变；对于无序流，不保证任何顺序。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamExtrasTerminal.java#distinct-basic -->
```java
System.out.println("去重：" + LongStream.of(3L, 1L, 3L, 2L, 1L).distinct().boxed().collect(Collectors.toList()));
// => 去重：[3, 1, 2]
System.out.println("去重后个数：" + LongStream.of(3L, 1L, 3L, 2L, 1L).distinct().count());
// => 去重后个数：3
System.out.println("保留首次出现的顺序：" + Arrays.toString(LongStream.of(5L, 5L, 4L, 5L, 4L, 6L).distinct().toArray()));
// => 保留首次出现的顺序：[5, 4, 6]
System.out.println("全相同只留一个：" + LongStream.generate(() -> 8L).limit(10L).distinct().count());
// => 全相同只留一个：1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#distinct}}

## 参见

- {{Jref java.util.stream.LongStream#filter}}：按谓词筛选
- {{Jref java.util.stream.LongStream#boxed}}：去重后收集成集合
- {{Jref java.util.stream.LongStream#count}}：统计去重后的个数
- [`LongStream`](../index.md) —— 这个类型的全部成员
