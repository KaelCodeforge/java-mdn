---
title: getAsDouble()
compat: java.util.OptionalDouble#getAsDouble
---

# getAsDouble()

```java
public double getAsDouble()
```

## 描述

`OptionalDouble` 的 **`getAsDouble`** 取出实例里保存的 `double` 值；如果它是空实例，则抛 `NoSuchElementException`。

调用前不确定是否为空时，先用 `isPresent()` 判断，或者改用 `orElse` 给默认值、用 `orElseThrow` 抛出自定义的异常。

## 返回值

有值时返回实例持有的 `double` 值（基本类型，不经过 `Double` 装箱）。空实例不返回值，而是抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 空实例（没有值存在） | `NoSuchElementException` |

## 示例

**有值时取值，空值时抛异常**

<!-- doctest java/util/OptionalDouble/OptionalDoubleOps.java#get-as-double -->
```java
OptionalDouble getPresent = OptionalDouble.of(3.25);
System.out.println("有值: " + getPresent.getAsDouble());
// => 有值: 3.25
OptionalDouble getMissing = OptionalDouble.empty();
String gotGet;
try {
    gotGet = "返回: " + getMissing.getAsDouble();
} catch (NoSuchElementException e) {
    gotGet = "空时抛 " + e.getClass().getName() + "，消息: " + e.getMessage();
}
System.out.println(gotGet);
// => 空时抛 java.util.NoSuchElementException，消息: No value present
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalDouble#getAsDouble}}

## 参见

- {{Jref java.util.OptionalDouble#isPresent}} —— 取值前先判断
- {{Jref java.util.OptionalDouble#orElse}} —— 空值时给默认值而不是抛异常
- {{Jref java.util.OptionalDouble#orElseThrow}} —— 空值时抛自定义异常
- [`OptionalDouble`](../index.md) —— 这个类型的全部成员
