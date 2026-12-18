---
title: hashCode()
compat: java.lang.Character#hashCode
---

# hashCode()

```java
public int hashCode()
public static int hashCode(char value)
```

## 描述

`Character` 的 **`hashCode()`**（实例方法）返回这个对象的哈希码，结果与调用 `charValue()` 相同；静态重载 **`hashCode(char value)`** 直接返回一个 `char` 值的哈希码，与实例方法保持兼容。

它与 `equals` 保持一致：两个相等的 `Character` 对象哈希码必然相同。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算哈希码的 <code>char</code> 值（仅静态重载接收参数）。</dd>
</dl>

## 返回值

返回 `int`：

- 实例重载返回 `Character.hashCode(value)`，等价于 `charValue()` 的无符号数值（0 到 65535）。
- 静态重载返回该 `char` 值的无符号数值，也就是 `(int) value`。

返回值是基本类型，不涉及返回原对象。两个重载都不抛异常。

## 示例

<!-- doctest java/lang/Character/CharacterJob003Classification.java#hashCode-basic -->
```java
System.out.println("Character.valueOf('A').hashCode() -> " + Character.valueOf('A').hashCode());
// => Character.valueOf('A').hashCode() -> 65
System.out.println("Character.hashCode('A')           -> " + Character.hashCode('A'));
// => Character.hashCode('A')           -> 65
System.out.println("Character.hashCode('\\u4E2D')      -> " + Character.hashCode('\u4E2D'));
// => Character.hashCode('\u4E2D')      -> 20013
System.out.println("Character.hashCode('\\uFFFF')      -> " + Character.hashCode('\uFFFF'));
// => Character.hashCode('\uFFFF')      -> 65535
Character zh = Character.valueOf('中');
System.out.println("实例与静态结果一致                 -> "
        + (zh.hashCode() == Character.hashCode('中')));
// => 实例与静态结果一致                 -> true
System.out.println("equals 相等则 hashCode 相等        -> "
        + (Character.valueOf('A').equals(Character.valueOf('A'))
                && Character.valueOf('A').hashCode() == Character.valueOf('A').hashCode()));
// => equals 相等则 hashCode 相等        -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#hashCode, java.lang.Character#hashCode-char}}

## 参见

- {{Jref java.lang.Character#equals}} —— 与 `hashCode` 配套的相等性比较
- {{Jref java.lang.Character#charValue}} —— 哈希码取自这个 `char` 值
- {{Jref java.lang.Character#valueOf}} —— 装箱为 `Character`
- [`Character`](../index.md) —— 这个类型的全部成员
