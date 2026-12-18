---
title: getAsInt()
compat: java.util.OptionalInt#getAsInt
---

# getAsInt()

```java
public int getAsInt()
```

## 描述

`OptionalInt` 的 **`getAsInt`** 取出实例里保存的 `int` 值；如果它是空实例，则抛 `NoSuchElementException`。

调用前不确定是否为空时，先用 `isPresent()` 判断，或者改用 `orElse` 给默认值、用 `orElseThrow` 抛出自定义的异常。

## 返回值

有值时返回实例持有的 `int` 值（基本类型，不经过 `Integer` 装箱）。空实例不返回值，而是抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 空实例（没有值存在） | `NoSuchElementException` |

## 示例

**有值时取值，空值时抛异常**

<!-- doctest java/util/OptionalInt/OptionalIntOps.java#get-as-int -->
```java
OptionalInt getPresent = OptionalInt.of(13);
System.out.println("有值: " + getPresent.getAsInt());
// => 有值: 13
OptionalInt getMissing = OptionalInt.empty();
String gotGet;
try {
    gotGet = "返回: " + getMissing.getAsInt();
} catch (NoSuchElementException e) {
    gotGet = "空时抛 " + e.getClass().getName() + "，消息: " + e.getMessage();
}
System.out.println(gotGet);
// => 空时抛 java.util.NoSuchElementException，消息: No value present
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.OptionalInt#getAsInt}}

## 参见

- {{Jref java.util.OptionalInt#isPresent}} —— 取值前先判断
- {{Jref java.util.OptionalInt#orElse}} —— 空值时给默认值而不是抛异常
- {{Jref java.util.OptionalInt#orElseThrow}} —— 空值时抛自定义异常
- [`OptionalInt`](../index.md) —— 这个类型的全部成员
