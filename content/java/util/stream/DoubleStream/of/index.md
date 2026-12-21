---
title: of()
compat: java.util.stream.DoubleStream#of
---

# of()

```java
public static DoubleStream of(double value)
public static DoubleStream of(double[] values)
```

## 描述

`DoubleStream` 的 **`of`** 是静态工厂方法，用给定的元素创建一个顺序的 `DoubleStream`，共 2 个重载：

- `of(double value)`：传单个值创建流。
- `of(double[] values)`：传一组值（数组或可变参数）创建流。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>单元素流中唯一的一个元素。</dd>
<dt><code>values</code></dt>
<dd>新流的元素数组；按数组下标顺序依次成为流的元素。</dd>
</dl>

## 返回值

单元素重载返回只含一个元素的顺序 `DoubleStream`；数组重载返回一个包含指定元素的新的顺序 `DoubleStream`。两者都是顺序流（`isParallel()` 为 `false`）；数组为空时得到空流。

## 示例

**单元素、数组与空数组**

<!-- doctest java/util/stream/DoubleStream/DoubleStreamJob027.java#of-basic -->
```java
System.out.println("单个元素: " + Arrays.toString(DoubleStream.of(2.5).toArray()));
// => 单个元素: [2.5]
System.out.println("数组元素: " + Arrays.toString(DoubleStream.of(new double[] {1.5, 2.5, 3.5}).toArray()));
// => 数组元素: [1.5, 2.5, 3.5]
System.out.println("空数组: " + Arrays.toString(DoubleStream.of(new double[0]).toArray()));
// => 空数组: []
System.out.println("of 返回顺序流: " + !DoubleStream.of(1.0, 2.0).isParallel());
// => of 返回顺序流: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.DoubleStream#of-double, java.util.stream.DoubleStream#of-double-2}}

## 参见

- {{Jref java.util.stream.DoubleStream#empty}} —— 空流
- {{Jref java.util.stream.DoubleStream#builder}} —— 逐个添加元素构建流
- {{Jref java.util.stream.DoubleStream#concat}} —— 拼接两个流
- [`DoubleStream`](../index.md) —— 这个类型的全部成员
