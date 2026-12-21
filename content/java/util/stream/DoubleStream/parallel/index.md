---
title: parallel()
compat: java.util.stream.DoubleStream#parallel
---

# parallel()

```java
public abstract DoubleStream parallel()
```

## 描述

`DoubleStream` 的 **`parallel`** 返回一个等价的并行流。

这是**中间操作**（intermediate operation）。如果流已经是并行的，或者底层流状态已被改为并行，方法可能直接返回它自己。并行执行会利用多核，但结果必须与顺序执行语义一致；如果处理逻辑依赖遍历顺序或共享可变状态，需要自行同步或改用顺序流。

## 返回值

返回一个等价的并行 `DoubleStream`（`isParallel()` 为 `true`）。返回值可能是原对象本身，因此不要依赖身份比较；元素内容和后续操作语义与调用前相同，只是执行方式变为并行。

## 示例

**切换为并行流**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#parallel-basic -->
```java
System.out.println("初始 isParallel: " + DoubleStream.of(1.0, 2.0).isParallel());
// => 初始 isParallel: false
DoubleStream parallel = DoubleStream.of(1.0, 2.0).parallel();
System.out.println("parallel 后 isParallel: " + parallel.isParallel());
// => parallel 后 isParallel: true
System.out.println("parallel 求和: " + DoubleStream.of(1.0, 2.0, 3.0, 4.0).parallel().sum());
// => parallel 求和: 10.0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#parallel}}

## 参见

- {{Jref java.util.stream.DoubleStream#sequential}} —— 切回顺序流
- {{Jref java.util.stream.DoubleStream#spliterator}} —— 获取底层分割迭代器
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
