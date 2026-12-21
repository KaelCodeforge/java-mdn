---
title: TYPE
compat: java.lang.Character#TYPE
---

# TYPE

```java
public static final Class<Character> TYPE
```

## 描述

`Character` 的 **`TYPE`** 常量是表示基本类型 `char` 的 `Class<Character>` 对象，等同于 `char.class`。

## 字段值

类型 `Class<Character>`，编译期常量，值就是 `char.class`：`Character.TYPE.getName()` 为 `"char"`，`isPrimitive()` 为 `true`。

注意它和包装类 `Character` 的类对象 `Character.class` 不是同一个东西，`Character.TYPE == Character.class` 为 `false`；自动装箱得到的对象 `Character.valueOf('a').getClass()` 才是 `Character.class`。在反射里需要把基本类型 `char` 与包装类型 `Character` 区分开时使用它。

## 示例

<!-- doctest java/lang/Character/CharacterFieldConstants.java#type-basic -->
```java
System.out.println("Character.TYPE == char.class -> " + (Character.TYPE == char.class));
// => Character.TYPE == char.class -> true
System.out.println("Character.TYPE.getName() -> " + Character.TYPE.getName());
// => Character.TYPE.getName() -> char
System.out.println("Character.TYPE.isPrimitive() -> " + Character.TYPE.isPrimitive());
// => Character.TYPE.isPrimitive() -> true
System.out.println("Character.TYPE == Character.class -> " + (Character.TYPE == Character.class));
// => Character.TYPE == Character.class -> false
System.out.println("Character.valueOf('a').getClass() == Character.class -> "
        + (Character.valueOf('a').getClass() == Character.class));
// => Character.valueOf('a').getClass() == Character.class -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#TYPE}}

## 参见

- {{Jref java.lang.Character#valueOf}}：把 `char` 装箱成 `Character` 对象
- {{Jref java.lang.Character#charValue}}：取出 `Character` 里的 `char` 值
- [`Character`](../index.md)：这个类型的全部成员
