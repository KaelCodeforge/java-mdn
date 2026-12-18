---
title: isUpperCase()
compat: java.lang.Character#isUpperCase
---

# isUpperCase()

```java
public static boolean isUpperCase(char character)
public static boolean isUpperCase(int codePoint)
```

## 描述

`Character` 的 **`isUpperCase`** 判断字符是否为大写字符：其一般类别（`getType`）是 `UPPERCASE_LETTER`，或者带有 Unicode 标准定义的 `Other_Uppercase` 附加属性。

除了 `A` 到 `Z` 和 `À` 到 `Þ` 这类带大写映射的拉丁字母，许多其他 Unicode 字符也属于大写。`char` 重载无法处理增补字符，要测试全部 Unicode 字符请用 `int` 重载。两个重载都不抛异常。

大写判断看的是字符自身的类别与属性，不要求它一定有小写映射；反过来，想做大写转换请用 {{Jref java.lang.Character#toUpperCase}}。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的字符（<code>char</code>）。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

是大写字符时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterJob005Case.java#isUpperCase-basic -->
```java
System.out.println("isUpperCase('A') -> " + Character.isUpperCase('A'));
// => isUpperCase('A') -> true
System.out.println("isUpperCase('a') -> " + Character.isUpperCase('a'));
// => isUpperCase('a') -> false
System.out.println("isUpperCase('É') -> " + Character.isUpperCase('\u00C9'));
// => isUpperCase('É') -> true
System.out.println("isUpperCase('中') -> " + Character.isUpperCase('中'));
// => isUpperCase('中') -> false
System.out.println("isUpperCase('1') -> " + Character.isUpperCase('1'));
// => isUpperCase('1') -> false
System.out.println("isUpperCase(0x00C9) -> " + Character.isUpperCase(0x00C9));
// => isUpperCase(0x00C9) -> true
System.out.println("isUpperCase(0x03A9) -> " + Character.isUpperCase(0x03A9) + "（希腊字母 Ω）");
// => isUpperCase(0x03A9) -> true（希腊字母 Ω）
System.out.println("isUpperCase(0x1F600) -> " + Character.isUpperCase(0x1F600));
// => isUpperCase(0x1F600) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isUpperCase-char, java.lang.Character#isUpperCase-int}}

## 参见

- {{Jref java.lang.Character#isLowerCase}} —— 判断小写字符
- {{Jref java.lang.Character#isTitleCase}} —— 判断标题格字符
- {{Jref java.lang.Character#toUpperCase}} —— 转换成大写
- {{Jref java.lang.Character#getType}} —— 查看字符的一般类别
- [`Character`](../index.md) —— 这个类型的全部成员
