---
title: String.isEmpty()
compat: java.lang.String#isEmpty
---

# String.isEmpty()

`String` 的 **`isEmpty()`** 方法判断字符串是不是空串：当且仅当长度为 0 时返回 `true`。

## 语法

```java
public boolean isEmpty()
```

### 返回值

长度为 0 返回 `true`，否则返回 `false`。语义严格等于 `length() == 0`；无参数，不抛异常。

## 描述

这是最省事的"有没有内容"判空方式，比 `s.length() == 0` 更表意，性能一样（都是一次长度比较）。Java 6 才加入 `String`，在此之前只能写 `length() == 0`——在 Java 8 项目里可以放心用。

几处容易混的地方：

- **空串不等于空白串**。`""` 是空串，`" "`、`"\t\n"` 不是，`isEmpty()` 对它们返回 `false`。要判断"是不是全空白"，Java 8 里写 `s.trim().isEmpty()`；`isBlank()` 是 Java 11 才有的方法，Java 8 里没有。
- **不能对 `null` 调用**。"没传值"和"传了空串"是两件事，`s == null` 要先判，否则 `isEmpty()` 会抛 `NullPointerException`。常见写法是 `s == null || s.isEmpty()`。
- **返回值是布尔，不是长度**。想知道具体长度用 {{Jref java.lang.String#length}}。
- **`String.isEmpty()` 与集合的 `isEmpty()` 同名同义**，但二者没有继承关系，只是约定一致。

## 示例

### 空串、空白串与普通字符串

<!-- doctest java/lang/String/CharAccess.java#isEmpty-basic -->
```java
String e = "";
String space = " ";
String zero = "0";
System.out.println("\"\".isEmpty()  -> " + e.isEmpty());
// => "".isEmpty()  -> true
System.out.println("\" \".isEmpty() -> " + space.isEmpty());
// => " ".isEmpty() -> false
System.out.println("\"0\".isEmpty() -> " + zero.isEmpty());
// => "0".isEmpty() -> false
System.out.println("\"\".length() == 0 -> " + (e.length() == 0) + "（两者等价）");
// => "".length() == 0 -> true（两者等价）
```
<!-- /doctest -->

### 空白串不是空串

<!-- doctest java/lang/String/CharAccess.java#isEmpty-blank -->
```java
String blank = " \t\n";
System.out.println("空白串.isEmpty()   -> " + blank.isEmpty());
// => 空白串.isEmpty()   -> false
System.out.println("空白串.length()    -> " + blank.length());
// => 空白串.length()    -> 3
System.out.println("trim().isEmpty()   -> " + blank.trim().isEmpty());
// => trim().isEmpty()   -> true
System.out.println("空白串.equals(\"\")  -> " + blank.equals("") + "（也不是空串）");
// => 空白串.equals("")  -> false（也不是空串）
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#isEmpty}}

## 参见

- {{Jref java.lang.String#length}} —— 返回代码单元个数，`isEmpty()` 等价于它为 0
- {{Jref java.lang.String#trim}} —— 去掉首尾空白后再判空
- {{Jref java.lang.String#isBlank}} —— 直接判断"是否全空白"，Java 8 里没有它
