---
title: UnicodeScript
compat: java.lang.Character#UnicodeScript
---

# UnicodeScript

`Character` 的嵌套枚举 **`UnicodeScript`** 表示 Unicode 规范里的文字系统（script）：每个字符都恰好归属于一个文字系统，要么是某个具体文字（如 `LATIN`、`HAN`、`GREEK`），要么是 `INHERITED`、`COMMON` 或 `UNKNOWN` 这三个特殊值之一。

## 语法

```java
public static final enum UnicodeScript
```

## 描述

`UnicodeScript` 是 `Character` 声明的静态枚举，枚举常量对应 Unicode 标准附件 #24（Unicode Standard Annex #24: Script Names）定义的一组字符子集：

- `COMMON`：通用符号、数字、标点等不属于某个具体文字系统的字符。
- `INHERITED`：通常需要继承前一个字符的文字属性（例如组合音标）。
- `UNKNOWN`：未分配或无文字属性的字符。
- 具体文字常量，例如 `LATIN`、`GREEK`、`HAN`。

枚举提供静态查询方法：

- `of(int codePoint)`：返回码点所属的文字系统常量；码点是未分配的字符时返回 `UNKNOWN`；码点不是合法 Unicode 码点（小于 `0` 或大于 `0x10FFFF`）时抛 `IllegalArgumentException`。
- `forName(String scriptName)`：按文字系统名称或别名返回常量，忽略大小写（使用 `en_US` 的大小写规则，因此 `"Han"`、`"Hani"` 都能取到 `HAN`）；名字无效抛 `IllegalArgumentException`，参数为 `null` 抛 `NullPointerException`。
- `values()` 与 `valueOf(String)` 是枚举自带的标准方法。

与 `UnicodeBlock` 的区别：块是按码点区间划分的物理分组，文字系统按字符的书写体系归属；一个块里可能包含属于不同文字系统的字符。

## 示例

**按码点查文字系统**

<!-- doctest java/lang/Character/CharacterJob003Nested.java#UnicodeScript-of -->
```java
System.out.println("UnicodeScript.of('A')   -> " + Character.UnicodeScript.of('A'));
// => UnicodeScript.of('A')   -> LATIN
System.out.println("UnicodeScript.of('中')   -> " + Character.UnicodeScript.of('中'));
// => UnicodeScript.of('中')   -> HAN
System.out.println("UnicodeScript.of('0')   -> " + Character.UnicodeScript.of('0'));
// => UnicodeScript.of('0')   -> COMMON
System.out.println("UnicodeScript.of('\\u03B1') -> " + Character.UnicodeScript.of('\u03B1'));
// => UnicodeScript.of('\u03B1') -> GREEK
System.out.println("UnicodeScript.of(0x0378) -> " + Character.UnicodeScript.of(0x0378));
// => UnicodeScript.of(0x0378) -> UNKNOWN
System.out.println("of('中') == HAN -> "
        + (Character.UnicodeScript.of('中') == Character.UnicodeScript.HAN));
// => of('中') == HAN -> true
try {
    Character.UnicodeScript.of(-1);
} catch (IllegalArgumentException ex) {
    System.out.println("of(-1) -> " + ex.getClass().getName());
// => of(-1) -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

**按名称或别名查枚举常量**

<!-- doctest java/lang/Character/CharacterJob003Nested.java#UnicodeScript-forName -->
```java
System.out.println("forName(\"Han\")  -> " + Character.UnicodeScript.forName("Han"));
// => forName("Han")  -> HAN
System.out.println("forName(\"Hani\") -> " + Character.UnicodeScript.forName("Hani"));
// => forName("Hani") -> HAN
System.out.println("forName(\"latn\") -> " + Character.UnicodeScript.forName("latn"));
// => forName("latn") -> LATIN
try {
    Character.UnicodeScript.forName("NoSuchScript");
} catch (IllegalArgumentException ex) {
    System.out.println("forName(未知名字) -> " + ex.getClass().getName());
// => forName(未知名字) -> java.lang.IllegalArgumentException
}
try {
    Character.UnicodeScript.forName(null);
} catch (NullPointerException ex) {
    System.out.println("forName(null) -> " + ex.getClass().getName());
// => forName(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#UnicodeScript}}

## 参见

- {{Jref java.lang.Character#UnicodeBlock}} —— 按码点区间划分的 Unicode 字符块
- {{Jref java.lang.Character#getType}} —— 查询码点的 Unicode 通用类别
- {{Jref java.lang.Character#getName}} —— 查询字符的 Unicode 名称
- [`Character`](../index.md) —— 这个类型的全部成员
