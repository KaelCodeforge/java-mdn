---
title: of()
compat: java.util.stream.Stream#of
---

# of()

```java
public static Stream<T> of(T value)
public static Stream<T> of(T[] values)
```

## 描述

`Stream` 的静态工厂方法 **`of`** 用现成的元素直接创建一条顺序流：单参数重载创建只含一个元素的流，可变参数重载按给定顺序创建包含多个元素的流。

两条重载都是静态方法，不需要先有流；它们创建的是**顺序**（sequential）流，元素顺序就是参数给出的顺序。

可变参数重载调用时也可以直接传入一个数组：数组的每个元素会成为流中的元素（而不是把整个数组当作单个元素）。不传任何元素调用 `Stream.of()` 会得到空流，此时类型参数需要显式给出，例如 `Stream.<String>of()`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>单元素重载的唯一元素，会成为一个只含该元素的流的唯一元素。</dd>
<dt><code>values</code></dt>
<dd>可变参数重载的元素列表，按传入顺序依次成为新流的元素；传入数组时取数组元素，不传时表示没有元素。</dd>
</dl>

## 返回值

两条重载都返回新的顺序流 `Stream<T>`：

- `of(T value)` 返回只含 `value` 这一个元素的单元素流。
- `of(T... values)` 返回按给定顺序包含 `values` 中所有元素的流；没有传入元素时返回空流。

返回的是新建的流，不与任何集合共享，也不修改传入的数组本身。

## 示例

**单元素重载**

<!-- doctest java/util/stream/Stream/StreamJob034.java#of-single -->
```java
Stream<String> single = Stream.of("only");
System.out.println("count -> " + single.count());
// => count -> 1
System.out.println("元素  -> " + Stream.of("only").collect(Collectors.toList()));
// => 元素  -> [only]
```
<!-- /doctest -->

**可变参数重载**

<!-- doctest java/util/stream/Stream/StreamJob034.java#of-varargs -->
```java
String[] arr = {"a", "b", "c"};
System.out.println("varargs 数组 -> " + Stream.of(arr).collect(Collectors.toList()));
// => varargs 数组 -> [a, b, c]
System.out.println("count        -> " + Stream.of(1, 2, 3, 4).count());
// => count        -> 4
System.out.println("空 varargs   -> " + Stream.<String>of().collect(Collectors.toList()));
// => 空 varargs   -> []
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#of-T, java.util.stream.Stream#of-T-2}}

## 参见

- {{Jref java.util.stream.Stream#empty}}：创建空流
- {{Jref java.util.stream.Stream#concat}}：拼接两条流
- {{Jref java.util.stream.Stream#builder}}：元素较多时用构建器
- [`Stream`](../index.md)：这个类型的全部成员
