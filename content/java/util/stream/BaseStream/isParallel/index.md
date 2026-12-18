---
title: isParallel()
compat: java.util.stream.BaseStream#isParallel
---

# isParallel()

```java
public abstract boolean isParallel()
```

## 描述

`BaseStream` 的 **`isParallel()`** 返回这条流在执行终结操作时是否会并行执行。

在调用过终结操作之后再调用本方法，结果可能不可预测，因为那时流已经被消费了。默认创建的流（例如 `Stream.of`、集合的 `stream()`）是顺序的；通过 [`parallel()`](../parallel/index.md) 或集合的 `parallelStream()` 得到的流是并行的。在 [`sequential()`](../sequential/index.md) 与 [`parallel()`](../parallel/index.md) 之间反复切换时，以最后一次切换后的模式为准。

## 返回值

返回 `boolean`：若这条流执行终结操作时是并行执行的，返回 `true`；否则返回 `false`。

## 示例

**顺序流与并行流的判断**

<!-- doctest java/util/stream/BaseStream/BaseStreamJob080.java#isParallel-basic -->
```java
Stream<String> sequential = Stream.of("a", "b", "c");
System.out.println("默认 = " + sequential.isParallel());
// => 默认 = false
System.out.println("parallel() 后 = " + sequential.parallel().isParallel());
// => parallel() 后 = true
System.out.println("sequential() 后 = " + sequential.sequential().isParallel());
// => sequential() 后 = false
System.out.println("parallelStream() = " + Arrays.asList(1, 2, 3).parallelStream().isParallel());
// => parallelStream() = true
```
<!-- /doctest -->

`Stream.of` 默认是顺序流；链式调用 `parallel()` 后立刻变成 `true`，再调 `sequential()` 又变回 `false`；`Arrays.asList(...).parallelStream()` 得到的流天生是并行的。

## 版本兼容性

{{Compat java.util.stream.BaseStream#isParallel}}

## 参见

- {{Jref java.util.stream.BaseStream#parallel}} —— 切换为并行流
- {{Jref java.util.stream.BaseStream#sequential}} —— 切换为顺序流
- [`BaseStream`](../index.md) —— 这个类型的全部成员
