---
title: valueOf()
compat: java.lang.Character#valueOf
---

# valueOf()

```java
public static Character valueOf(char character)
```

## 描述

`Character` 的 **`valueOf`** 返回表示指定 `char` 值的 `Character` 实例。不需要新实例时应优先用它而不是构造器 `new Character(char)`：它会缓存常用值，空间和时间性能通常明显更好。

本方法**总是**缓存 `\u0000` 到 `\u007F`（含两端）范围内的值，该范围外的其他值也可能被缓存。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>一个 <code>char</code> 值。</dd>
</dl>

## 返回值

返回表示该 `char` 值的 `Character` 实例，不抛异常。对 `\u0000` 到 `\u007F` 的值，两次 `valueOf` 返回的是同一个缓存对象（`==` 为 `true`）；范围外的值只保证 `equals` 相等，不保证同一性。

## 示例

## 版本兼容性

{{Compat java.lang.Character#valueOf}}

## 参见

- {{Jref java.lang.Character#charValue}} —— 从 `Character` 取出原始 `char`
- {{Jref java.lang.Character#toString}} —— 转成字符串
- [`Character`](../index.md) —— 这个类型的全部成员

## 示例

<!-- doctest java/lang/Character/CharacterJob005Case.java#valueOf-basic -->
```java
Character a1 = Character.valueOf('a');
Character a2 = Character.valueOf('a');
System.out.println("valueOf('a') -> " + a1);
// => valueOf('a') -> a
System.out.println("valueOf('a') 两次是同一对象 -> " + (a1 == a2) + "（ASCII 范围内有缓存）");
// => valueOf('a') 两次是同一对象 -> true（ASCII 范围内有缓存）
Character zh1 = Character.valueOf('中');
Character zh2 = Character.valueOf('中');
System.out.println("valueOf('中').equals(valueOf('中')) -> " + zh1.equals(zh2));
// => valueOf('中').equals(valueOf('中')) -> true
System.out.println("valueOf('中').charValue() -> " + zh1.charValue());
// => valueOf('中').charValue() -> 中
Character nul = Character.valueOf('\u0000');
System.out.println("valueOf('\\u0000') == valueOf('\\u0000') -> "
        + (nul == Character.valueOf('\u0000')));
// => valueOf('\u0000') == valueOf('\u0000') -> true
```
<!-- /doctest -->
