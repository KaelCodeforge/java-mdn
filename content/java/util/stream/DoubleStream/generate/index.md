---
title: generate()
compat: java.util.stream.DoubleStream#generate
---

# generate()

```java
public static DoubleStream generate(java.util.function.DoubleSupplier supplier)
```

## 描述

`generate` 返回一个无限的顺序无序流，每个元素都由给定的 `DoubleSupplier` 生成。它适用于生成常量流、随机元素流等场景；必须配合 `limit` 等短路操作或按条件截断的操作使用。

## 参数

<dl class="api-list">
<dt><code>supplier</code></dt>
<dd>生成元素的函数（<code>DoubleSupplier</code>），每需要一个元素就被调用一次；若函数有状态，并行时会共享该状态，需注意线程安全。</dd>
</dl>

## 返回值

返回一个新的无限顺序无序 `DoubleStream`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `supplier` 为 `null` | `NullPointerException` |

生成的流是无序的，不要依赖 `findFirst`、`forEachOrdered` 等与顺序相关的操作得到可预测的元素。需要按递推公式生成元素时用 `iterate`。

## 示例

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#generate-basic -->
```java
System.out.println("常量: " + Arrays.toString(DoubleStream.generate(() -> 1.5).limit(3).toArray()));
// => 常量: [1.5, 1.5, 1.5]
long[] state = {1};
System.out.println("状态递推: " + Arrays.toString(DoubleStream.generate(() -> state[0]++).limit(4).toArray()));
// => 状态递推: [1.0, 2.0, 3.0, 4.0]
```
<!-- /doctest -->

**传入 null**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob026.java#generate-null -->
```java
try {
    DoubleStream.generate(null);
} catch (NullPointerException ex) {
    System.out.println("generate(null) -> " + ex.getClass().getSimpleName());
// => generate(null) -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#generate}}

## 参见

- {{Jref java.util.stream.DoubleStream#iterate}}：按递推函数生成无限有序流
- {{Jref java.util.stream.DoubleStream#limit}}：截断无限流
- {{Jref java.util.stream.DoubleStream#of}}：按给定元素创建有限流
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
