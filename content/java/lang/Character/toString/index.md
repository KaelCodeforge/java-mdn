---
title: toString()
compat: java.lang.Character#toString
---

# toString()

```java
public String toString()
public static String toString(char character)
```

## 描述

`Character` 的 **`toString`** 把字符转成字符串。实例方法返回表示当前 `Character` 值的 `String`，结果长度为 1，唯一组成就是该对象包装的原始 `char`；静态重载把指定的 `char` 转成只含该字符、长度为 1 的字符串。两个重载都不抛异常；拼字符串时编译器对 `char` 的隐式转换走的就是静态 `toString(char)`；静态重载每次调用都会新建字符串（不是缓存对象）。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要转换的 <code>char</code>（仅静态重载）。</dd>
</dl>

## 返回值

- 实例方法 `toString()`：返回 `String`，长度为 1，内容是此 `Character` 对象的 `char` 值，等价于 `String.valueOf(charValue())`。
- 静态方法 `toString(char)`：返回长度为 1、仅由参数指定的 `char` 组成的 `String`。

## 示例

<!-- doctest java/lang/Character/CharacterJob005Case.java#toString-basic -->
```java
Character boxed = Character.valueOf('A');
System.out.println("Character.valueOf('A').toString() -> " + boxed.toString());
// => Character.valueOf('A').toString() -> A
System.out.println("Character.valueOf('中').toString() -> " + Character.valueOf('中').toString());
// => Character.valueOf('中').toString() -> 中
System.out.println("Character.toString('x') -> " + Character.toString('x'));
// => Character.toString('x') -> x
String s = Character.toString('Z');
System.out.println("toString 结果长度 -> " + s.length() + "，字符 -> " + s.charAt(0));
// => toString 结果长度 -> 1，字符 -> Z
Character nbsp = Character.valueOf('\u00A0');
System.out.println("toString('\\u00A0') 长度 -> " + Character.toString('\u00A0').length()
        + "（不换行空格也原样保留） " + (Character.toString('\u00A0').charAt(0) == nbsp.charValue()));
// => toString('\u00A0') 长度 -> 1（不换行空格也原样保留） true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#toString, java.lang.Character#toString-char}}

## 参见

- {{Jref java.lang.Character#charValue}} —— 取出对象里的原始 `char`
- {{Jref java.lang.Character#valueOf}} —— 反向操作：把 `char` 装箱成 `Character`
- [`Character`](../index.md) —— 这个类型的全部成员
