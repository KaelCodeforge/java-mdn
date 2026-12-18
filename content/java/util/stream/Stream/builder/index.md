---
title: builder()
compat: java.util.stream.Stream#builder
---

# builder()

```java
public static Stream.Builder<T> builder()
```

## 描述

`Stream` 的静态方法 **`builder()`** 创建一个新的 `Stream.Builder<T>`。当元素需要逐个计算或按条件添加、事先无法用集合或数组一次性给出时，先用构建器累积元素，再调用 `build()` 生成流。

类型参数通常由调用处的目标类型或显式类型实参（如 `Stream.<String>builder()`）确定。对同一个构建器调用 `build()` 之后，再调用 `add`、`accept` 或 `build` 都会抛 `IllegalStateException`。

## 返回值

返回一个新的、处于构建阶段的 `Stream.Builder<T>`，初始不含元素；每次调用都返回彼此独立的构建器。

## 示例

**逐个添加元素后构建流**

<!-- doctest java/util/stream/Stream/StreamBuilderExtra.java#builder-basic -->
```java
Stream<String> built = Stream.<String>builder().add("a").add("b").add("c").build();
System.out.println("build 后的元素 -> " + built.collect(Collectors.toList()));
// => build 后的元素 -> [a, b, c]
Stream.Builder<String> builder = Stream.builder();
builder.accept("x");
builder.add("y");
System.out.println("accept/add 混用 -> " + builder.build().collect(Collectors.toList()));
// => accept/add 混用 -> [x, y]
```
<!-- /doctest -->

**空构建器与链式调用**

<!-- doctest java/util/stream/Stream/StreamBuilderExtra.java#builder-empty -->
```java
System.out.println("空构建器的元素个数 -> " + Stream.<String>builder().build().count());
// => 空构建器的元素个数 -> 0
```
<!-- /doctest -->

<!-- doctest java/util/stream/Stream/StreamBuilderExtra.java#builder-chain -->
```java
Stream.Builder<Integer> chained = Stream.builder();
System.out.println("add 返回自身 -> " + (chained.add(1) == chained));
// => add 返回自身 -> true
System.out.println("链式添加后 build -> " + chained.add(2).add(3).build().collect(Collectors.toList()));
// => 链式添加后 build -> [1, 2, 3]
```
<!-- /doctest -->

**每次调用返回独立构建器**

<!-- doctest java/util/stream/Stream/StreamBuilderExtra.java#builder-independent -->
```java
Stream.Builder<String> first = Stream.builder();
Stream.Builder<String> second = Stream.builder();
first.add("one");
second.add("two");
System.out.println("first -> " + first.build().collect(Collectors.toList()));
// => first -> [one]
System.out.println("second -> " + second.build().collect(Collectors.toList()));
// => second -> [two]
System.out.println("两次 builder() 得到不同实例 -> " + (first != second));
// => 两次 builder() 得到不同实例 -> true
```
<!-- /doctest -->

**build 之后不能再添加**

<!-- doctest java/util/stream/Stream/StreamBuilderExtra.java#builder-after-build -->
```java
Stream.Builder<String> once = Stream.builder();
once.add("only");
List<String> result = once.build().collect(Collectors.toList());
try {
    once.add("more");
} catch (IllegalStateException e) {
    System.out.println("build 后再 add -> " + e.getClass().getSimpleName());
// => build 后再 add -> IllegalStateException
}
System.out.println("已构建的流不受影响 -> " + result);
// => 已构建的流不受影响 -> [only]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Stream#builder}}

## 参见

- {{Jref java.util.stream.Stream#Builder}}：构建器接口及 `add`、`accept`、`build`
- {{Jref java.util.stream.Stream#of}}：元素已知时直接创建流
- {{Jref java.util.stream.Stream#empty}}：空流
- [`Stream`](../index.md) —— 这个类型的全部成员
