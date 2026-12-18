---
title: mapToObj()
compat: java.util.stream.LongStream#mapToObj
---

# mapToObj()

```java
public abstract Stream<U> mapToObj(java.util.function.LongFunction<? extends U> mapper)
```

## 描述

`mapToObj` 返回一个对象值的结果流 `Stream<U>`，其元素是把给定函数 `mapper` 应用到当前流每个 `long` 元素后的结果。这是一个中间操作，也是把原始类型流转换为引用类型流的途径。

类型参数 `U` 是新流的元素类型，由映射函数的返回类型确定；`mapper` 可以返回 `U` 的任意子类型。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>无干扰、无状态的函数（<code>LongFunction&lt;? extends U&gt;</code>），接收一个 <code>long</code> 元素并产生一个新的流元素。</dd>
</dl>

## 返回值

返回一个新的 `Stream<U>`，元素个数和顺序与原流一致，元素类型是映射函数返回的对象类型 `U`。原流不会被修改。

## 示例

<!-- doctest java/util/stream/LongStream/LongStreamJob026.java#mapToObj-basic -->
```java
System.out.println("拼标签: " + LongStream.of(1, 2, 3).mapToObj(i -> "第" + i + "项").collect(Collectors.toList()));
// => 拼标签: [第1项, 第2项, 第3项]
System.out.println("装箱成 Long: " + LongStream.of(1, 2).mapToObj(Long::valueOf).collect(Collectors.toList()));
// => 装箱成 Long: [1, 2]
System.out.println("空流: " + LongStream.empty().mapToObj(i -> "x").collect(Collectors.toList()));
// => 空流: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.LongStream#mapToObj}}

## 参见

- {{Jref java.util.stream.LongStream#boxed}}：只做装箱，等价于用 <code>Long::valueOf</code> 做 <code>mapToObj</code>
- {{Jref java.util.stream.LongStream#map}}：保持 <code>long</code> 类型的映射
- [`LongStream`](../index.md) —— 这个类型的全部成员
