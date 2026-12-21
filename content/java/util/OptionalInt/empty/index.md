---
title: empty()
compat: java.util.OptionalInt#empty
---

# empty()

```java
public static OptionalInt empty()
```

## 描述

`OptionalInt` 的 **`empty`** 返回一个不含任何值的实例，代表「确实没有 `int` 值」这一结果。空值不等于 `0`：它是单独的一种状态。

判空请用 {{Jref java.util.OptionalInt#isPresent}}，不要拿实例跟 `OptionalInt.empty()` 做 `==` 比较：实现上通常会复用同一个空实例，但规范没有保证它是单例。

## 返回值

返回一个空的 `OptionalInt`，`isPresent()` 对它返回 `false`，取值方法（如 `getAsInt()`）会抛异常。

## 示例

**空实例的状态与取值**

<!-- doctest java/util/OptionalInt/OptionalIntOps.java#empty -->
```java
OptionalInt emptyA = OptionalInt.empty();
OptionalInt emptyB = OptionalInt.empty();
System.out.println("isPresent: " + emptyA.isPresent());
// => isPresent: false
System.out.println("两个 empty 用 equals 比较: " + emptyA.equals(emptyB));
// => 两个 empty 用 equals 比较: true
String gotEmpty;
try {
    gotEmpty = "getAsInt: " + emptyA.getAsInt();
} catch (NoSuchElementException e) {
    gotEmpty = "getAsInt 抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage();
}
System.out.println(gotEmpty);
// => getAsInt 抛 NoSuchElementException，消息: No value present
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalInt#empty}}

## 参见

- {{Jref java.util.OptionalInt#isPresent}} —— 推荐的判空方式
- {{Jref java.util.OptionalInt#of}} —— 有值时创建实例
- {{Jref java.util.OptionalInt#orElse}} —— 空实例上取默认值
- [`OptionalInt`](../index.md) —— 这个类型的全部成员
