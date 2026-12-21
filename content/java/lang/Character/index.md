---
title: Character
compat: java.lang.Character
---

# Character

**`Character`** 把原始类型 `char` 的值包装成对象，对象内部只有一个 `char` 字段；同时它还提供了一整套静态方法，用来判断字符的类别（字母、数字、空白、标点等）、获取 Unicode 属性，以及在大小写之间转换字符。

## 描述

`Character` 是 `char` 的包装类，是不可变类，实现了 `Serializable` 和 `Comparable<Character>`。除了包装单个 `char` 值，这个类还提供多种方法判断字符属于哪一类（小写字母、数字等），并在大写与小写之间转换字符。

字符信息基于 Unicode 标准 6.2.0 版。`Character` 类的方法和数据由 Unicode 联盟（Unicode Consortium）维护的 Unicode 字符数据库中的 `UnicodeData` 文件定义。该文件为每个已定义的 Unicode 码点或字符范围规定了名称、通用类别等属性。该文件及其说明可以从 Unicode 联盟网站 <http://www.unicode.org> 获取。

### Unicode 字符表示

`char` 数据类型（以及 `Character` 对象所封装的值）基于 Unicode 最早的规定：字符是固定 16 位的实体。Unicode 标准后来放宽为允许需要超过 16 位表示的字符，合法的**码点**（code point）范围是 U+0000 到 U+10FFFF，称为 **Unicode 标量值**（Unicode scalar value）。

- U+0000 到 U+FFFF 的字符集合称为**基本多文种平面**（Basic Multilingual Plane，BMP）。
- 码点大于 U+FFFF 的字符称为**补充字符**（supplementary character）。Java 平台在 `char` 数组以及 `String`、`StringBuffer` 中使用 UTF-16 表示法：一个补充字符由一对 `char` 表示，第一个落在**高代理**范围（`\uD800` 到 `\uDBFF`），第二个落在**低代理**范围（`\uDC00` 到 `\uDFFF`）。

因此，一个 `char` 值代表的是 BMP 码点（包括代理码点），或者说是 UTF-16 编码的一个**代码单元**；而一个 `int` 值可以表示包括补充字符在内的全部 Unicode 码点：`int` 的低 21 位用来表示码点，高 11 位必须为 0。

对补充字符与代理 `char` 值，除非另有说明，行为如下：

- 只接受 `char` 值的方法不支持补充字符，它们把代理范围内的 `char` 当作未定义字符。例如 `Character.isLetter('\uD840')` 返回 `false`，尽管这个值后面紧跟任意低代理值时在字符串中正是某个字母的一部分。
- 接受 `int` 值的方法支持包括补充字符在内的所有 Unicode 字符。例如 `Character.isLetter(0x2F81A)` 返回 `true`，因为这个码点表示一个 CJK 表意文字（字母）。

在正文的术语里，**Unicode 码点**指 U+0000 到 U+10FFFF 范围内的字符值，**Unicode 代码单元**指作为 UTF-16 编码单位的 16 位 `char` 值；U+*n* 记法的定义可参见 Unicode 标准。关于 Unicode 术语的更多信息，请参考 Unicode Glossary（<http://www.unicode.org/glossary/>）。

<!-- doctest java/lang/Character/CharacterBasics.java#char-vs-codepoint -->
```java
System.out.println("Character.isLetter('\\uD840')    -> " + Character.isLetter('\uD840'));
// => Character.isLetter('\uD840')    -> false
System.out.println("Character.isLetter(0x2F81A)     -> " + Character.isLetter(0x2F81A));
// => Character.isLetter(0x2F81A)     -> true
System.out.println("Character.isBmpCodePoint(0x2F81A) -> " + Character.isBmpCodePoint(0x2F81A));
// => Character.isBmpCodePoint(0x2F81A) -> false
char[] pair = Character.toChars(0x1F600);
System.out.println("Character.toChars(0x1F600) 长度    -> " + pair.length);
// => Character.toChars(0x1F600) 长度    -> 2
System.out.println("是高代理 + 低代理               -> "
        + Character.isHighSurrogate(pair[0]) + " / " + Character.isLowSurrogate(pair[1]));
// => 是高代理 + 低代理               -> true / true
System.out.println("Character.isSurrogatePair(pair) -> " + Character.isSurrogatePair(pair[0], pair[1]));
// => Character.isSurrogatePair(pair) -> true
```
<!-- /doctest -->

