---
title: CONNECTOR_PUNCTUATION
compat: java.lang.Character#CONNECTOR_PUNCTUATION
---

# CONNECTOR_PUNCTUATION

```java
public static final byte CONNECTOR_PUNCTUATION
```

## 描述

Unicode 通用类别 `Pc`（Punctuation, connector，连接标点）的类别常量。下划线 `_` 就属于这一类，`Character.getType('_')` 返回这个值。

## 字段值

类型 `byte`，值为 `23`，表示通用类别 `Pc`。

## 示例

<!-- doctest java/lang/Character/CharacterConstants.java#connector-punctuation-basic -->
```java
char pc = '_';
System.out.println("CONNECTOR_PUNCTUATION = " + Character.CONNECTOR_PUNCTUATION);
// => CONNECTOR_PUNCTUATION = 23
System.out.println("'_' 的 getType = " + Character.getType(pc));
// => '_' 的 getType = 23
System.out.println("getType('_') == CONNECTOR_PUNCTUATION -> "
        + (Character.getType(pc) == Character.CONNECTOR_PUNCTUATION));
// => getType('_') == CONNECTOR_PUNCTUATION -> true
System.out.println("'-' 的 getType = " + Character.getType('-')
        + "，是 Pc -> " + (Character.getType('-') == Character.CONNECTOR_PUNCTUATION));
// => '-' 的 getType = 20，是 Pc -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#CONNECTOR_PUNCTUATION}}

## 参见

- {{Jref java.lang.Character#getType}}：取字符的通用类别，与本常量比较
- {{Jref java.lang.Character#DASH_PUNCTUATION}}：另一类标点：破折号标点
- [`Character`](../index.md)：这个类型的全部成员
