---
title: Character(...)
compat: java.lang.Character#Character
---

# Character(...)

```java
public Character(char value)
```

## 描述

`Character` 的构造器只有一个重载：接收一个 `char` 原始值，返回一个包装了该值的 `Character` 对象。

构造器会新分配一个 `Character` 对象，每次 `new Character('A')` 都是独立的对象，即使值相同用 `==` 比较也为 `false`。如果只需要表示常见字符的包装对象，优先用静态工厂 `Character.valueOf(char)`，它会复用缓存，空间和时间开销更小。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要由这个 <code>Character</code> 对象表示的 <code>char</code> 值。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**构造与拆箱**

<!-- doctest java/lang/Character/CharacterConstructorBasics.java#character-constructor-basic -->
```java
Character c = new Character('A');
System.out.println("new Character('A') -> " + c);
// => new Character('A') -> A
System.out.println("charValue()         -> " + c.charValue());
// => charValue()         -> A
System.out.println("toString()          -> " + c.toString());
// => toString()          -> A
System.out.println("equals(Character.valueOf('A')) -> " + c.equals(Character.valueOf('A')));
// => equals(Character.valueOf('A')) -> true
```
<!-- /doctest -->

**每次 new 都是新对象**

<!-- doctest java/lang/Character/CharacterConstructorBasics.java#character-constructor-identity -->
```java
Character a = new Character('A');
Character b = new Character('A');
System.out.println("new Character('A') == new Character('A') -> " + (a == b));
// => new Character('A') == new Character('A') -> false
System.out.println("a.equals(b) -> " + a.equals(b));
// => a.equals(b) -> true
System.out.println("new Character('A') == Character.valueOf('A') -> "
        + (a == Character.valueOf('A')));
// => new Character('A') == Character.valueOf('A') -> false
System.out.println("Character.valueOf('A') == Character.valueOf('A') -> "
        + (Character.valueOf('A') == Character.valueOf('A')));
// => Character.valueOf('A') == Character.valueOf('A') -> true
```
<!-- /doctest -->

**取出原始 char 值**

<!-- doctest java/lang/Character/CharacterConstructorBasics.java#character-constructor-charvalue -->
```java
Character digit = new Character('7');
char raw = digit.charValue();
System.out.println("charValue() -> " + raw);
// => charValue() -> 7
System.out.println("Character.getNumericValue(raw) -> " + Character.getNumericValue(raw));
// => Character.getNumericValue(raw) -> 7
System.out.println("Character.digit(raw, 10) -> " + Character.digit(raw, 10));
// => Character.digit(raw, 10) -> 7
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#Character}}

## 参见

- {{Jref java.lang.Character#valueOf}}：静态工厂，复用缓存对象
- {{Jref java.lang.Character#charValue}}：取出包装的 `char` 值
- [`Character`](../index.md)：这个类型的全部成员
