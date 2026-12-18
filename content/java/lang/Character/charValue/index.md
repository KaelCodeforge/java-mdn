---
title: charValue()
compat: java.lang.Character#charValue
---

# charValue()

```java
public char charValue()
```

## 描述

`Character` 的实例方法 **`charValue()`** 返回这个包装对象所表示的原始 `char` 值，作用与拆箱相同。

`Character` 是不可变对象：`charValue()` 取出的是内部保存的 16 位代码单元副本，修改返回值不会影响原对象。

## 返回值

返回 `char`，就是在创建这个 `Character` 时传入的值，不会改变。对任何值（包括恰好落在代理项区间的高、低代理代码单元）都原样返回，不会做字符合法性检查，也不抛异常。

## 示例

<!-- doctest java/lang/Character/CharacterJob003CodePoints.java#charValue-basic -->
```java
Character boxed = Character.valueOf('A');
char prim = boxed.charValue();
System.out.println("Character.valueOf('A').charValue() -> " + prim);
// => Character.valueOf('A').charValue() -> A
System.out.println("charValue() == 'A'                 -> " + (prim == 'A'));
// => charValue() == 'A'                 -> true
Character zh = Character.valueOf('中');
System.out.println("Character.valueOf('中').charValue() -> " + zh.charValue()
        + "（int " + (int) zh.charValue() + "）");
// => Character.valueOf('中').charValue() -> 中（int 20013）
Character hi = Character.valueOf('\uD83D');
System.out.println("代理项也能原样取出                  -> " + (int) hi.charValue());
// => 代理项也能原样取出                  -> 55357
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#charValue}}

## 参见

- {{Jref java.lang.Character#valueOf}} —— 把 `char` 装箱成 `Character`
- {{Jref java.lang.Character#toString}} —— 转成单字符字符串
- {{Jref java.lang.Character#hashCode}} —— 与 `char` 值一致的哈希码
- [`Character`](../index.md) —— 这个类型的全部成员
