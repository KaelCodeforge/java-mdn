---
title: getAsLong()
compat: java.util.OptionalLong#getAsLong
---

# getAsLong()

```java
public long getAsLong()
```

## 描述

`OptionalLong` 的 **`getAsLong`** 返回实例保存的 `long` 值；如果实例是空的，则抛出 `NoSuchElementException`。

它是 `OptionalLong` 的取值方法，调用前应当用 {{Jref java.util.OptionalLong#isPresent}} 确认有值，或者改用带兜底逻辑的 {{Jref java.util.OptionalLong#orElse}}、{{Jref java.util.OptionalLong#orElseGet}}、{{Jref java.util.OptionalLong#orElseThrow}}。

## 返回值

有值时返回实例保存的 `long` 原始值（没有装箱）。空实例不返回，直接抛出 `NoSuchElementException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 实例不含值（空实例） | `NoSuchElementException` |

## 示例

**有值返回值，空实例抛异常**

<!-- doctest java/util/OptionalLong/OptionalLongOps.java#get-as-long -->
```java
OptionalLong getPresent = OptionalLong.of(3L);
System.out.println("有值: " + getPresent.getAsLong());
// => 有值: 3
OptionalLong getMissing = OptionalLong.empty();
String gotGet;
try {
    gotGet = "返回: " + getMissing.getAsLong();
} catch (NoSuchElementException e) {
    gotGet = "空时抛 " + e.getClass().getName() + "，消息: " + e.getMessage();
}
System.out.println(gotGet);
// => 空时抛 java.util.NoSuchElementException，消息: No value present
```
<!-- /doctest -->

空实例抛出的 `NoSuchElementException` 消息是 `No value present`。

## 版本兼容性

{{Compat java.util.OptionalLong#getAsLong}}

## 参见

- {{Jref java.util.OptionalLong#isPresent}} —— 取值前先判断
- {{Jref java.util.OptionalLong#orElse}} —— 空值时给默认值
- {{Jref java.util.OptionalLong#orElseThrow}} —— 空值时抛自定义异常
- [`OptionalLong`](../index.md) —— 这个类型的全部成员
