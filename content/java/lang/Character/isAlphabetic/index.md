---
title: isAlphabetic()
compat: java.lang.Character#isAlphabetic
---

# isAlphabetic()

```java
public static boolean isAlphabetic(int codePoint)
```

## 描述

`Character` 的 **`isAlphabetic`** 方法判断指定码点是否为字母（alphabet）字符。

对增补字符同样有效，例如数学粗体大写 `A`（`U+1D400`）返回 `true`。注意它不只看「字母类别」，像罗马数字十二 `'\u216B'`（`LETTER_NUMBER`）以及带 `Other_Alphabetic` 属性的组合符号 `'\u0903'` 也返回 `true`。

## 参数

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>要检测的字符（Unicode 码点）。</dd>
</dl>

## 返回值

返回 `boolean`。当字符的通用类别（即 `getType(codePoint)` 的返回值）属于以下任意一种，或具有 Unicode 标准定义的 `Other_Alphabetic` 附加属性时返回 `true`，否则返回 `false`：

- `UPPERCASE_LETTER`
- `LOWERCASE_LETTER`
- `TITLECASE_LETTER`
- `MODIFIER_LETTER`
- `OTHER_LETTER`
- `LETTER_NUMBER`

返回值是基本类型，不涉及返回原对象。方法不抛异常；对增补字符同样有效。

## 示例

<!-- doctest java/lang/Character/CharacterJob003Classification.java#isAlphabetic-basic -->
```java
System.out.println("isAlphabetic('A')      -> " + Character.isAlphabetic('A'));
// => isAlphabetic('A')      -> true
System.out.println("isAlphabetic('z')      -> " + Character.isAlphabetic('z'));
// => isAlphabetic('z')      -> true
System.out.println("isAlphabetic('中')      -> " + Character.isAlphabetic('中'));
// => isAlphabetic('中')      -> true
System.out.println("isAlphabetic('\\u216B') -> " + Character.isAlphabetic('\u216B'));
// => isAlphabetic('\u216B') -> true
System.out.println("isAlphabetic('\\u0903') -> " + Character.isAlphabetic('\u0903'));
// => isAlphabetic('\u0903') -> true
System.out.println("isAlphabetic('7')      -> " + Character.isAlphabetic('7'));
// => isAlphabetic('7')      -> false
System.out.println("isAlphabetic('!')      -> " + Character.isAlphabetic('!'));
// => isAlphabetic('!')      -> false
System.out.println("isAlphabetic(0x1D400)  -> " + Character.isAlphabetic(0x1D400));
// => isAlphabetic(0x1D400)  -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isAlphabetic}}

## 参见

- {{Jref java.lang.Character#getType}} —— 查询通用类别
- {{Jref java.lang.Character#isLetter}} —— 只按字母类别判断
- {{Jref java.lang.Character#isUpperCase}} —— 判断是否为大写字母
- [`Character`](../index.md) —— 这个类型的全部成员
