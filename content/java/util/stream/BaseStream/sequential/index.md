---
title: sequential()
compat: java.util.stream.BaseStream#sequential
---

# sequential()

```java
public abstract S sequential()
```

## 描述

`BaseStream` 的 **`sequential()`** 返回一条等价的顺序流；若执行终结操作，处理会按单线程顺序进行。

这是**中间操作**，只改变后续执行模式，不会立刻开始计算。规范允许它返回流自身：可能因为流本来就是顺序的，也可能因为底层流的状态被直接改成了顺序。默认创建的流都是顺序的，只有在调用过 [`parallel()`](../parallel/index.md) 或从并行数据源获取之后，才需要用它切回顺序模式。

## 返回值

返回 `S`（具体流类型），一条等价的顺序流。它可能就是这个流对象本身，因此不要依赖身份判断。返回后 [`isParallel()`](../isParallel/index.md) 为 `false`，元素与操作结果与并行模式一致。

## 示例

**把并行流切回顺序流**

<!-- doctest java/util/stream/BaseStream/BaseStreamJob080.java#sequential-basic -->
```java
Stream<Integer> par2 = Stream.of(1, 2, 3).parallel();
System.out.println("parallel 流 isParallel = " + par2.isParallel());
// => parallel 流 isParallel = true
Stream<Integer> seq = par2.sequential();
System.out.println("sequential() 后 isParallel = " + seq.isParallel());
// => sequential() 后 isParallel = false
System.out.println("元素翻倍 = " + seq.map(x -> x * 2).collect(Collectors.toList()));
// => 元素翻倍 = [2, 4, 6]
```
<!-- /doctest -->

`parallel()` 之后的流 `isParallel()` 为 `true`；调用 `sequential()` 后变回 `false`，后面的 `map` 与 `collect` 按顺序执行，结果仍是 `[2, 4, 6]`。

## 版本兼容性

{{Compat java.util.stream.BaseStream#sequential}}

## 参见

- {{Jref java.util.stream.BaseStream#isParallel}} —— 查询当前是否并行
- {{Jref java.util.stream.BaseStream#parallel}} —— 切换为并行流
- [`BaseStream`](../index.md) —— 这个类型的全部成员
