---
title: get()
compat: java.util.Optional#get
---

# get()

```java
public T get()
```

## 描述

`Optional` 的 **`get`** 在有值时返回其中包含的值，否则抛出 `NoSuchElementException`。

只有确定 `Optional` 非空时才适合调用 `get`；否则应先判断或使用带默认值的 {{Jref java.util.Optional#orElse}}。想在没有值时自定义异常类型，可用 {{Jref java.util.Optional#orElseThrow}}。

## 返回值

返回其中包含的非 `null` 值（就是创建时存入的引用本身）；没有值时不会返回，而是抛异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 没有值 | `NoSuchElementException`（消息 `No value present`） |

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#get-basic -->
```java
Optional<String> getPresent = Optional.of("有值");
System.out.println("get() = " + getPresent.get());
// => get() = 有值
Optional<String> getEmpty = Optional.<String>empty();
try {
    getEmpty.get();
} catch (NoSuchElementException e) {
    System.out.println("空 Optional 调 get() 抛 " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 空 Optional 调 get() 抛 NoSuchElementException: No value present
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#get}}

## 参见

- {{Jref java.util.Optional#isPresent}} —— 先判断再取值
- {{Jref java.util.Optional#orElse}} —— 空时给默认值
- {{Jref java.util.Optional#orElseThrow}} —— 空时抛指定异常
- [`Optional`](../index.md) —— 这个类型的全部成员
