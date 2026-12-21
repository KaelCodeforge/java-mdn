---
title: UNASSIGNED
compat: java.lang.Character#UNASSIGNED
---

# UNASSIGNED

```java
public static final byte UNASSIGNED
```

## 描述

`Character` 的 **`UNASSIGNED`** 是 `byte` 常量，对应 Unicode 通用类别 `Cn`，表示当前 Unicode 版本里尚未分配字符的码点。`getType` 遇到未分配的码点就返回这个值。

## 字段值

类型 `byte`，值 `0`，修饰符 `public static final`，赋值后不可变。它是 `Character` 一系列通用类别常量中最小的一个。

判断一个字符是否未分配，用 `getType(codePoint) == Character.UNASSIGNED`。注意「未分配」说的是码点还没有分配字符，与它落在哪个 Unicode 块无关：`U+0378` 属于 GREEK 块，但仍是未分配码点。

## 示例

<!-- doctest java/lang/Character/CharacterJob003Classification.java#UNASSIGNED-category -->
```java
System.out.println("Character.UNASSIGNED -> " + Character.UNASSIGNED);
// => Character.UNASSIGNED -> 0
System.out.println("getType(0x0378) == UNASSIGNED -> "
        + (Character.getType(0x0378) == Character.UNASSIGNED));
// => getType(0x0378) == UNASSIGNED -> true
System.out.println("getType('A') == UNASSIGNED    -> "
        + (Character.getType('A') == Character.UNASSIGNED));
// => getType('A') == UNASSIGNED    -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#UNASSIGNED}}

## 参见

- {{Jref java.lang.Character#getType}} —— 查询码点的通用类别
- {{Jref java.lang.Character#isDefined}} —— 判断码点是否已分配字符
- [`Character`](../index.md) —— 这个类型的全部成员
