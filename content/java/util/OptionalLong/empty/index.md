---
title: empty()
compat: java.util.OptionalLong#empty
---

# empty()

```java
public static OptionalLong empty()
```

## 描述

`OptionalLong` 的 **`empty`** 静态工厂返回一个不含值的空实例：它表示「没有 `long` 值」这一结果本身，而不是某个特殊数值。

不要用 `==` 去和某个 `empty()` 返回值比较来判断「有没有值」：规范并不保证空实例是同一个单例对象，请用 `isPresent()` 判断。

## 返回值

返回一个空的 `OptionalLong` 实例：`isPresent()` 为 `false`，`getAsLong()` 会抛 `NoSuchElementException`，`orElse` 一类兜底方法会生效。

## 示例

**空实例的取值、比较与缺失时的取值行为**

<!-- doctest java/util/OptionalLong/OptionalLongOps.java#empty -->
```java
OptionalLong emptyA = OptionalLong.empty();
OptionalLong emptyB = OptionalLong.empty();
System.out.println("isPresent: " + emptyA.isPresent());
// => isPresent: false
System.out.println("两个 empty 用 equals 比较: " + emptyA.equals(emptyB));
// => 两个 empty 用 equals 比较: true
String gotEmpty;
try {
    gotEmpty = "getAsLong: " + emptyA.getAsLong();
} catch (NoSuchElementException e) {
    gotEmpty = "getAsLong 抛 " + e.getClass().getSimpleName() + "，消息: " + e.getMessage();
}
System.out.println(gotEmpty);
// => getAsLong 抛 NoSuchElementException，消息: No value present
```
<!-- /doctest -->

两个 `empty()` 用 `equals` 比较是相等的；空实例上直接 `getAsLong()` 会抛 `NoSuchElementException`，消息为 `No value present`。

## 版本兼容性

{{Compat java.util.OptionalLong#empty}}

## 参见

- {{Jref java.util.OptionalLong#of}} —— 创建有值实例
- {{Jref java.util.OptionalLong#isPresent}} —— 判断有没有值
- {{Jref java.util.OptionalLong#orElse}} —— 空实例上取默认值
- [`OptionalLong`](../index.md) —— 这个类型的全部成员
