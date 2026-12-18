---
title: UnicodeBlock
compat: java.lang.Character#UnicodeBlock
---

# UnicodeBlock

`Character` 的嵌套类 **`UnicodeBlock`** 表示 Unicode 规范里的字符块（block）：每个静态常量（如 `BASIC_LATIN`、`CJK_UNIFIED_IDEOGRAPHS`、`EMOTICONS`）代表一个按码点范围划分的字符集合。

## 语法

```java
public static final class UnicodeBlock extends Character.Subset
```

它是 `Character.Subset` 的子类，由 `Character` 类以静态嵌套类的形式提供，不能继承。每个字符最多属于一个 Unicode 块。

## 描述

Unicode 字符块通常按文字系统或用途把连续的码点分成一段。常见的块可以直接通过 `UnicodeBlock` 的静态常量访问，例如 `Character.UnicodeBlock.BASIC_LATIN`、`Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS`、`Character.UnicodeBlock.EMOTICONS`。

查找码点所属的块用静态方法：

- `of(char)` 与 `of(int codePoint)`：返回包含该字符的 `UnicodeBlock` 常量；如果码点不属于任何已定义的块（块之间的间隙），返回 `null`；传入非法码点（小于 `0` 或大于 `0x10FFFF`）抛 `IllegalArgumentException`。`of(char)` 只能处理 BMP 内的单个 `char`，增补字符用 `of(int)`。
- `forName(String blockName)`：按块名取常量，忽略大小写；名字不存在抛 `IllegalArgumentException`，参数为 `null` 抛 `NullPointerException`。

`toString()` 返回块的标识名（例如 `"BASIC_LATIN"`），`getName` 在字符没有单独 Unicode 名称时会用到这个格式。判断码点所属块时，`Character.getName` 也依赖它生成的兜底名字。

## 示例

**按码点查块**

<!-- doctest java/lang/Character/CharacterJob003Nested.java#UnicodeBlock-of -->
```java
System.out.println("UnicodeBlock.of('A') -> " + Character.UnicodeBlock.of('A'));
// => UnicodeBlock.of('A') -> BASIC_LATIN
System.out.println("UnicodeBlock.of('中') -> " + Character.UnicodeBlock.of('中'));
// => UnicodeBlock.of('中') -> CJK_UNIFIED_IDEOGRAPHS
System.out.println("UnicodeBlock.of(0x1F600) -> " + Character.UnicodeBlock.of(0x1F600));
// => UnicodeBlock.of(0x1F600) -> EMOTICONS
System.out.println("UnicodeBlock.of(0x0378) -> " + Character.UnicodeBlock.of(0x0378));
// => UnicodeBlock.of(0x0378) -> GREEK
System.out.println("UnicodeBlock.of(0x2FE0) -> " + Character.UnicodeBlock.of(0x2FE0));
// => UnicodeBlock.of(0x2FE0) -> null
System.out.println("of('中') == CJK_UNIFIED_IDEOGRAPHS -> "
        + (Character.UnicodeBlock.of('中') == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS));
// => of('中') == CJK_UNIFIED_IDEOGRAPHS -> true
System.out.println("toString() -> " + Character.UnicodeBlock.of('A').toString());
// => toString() -> BASIC_LATIN
```
<!-- /doctest -->

**按块名取常量**

<!-- doctest java/lang/Character/CharacterJob003Nested.java#UnicodeBlock-forName -->
```java
System.out.println("forName(\"Basic Latin\")             -> "
        + Character.UnicodeBlock.forName("Basic Latin"));
// => forName("Basic Latin")             -> BASIC_LATIN
System.out.println("forName(\"CJK Unified Ideographs\")  -> "
        + Character.UnicodeBlock.forName("CJK Unified Ideographs"));
// => forName("CJK Unified Ideographs")  -> CJK_UNIFIED_IDEOGRAPHS
System.out.println("forName(\"EMOTICONS\")               -> "
        + Character.UnicodeBlock.forName("EMOTICONS"));
// => forName("EMOTICONS")               -> EMOTICONS
try {
    Character.UnicodeBlock.forName("NO SUCH BLOCK");
} catch (IllegalArgumentException ex) {
    System.out.println("forName(未知名字) -> " + ex.getClass().getName());
// => forName(未知名字) -> java.lang.IllegalArgumentException
}
try {
    Character.UnicodeBlock.of(-1);
} catch (IllegalArgumentException ex) {
    System.out.println("of(-1) -> " + ex.getClass().getName());
// => of(-1) -> java.lang.IllegalArgumentException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#UnicodeBlock}}

## 参见

- {{Jref java.lang.Character#UnicodeScript}} —— 按 Unicode 文字系统划分的字符子集
- {{Jref java.lang.Character#Subset}} —— `UnicodeBlock` 的父类
- {{Jref java.lang.Character#getName}} —— 未命名字符按块名生成兜底名称
- [`Character`](../index.md) —— 这个类型的全部成员
