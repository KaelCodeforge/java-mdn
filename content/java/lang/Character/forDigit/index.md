---
title: forDigit()
compat: java.lang.Character#forDigit
---

# forDigit()

```java
public static char forDigit(int digit, int radix)
```

## 描述

`Character` 的 **`forDigit`** 方法把指定进制下的数字值转换成对应的字符：小于 10 返回 `'0' + digit`，否则返回 `'a' + digit - 10`；进制或数字不合法时返回空字符 `'\u0000'`。

## 参数

<dl class="api-list">
<dt><code>digit</code></dt>
<dd>要转换的数字值。合法范围是 <code>0 &lt;= digit &lt; radix</code>。</dd>
<dt><code>radix</code></dt>
<dd>进制，合法范围是 <code>MIN_RADIX</code>（2）到 <code>MAX_RADIX</code>（36）。</dd>
</dl>

## 返回值

返回 `char`：该数字值在指定进制下的字符表示，超出 9 的数字用小写字母 `a` 到 `z`。返回值是基本类型，不涉及返回原对象。

若 `radix` 不在合法范围内，或 `digit` 不满足 `0 <= digit < radix`，返回空字符 `'\u0000'`（数值为 0），而不是抛异常或返回 `-1`。方法不抛异常。

## 示例

**合法数字值**

<!-- doctest java/lang/Character/CharacterJob003Classification.java#forDigit-basic -->
```java
System.out.println("forDigit(7, 10)  -> " + Character.forDigit(7, 10));
// => forDigit(7, 10)  -> 7
System.out.println("forDigit(10, 16) -> " + Character.forDigit(10, 16));
// => forDigit(10, 16) -> a
System.out.println("forDigit(15, 16) -> " + Character.forDigit(15, 16));
// => forDigit(15, 16) -> f
System.out.println("forDigit(35, 36) -> " + Character.forDigit(35, 36));
// => forDigit(35, 36) -> z
System.out.println("digit(forDigit(10, 16), 16) -> "
        + Character.digit(Character.forDigit(10, 16), 16));
// => digit(forDigit(10, 16), 16) -> 10
```
<!-- /doctest -->

**非法参数返回空字符**

<!-- doctest java/lang/Character/CharacterJob003Classification.java#forDigit-invalid -->
```java
System.out.println("forDigit(16, 16) -> (int) " + (int) Character.forDigit(16, 16));
// => forDigit(16, 16) -> (int) 0
System.out.println("forDigit(-1, 10) -> (int) " + (int) Character.forDigit(-1, 10));
// => forDigit(-1, 10) -> (int) 0
System.out.println("forDigit(5, 1)   -> (int) " + (int) Character.forDigit(5, 1));
// => forDigit(5, 1)   -> (int) 0
System.out.println("forDigit(0, 37)  -> (int) " + (int) Character.forDigit(0, 37));
// => forDigit(0, 37)  -> (int) 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#forDigit}}

## 参见

- {{Jref java.lang.Character#digit}} —— `forDigit` 的逆操作：字符转数值
- {{Jref java.lang.Character#getNumericValue}} —— 取字符代表的数值
- {{Jref java.lang.Character#MIN_RADIX}} / {{Jref java.lang.Character#MAX_RADIX}} —— 进制的合法上下界
- [`Character`](../index.md) —— 这个类型的全部成员