### 包装与拆箱

`Character` 对象封装一个 `char` 值。构造器 `new Character(...)` 每次都会创建新对象；静态工厂 `Character.valueOf(char)` 会缓存常用字符（`\u0000` 到 `\u007F`），日常装箱应优先使用它或直接依赖自动装箱。要取回里面的原始值，调用 `charValue()`。

<!-- doctest java/lang/Character/CharacterBasics.java#wrap-and-unwrap -->
```java
Character boxed = Character.valueOf('a');
System.out.println("Character.valueOf('a') -> " + boxed);
// => Character.valueOf('a') -> a
System.out.println("charValue()            -> " + boxed.charValue());
// => charValue()            -> a
Character auto = 'b';
System.out.println("自动装箱 'b'            -> " + auto);
// => 自动装箱 'b'            -> b
System.out.println("Character.valueOf('a') == Character.valueOf('a') -> "
        + (Character.valueOf('a') == Character.valueOf('a')));
// => Character.valueOf('a') == Character.valueOf('a') -> true
```
<!-- /doctest -->

### 字符类别与大小写

字符的通用类别用 `Character.getType(char)` 查询，结果为 `Character` 中以 `byte` 常量定义的一组类别值（如 `DECIMAL_DIGIT_NUMBER`、`COMBINING_SPACING_MARK`）；常用类别还有更直接的判定方法，如 `isDigit`、`isLetter`、`isWhitespace`。带 `int` 参数的重载接受码点，能正确处理补充字符。

大小写转换用 `toUpperCase` 与 `toLowerCase`；方向属性用 `getDirectionality(char)` 查询，结果是 `DIRECTIONALITY_*` 系列双向类别常量。

<!-- doctest java/lang/Character/CharacterBasics.java#category-and-case -->
```java
System.out.println("isDigit('7')      -> " + Character.isDigit('7'));
// => isDigit('7')      -> true
System.out.println("isLetter('中')    -> " + Character.isLetter('中'));
// => isLetter('中')    -> true
System.out.println("isWhitespace(' ') -> " + Character.isWhitespace(' '));
// => isWhitespace(' ') -> true
System.out.println("toUpperCase('a')  -> " + Character.toUpperCase('a'));
// => toUpperCase('a')  -> A
System.out.println("toLowerCase('A')  -> " + Character.toLowerCase('A'));
// => toLowerCase('A')  -> a
System.out.println("getType('7')      -> " + Character.getType('7')
        + "（等于 DECIMAL_DIGIT_NUMBER）");
// => getType('7')      -> 9（等于 DECIMAL_DIGIT_NUMBER）
System.out.println("getDirectionality('A') -> " + Character.getDirectionality('A')
        + "（等于 DIRECTIONALITY_LEFT_TO_RIGHT）");
// => getDirectionality('A') -> 0（等于 DIRECTIONALITY_LEFT_TO_RIGHT）
```
<!-- /doctest -->

{{Members java.lang.Character}}

## 版本兼容性

下面的表逐行列出全部 156 个成员的兼容情况：

{{Compat java.lang.Character}}

{{MemberCompat java.lang.Character}}

## 参见

- [`java.lang`](../index.md)：本包全部类型
- [`String`](../String/index.md)：大量按字符或码点操作的字符处理方法
- [`Integer`](../Integer/index.md)：另一个常用包装类，与 `Character` 一样提供装箱缓存和数值转换
