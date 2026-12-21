---
title: valueOf()
compat: java.lang.Integer#valueOf
---

# valueOf()

```java
public static Integer valueOf(int value)
public static Integer valueOf(String string) throws NumberFormatException
public static Integer valueOf(String string, int radix) throws NumberFormatException
```

## 描述

三个重载：`valueOf(int)`（自动装箱走的就是它）、`valueOf(String)` 与 `valueOf(String, int)`（解析规则同 `parseInt`）。**装箱永远走它，不走构造器**。

`valueOf(int)` 的核心价值是**装箱缓存**：`-128 ~ 127` 落在启动时建好的缓存数组里，同值同对象；范围外每次新建。这就是 `==` 比较时真时假的根源——**比较永远用 `equals`**。

## 参数

`value` —— 待装箱的值；`string` —— 数字字符串；`radix` —— 解析进制（`valueOf("ff", 16)` 得 255）。

## 返回值

- `valueOf(int value)`：返回装箱后的 `Integer`；`-128 ~ 127` 从缓存取（同值同对象），范围外每次新建。
- `valueOf(String string)` 与 `valueOf(String string, int radix)`：返回解析并装箱后的 `Integer`，等价于先调用对应 `parseInt` 再装箱。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#valueof -->
```java
Integer c1 = Integer.valueOf(127);
Integer c2 = Integer.valueOf(127);
System.out.println("127 两次装箱同一个对象：" + (c1 == c2));
// => 127 两次装箱同一个对象：true
Integer d1 = Integer.valueOf(1000);
Integer d2 = Integer.valueOf(1000);
System.out.println("1000 两次装箱是两个对象：" + (d1 == d2));
// => 1000 两次装箱是两个对象：false
System.out.println("valueOf(\"ff\", 16) = " + Integer.valueOf("ff", 16));
// => valueOf("ff", 16) = 255
```
<!-- /doctest -->

**参见**：[parseInt()](../parseInt/) —— 只要 `int` 不要对象时，少一层装箱

## 版本兼容性

{{Compat java.lang.Integer#valueOf-String, java.lang.Integer#valueOf-String-int, java.lang.Integer#valueOf-int}}
