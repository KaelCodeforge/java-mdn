---
title: empty()
compat: java.util.Optional#empty
---

# empty()

```java
public static Optional<T> empty()
```

## 描述

`Optional` 的静态方法 **`empty`** 返回一个不包含任何值的空 `Optional` 实例。

需要一个「明确没有值」的占位对象时用它，例如方法没有找到结果时返回 `Optional.empty()`。不要用 `==` 去和 `Optional.empty()` 的实例比较来判断某个 `Optional` 是否为空：规范并不保证每次返回的都是同一个单例，应该用 {{Jref java.util.Optional#isPresent}} 或 `equals` 判断。

## 返回值

返回一个空的 `Optional<T>`，其中没有值：`isPresent()` 为 `false`，`get()` 会抛 `NoSuchElementException`。泛型参数 `<T>` 由调用处的目标类型推断，例如 `Optional.<String>empty()`。

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#empty -->
```java
Optional<String> emptyOpt = Optional.<String>empty();
System.out.println("isPresent = " + emptyOpt.isPresent());
// => isPresent = false
System.out.println("equals(Optional.empty()) = " + emptyOpt.equals(Optional.<String>empty()));
// => equals(Optional.empty()) = true
try {
    emptyOpt.get();
} catch (NoSuchElementException e) {
    System.out.println("empty.get() 抛 " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => empty.get() 抛 NoSuchElementException: No value present
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#empty}}

## 参见

- {{Jref java.util.Optional#ofNullable}} —— 传入的值可能为 `null` 时使用
- {{Jref java.util.Optional#isPresent}} —— 判断是否有值
- [`Optional`](../index.md) —— 这个类型的全部成员
