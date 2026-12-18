---
title: toCodePoint()
compat: java.lang.Character#toCodePoint
---

# toCodePoint()

```java
public static int toCodePoint(char high, char low)
```

## 描述

`Character` 的 **`toCodePoint`** 把指定的代理对（高代理 + 低代理）组合成对应的增补码点值。本方法**不校验**传入的是不是合法代理对，必要时调用方要先用 `isSurrogatePair` 验证。

## 参数

<dl class="api-list">
<dt><code>high</code></dt>
<dd>高代理代码单元。</dd>
<dt><code>low</code></dt>
<dd>低代理代码单元。</dd>
</dl>

## 返回值

返回由该代理对组合出的增补码点（`int`）。不抛异常；两个参数不是合法代理对时仍按同一公式计算，结果没有意义，不等于任何合法码点。

## 示例

## 版本兼容性

{{Compat java.lang.Character#toCodePoint}}

## 参见

- {{Jref java.lang.Character#toChars}} —— 反向操作：码点拆成代理对
- {{Jref java.lang.Character#isSurrogatePair}} —— 调用前校验代理对
- {{Jref java.lang.Character#highSurrogate}} / {{Jref java.lang.Character#lowSurrogate}} —— 从码点取单个代理
- [`Character`](../index.md) —— 这个类型的全部成员

## 示例

<!-- doctest java/lang/Character/CharacterJob005CodeUnits.java#toCodePoint-basic -->
```java
char high2 = '\uD83D';
char low2 = '\uDE00';
int cp = Character.toCodePoint(high2, low2);
System.out.println("toCodePoint(0xD83D, 0xDE00) -> " + cp
        + "，U+" + Integer.toHexString(cp).toUpperCase());
// => toCodePoint(0xD83D, 0xDE00) -> 128512，U+1F600
System.out.println("isSurrogatePair(high2, low2) -> " + Character.isSurrogatePair(high2, low2));
// => isSurrogatePair(high2, low2) -> true
int bogus = Character.toCodePoint('A', 'B');
System.out.println("不校验代理对：toCodePoint('A', 'B') -> " + bogus
        + "，等于 0x1F600? " + (bogus == 0x1F600));
// => 不校验代理对：toCodePoint('A', 'B') -> -56547262，等于 0x1F600? false
```
<!-- /doctest -->
