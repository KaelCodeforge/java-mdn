---
title: isDefined()
compat: java.lang.Character#isDefined
---

# isDefined()

```java
public static boolean isDefined(char character)
public static boolean isDefined(int codePoint)
```

## 描述

判断字符在 Unicode 中是否有定义：只要它在 UnicodeData 文件中有条目，或落在 UnicodeData 文件定义的区间内，就认为它有定义。`char` 重载作用于单个 UTF-16 代码单元，无法处理增补字符；要判断任意 Unicode 码点，用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（单个 UTF-16 代码单元）。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

字符在 Unicode 中有定义时返回 `true`，否则返回 `false`。未分配的码位（类型为 `UNASSIGNED`）返回 `false`；代理项等已分配码位返回 `true`。两个重载都只返回布尔值，不返回字符本身。

## 示例

<!-- doctest java/lang/Character/CharacterCategoryChecks004.java#isDefined-basic -->
```java
System.out.println("isDefined('a')       -> " + Character.isDefined('a'));
// => isDefined('a')       -> true
System.out.println("isDefined(0x4E2D)    -> " + Character.isDefined(0x4E2D));
// => isDefined(0x4E2D)    -> true
System.out.println("isDefined(0x0378)    -> " + Character.isDefined(0x0378));
// => isDefined(0x0378)    -> false
System.out.println("isDefined(0x1F600)   -> " + Character.isDefined(0x1F600));
// => isDefined(0x1F600)   -> true
char high = Character.toChars(0x1F600)[0];
System.out.println("char 重载传代理项高半    -> " + Character.isDefined(high));
// => char 重载传代理项高半    -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isDefined-char, java.lang.Character#isDefined-int}}

## 参见

- {{Jref java.lang.Character#getType-char}} —— 查看字符的一般类别，`UNASSIGNED` 即未定义
- {{Jref java.lang.Character#isAlphabetic}} —— 进一步判断是否为字母类字符
- {{Jref java.lang.Character#isDigit-char}} —— 判断是否为十进制数字
- [`Character`](../index.md) —— 这个类型的全部成员
