---
title: getInteger()
compat: java.lang.Integer#getInteger
---

# getInteger()

```java
public static Integer getInteger(String name)
public static Integer getInteger(String name, int value)
public static Integer getInteger(String name, Integer value)
```

## 描述

读**系统属性**里的整数值，有三个重载：只有名字、带 `int` 默认值、带 `Integer` 默认值。属性不存在或不是数字时按默认值走（无默认版返回 `null`）。

它读的是 `System.getProperties()` 里的数，**只认十进制**，属性值是 `0x1f` 也不认（这不是 `decode`）。

## 参数

`name` —— 属性名；`value` —— 属性缺省或解析失败时返回的默认值。

## 返回值

- `getInteger(String name)`：属性存在且是合法十进制整数时，返回属性值对应的 `Integer`；否则返回 `null`。
- `getInteger(String name, int value)` 与 `getInteger(String name, Integer value)`：属性存在且是合法十进制整数时，返回属性值对应的 `Integer`；否则返回传入的默认值 `value`。

## 示例

<!-- doctest java/lang/Integer/IntegerParse.java#getinteger -->
```java
System.setProperty("java-mdn.port", "2048");
System.setProperty("java-mdn.bad", "八零端口");
System.out.println("读存在的属性：" + Integer.getInteger("java-mdn.port"));
// => 读存在的属性：2048
System.out.println("读不存在的属性：" + Integer.getInteger("java-mdn.nope"));
// => 读不存在的属性：null
System.out.println("属性不是数字：" + Integer.getInteger("java-mdn.bad"));
// => 属性不是数字：null
System.out.println("不存在时用 int 默认值：" + Integer.getInteger("java-mdn.nope", 80));
// => 不存在时用 int 默认值：80
System.out.println("不是数字时用 Integer 默认值：" + Integer.getInteger("java-mdn.bad", Integer.valueOf(81)));
// => 不是数字时用 Integer 默认值：81
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#getInteger-String, java.lang.Integer#getInteger-String-Integer, java.lang.Integer#getInteger-String-int}}
