---
title: empty()
compat: java.util.OptionalDouble#empty
---

# empty()

```java
public static OptionalDouble empty()
```

## 描述

`OptionalDouble` 的 **`empty`** 返回一个不含任何值的实例，代表「确实没有 `double` 值」这一结果。空值不等于 `0.0`，也不等于 `NaN`：它是单独的一种状态。

判空请用 {{Jref java.util.OptionalDouble#isPresent}}，不要拿实例跟 `OptionalDouble.empty()` 做 `==` 比较：实现上通常会复用同一个空实例，但规范没有保证它是单例。

## 返回值

返回一个空的 `OptionalDouble`，`isPresent()` 对它返回 `false`，取值方法（如 `getAsDouble()`）会抛异常。

## 示例

**空实例的状态与取值**

<!-- doctest java/util/OptionalDouble/OptionalDoubleOps.java#empty -->
```java
OptionalDouble emptyA = OptionalDouble.empty();
OptionalDouble emptyB = OptionalDouble.empty();
System.out.println("isPresent: " + emptyA.isPresent());
// => isPresent: false
System.out.println("两个 empty 用 equals 比较: " + emptyA.equals(emptyB));
// => 两个 empty 用 equals 比较: true
String gotEmpty;
try {
    gotEmpty = "getAsDouble: " + emptyA.getAsDouble();
} catch (NoSuchElementException e) {
    gotEmpty = "getAsDouble 抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage();
}
System.out.println(gotEmpty);
// => getAsDouble 抛 NoSuchElementException，消息: No value present
```
<!-- /doctest -->

**用 equals 比较空实例**

两个空实例用 `equals` 判断是相等的；再用 `isPresent()` 确认状态即可。

## 版本兼容性

{{Compat java.util.OptionalDouble#empty}}

## 参见

- {{Jref java.util.OptionalDouble#isPresent}} —— 推荐的判空方式
- {{Jref java.util.OptionalDouble#of}} —— 有值时创建实例
- {{Jref java.util.OptionalDouble#orElse}} —— 空实例上取默认值
- [`OptionalDouble`](../index.md) —— 这个类型的全部成员
