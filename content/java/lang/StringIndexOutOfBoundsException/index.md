---
title: StringIndexOutOfBoundsException
compat: java.lang.StringIndexOutOfBoundsException
---

# StringIndexOutOfBoundsException

**`StringIndexOutOfBoundsException`** 表示 `String` 方法收到了非法下标：下标为负或超出字符串长度范围，部分方法（如 `charAt`）在下标等于字符串长度时也会抛出。

```java
public class StringIndexOutOfBoundsException extends IndexOutOfBoundsException
```

## 描述

javadoc 的说明是：由 `String` 的方法抛出，用来指示下标为负或者大于字符串的长度；对 `charAt` 这类方法，当下标等于字符串长度时同样会抛出。换句话说，**单个字符位置**的合法下标是 `0` 到 `length() - 1`；而对 `substring(beginIndex, endIndex)` 这种左闭右开区间，`endIndex` 允许等于 `length()`，但 `beginIndex` 不能超过 `endIndex`，两端也都不能越界。

**什么时候会触发。** 常见情形包括：对空字符串调用 `charAt(0)`（此时下标 `0` 等于长度 `0`）；用负数下标访问；用 `length()` 作为 `charAt` 的下标（差一错误）；`substring` 的起点或终点越界，或者起点大于终点。`charAt` 与 `substring` 都会在访问前检查边界，非法时抛出这个异常。

**与数组越界的区别：**

| 异常 | 触发条件 |
|---|---|
| `StringIndexOutOfBoundsException` | 字符串方法的字符下标非法 |
| `ArrayIndexOutOfBoundsException` | 数组下标为负或不小于数组长度 |

两者都继承自 `IndexOutOfBoundsException`（再继承 `RuntimeException`），属于非受检异常。需要统一接住数组和字符串的越界错误时，可以捕获 `IndexOutOfBoundsException`。

**怎么处理。** 在调用前用 `length()` 判断边界，例如访问字符前确认 `0 <= index && index < text.length()`，截取子串前确认 `0 <= begin && begin <= end && end <= text.length()`。捕获时把越界下标和字符串长度一起记下来，便于定位调用方的边界计算问题。

**构造对象。** 它有三个构造器：无参、指定详细消息、指定非法下标（自动生成 `String index out of range: 下标` 形式的消息），详见 [`StringIndexOutOfBoundsException(...)`](constructors/)。

## 示例

**`charAt` 使用等于长度的下标**

<!-- doctest java/lang/StringIndexOutOfBoundsException/StringIndexOutOfBoundsExceptionBasics.java#charAt-equals-length -->
```java
String text = "abc";
char atLength = '?';
try {
    atLength = text.charAt(3);
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("charAt(3) -> " + e.getClass().getName());
// => charAt(3) -> java.lang.StringIndexOutOfBoundsException
    System.out.println("是 IndexOutOfBoundsException -> "
            + (e instanceof IndexOutOfBoundsException));
// => 是 IndexOutOfBoundsException -> true
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> String index out of range: 3
}
```
<!-- /doctest -->

**负下标**

<!-- doctest java/lang/StringIndexOutOfBoundsException/StringIndexOutOfBoundsExceptionBasics.java#negative-index -->
```java
String negativeText = "abc";
char atNegative = '?';
try {
    atNegative = negativeText.charAt(-1);
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("charAt(-1) -> " + e.getClass().getSimpleName());
// => charAt(-1) -> StringIndexOutOfBoundsException
    System.out.println("getMessage() -> " + e.getMessage());
// => getMessage() -> String index out of range: -1
}
```
<!-- /doctest -->

**`substring` 越界**

<!-- doctest java/lang/StringIndexOutOfBoundsException/StringIndexOutOfBoundsExceptionBasics.java#substring-out-of-range -->
```java
String sliceText = "abc";
String slice = null;
try {
    slice = sliceText.substring(1, 4);
} catch (StringIndexOutOfBoundsException e) {
    System.out.println("substring(1, 4) -> " + e.getClass().getSimpleName());
// => substring(1, 4) -> StringIndexOutOfBoundsException
    System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
// => 是 RuntimeException -> true
}
```
<!-- /doctest -->

**合法边界**

<!-- doctest java/lang/StringIndexOutOfBoundsException/StringIndexOutOfBoundsExceptionBasics.java#valid-boundary -->
```java
String validText = "abc";
System.out.println("charAt(length - 1) -> " + validText.charAt(validText.length() - 1));
// => charAt(length - 1) -> c
System.out.println("substring(1, 3) -> " + validText.substring(1, 3));
// => substring(1, 3) -> bc
```
<!-- /doctest -->

{{Members java.lang.StringIndexOutOfBoundsException}}

## 版本兼容性

{{Compat java.lang.StringIndexOutOfBoundsException}}

{{MemberCompat java.lang.StringIndexOutOfBoundsException}}

## 参见

- [`StringIndexOutOfBoundsException(...)`](constructors/) —— 3 个构造器的用法与参数
- [`IndexOutOfBoundsException`](../IndexOutOfBoundsException/index.md) —— 直接父类
- [`ArrayIndexOutOfBoundsException`](../ArrayIndexOutOfBoundsException/index.md) —— 数组下标越界时抛出
- {{Jref java.lang.String#charAt}} —— 按下标取单个字符
- {{Jref java.lang.String#substring}} —— 按区间截取子串
- [`java.lang`](../index.md) —— 本包全部类型
