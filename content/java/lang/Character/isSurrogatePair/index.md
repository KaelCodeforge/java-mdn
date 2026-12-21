---
title: isSurrogatePair()
compat: java.lang.Character#isSurrogatePair
---

# isSurrogatePair()

```java
public static boolean isSurrogatePair(char high, char low)
```

## 描述

判断指定的一对 `char` 值是否是有效的 Unicode 代理对。该方法等价于表达式 `isHighSurrogate(high) && isLowSurrogate(low)`：第一个字符必须是高代理项，第二个必须是低代理项，顺序颠倒则返回 `false`。

## 参数

<dl class="api-list">
<dt><code>high</code></dt>
<dd>要测试的高代理项代码值。</dd>
<dt><code>low</code></dt>
<dd>要测试的低代理项代码值。</dd>
</dl>

## 返回值

两个字符构成有效代理对时返回 `true`，否则返回 `false`。返回布尔值，不会把这对 `char` 转换成码点；转换请用 `toCodePoint`。

## 示例

<!-- doctest java/lang/Character/CharacterCategoryChecks004.java#isSurrogatePair-basic -->
```java
System.out.println("emoji 对            -> " + Character.isSurrogatePair(emoji[0], emoji[1]));
// => emoji 对            -> true
System.out.println("顺序颠倒            -> " + Character.isSurrogatePair(emoji[1], emoji[0]));
// => 顺序颠倒            -> false
System.out.println("高代理 + 'a'        -> " + Character.isSurrogatePair((char) 0xD800, 'a'));
// => 高代理 + 'a'        -> false
System.out.println("'a' + 低代理        -> " + Character.isSurrogatePair('a', (char) 0xDC00));
// => 'a' + 低代理        -> false
System.out.println("'a' + 'b'           -> " + Character.isSurrogatePair('a', 'b'));
// => 'a' + 'b'           -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isSurrogatePair}}

## 参见

- {{Jref java.lang.Character#isHighSurrogate}} —— 单独判断高代理项
- {{Jref java.lang.Character#isLowSurrogate}} —— 单独判断低代理项
- {{Jref java.lang.Character#toCodePoint}} —— 把有效代理对合成码点
- [`Character`](../index.md) —— 这个类型的全部成员
