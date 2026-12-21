---
title: sequential()
compat: java.util.stream.DoubleStream#sequential
---

# sequential()

```java
public abstract DoubleStream sequential()
```

## 描述

`DoubleStream` 的 **`sequential`** 返回一个等价的顺序流。

这是**中间操作**（intermediate operation）。如果流已经是顺序的，或者底层流状态被修改为顺序的，方法可能直接返回它自己。对顺序流，元素按来源的遇到顺序处理；如果并行流水线里 `peek` 等操作依赖顺序，切回顺序执行可以恢复确定的行为。

## 返回值

返回一个等价的顺序 `DoubleStream`（`isParallel()` 为 `false`）。返回值可能是原对象本身，因此不要用 `==` 判断是否发生了变化；元素内容与后续操作的结果与调用前保持一致。

## 示例

**从并行切回顺序**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#sequential-basic -->
```java
System.out.println("parallel().sequential() isParallel: " + DoubleStream.of(1.0, 2.0).parallel().sequential().isParallel());
// => parallel().sequential() isParallel: false
System.out.println("sequential 计算结果: " + Arrays.toString(DoubleStream.of(1.0, 2.0, 3.0).sequential().map(d -> d * 2).toArray()));
// => sequential 计算结果: [2.0, 4.0, 6.0]
System.out.println("新顺序流的 isParallel: " + DoubleStream.of(1.0).sequential().isParallel());
// => 新顺序流的 isParallel: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#sequential}}

## 参见

- {{Jref java.util.stream.DoubleStream#parallel}} —— 切换为并行流
- {{Jref java.util.stream.DoubleStream#spliterator}} —— 获取底层分割迭代器
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
