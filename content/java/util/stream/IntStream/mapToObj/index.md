---
title: mapToObj()
compat: java.util.stream.IntStream#mapToObj
---

# mapToObj()

```java
public abstract Stream<U> mapToObj(java.util.function.IntFunction<? extends U> mapper)
```

## 描述

`IntStream` 的 **`mapToObj(IntFunction<? extends U>)`** 把每个 `int` 元素映射成一个对象，得到对象流 `Stream<U>`。它是**无状态的中间操作**，用来从基本类型流切换到引用类型流。

类型参数 `U` 没有写在调用处，由赋值目标或后续操作推断。如果只是想装箱成 `Integer`，也可以直接用 `boxed()`；`mapToObj` 的优势是能同时完成任意变换。

## 参数

<dl class="api-list">
<dt><code>mapper</code></dt>
<dd>应用到每个元素上的函数（<code>IntFunction&lt;? extends U&gt;</code>），接收 <code>int</code>、返回 <code>U</code> 的对象，应当无状态、不干扰。</dd>
</dl>

## 返回值

返回类型为 `Stream<U>` 的延迟流，元素类型 `U` 由 `mapper` 的返回类型决定。常见返回值是装箱的 `Integer`（如 `Integer::valueOf`）、`String` 或自定义对象。

## 示例

<!-- doctest java/util/stream/IntStream/IntStreamJob24.java#mapToObj-basic -->
```java
List<String> labels = IntStream.rangeClosed(1, 3).mapToObj(i -> "第" + i + "个").collect(Collectors.toList());
System.out.println("拼标签: " + labels);
// => 拼标签: [第1个, 第2个, 第3个]
System.out.println("装箱成 Integer: " + IntStream.of(1, 2, 3).mapToObj(Integer::valueOf).collect(Collectors.toList()));
// => 装箱成 Integer: [1, 2, 3]
System.out.println("空流: " + IntStream.empty().mapToObj(i -> "x").collect(Collectors.toList()));
// => 空流: []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.IntStream#mapToObj}}

## 参见

- {{Jref java.util.stream.IntStream#boxed}}：只装箱成 `Integer`
- {{Jref java.util.stream.IntStream#map}}：映射后仍是 `int` 流
- {{Jref java.util.stream.IntStream#flatMap}}：映射成 `IntStream` 再摊平
- [`IntStream`](../index.md)：这个类型的全部成员
