---
title: CONTROL
compat: java.lang.Character#CONTROL
---

# CONTROL

```java
public static final byte CONTROL
```

## 描述

Unicode 通用类别 `Cc`（Control，控制字符）的类别常量。换行符 `\n`、制表符 `\t`、空字符 `\u0000` 等不可打印的控制字符属于这一类，`Character.getType(char)` 对它们返回这个值。

## 字段值

类型 `byte`，值为 `15`，表示通用类别 `Cc`。控制字符不是空白字符的同义词：例如 `\n` 同时满足 `Character.isWhitespace('\n')` 与 `Character.isISOControl('\n')`。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#control-basic -->
```java
char cc = '\n';
System.out.println("CONTROL = " + Character.CONTROL);
// => CONTROL = 15
System.out.println(String.format("U+%04X 的 getType = ", (int) cc) + Character.getType(cc));
// => U+000A 的 getType = 15
System.out.println("getType('\\n') == CONTROL -> " + (Character.getType(cc) == Character.CONTROL));
// => getType('\n') == CONTROL -> true
System.out.println("'A' 的 getType = " + Character.getType('A')
        + "，是 Cc -> " + (Character.getType('A') == Character.CONTROL));
// => 'A' 的 getType = 1，是 Cc -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#CONTROL}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#isISOControl}}：判断字符是否为 ISO 控制字符
- [`Character`](../index.md)：这个类型的全部成员
