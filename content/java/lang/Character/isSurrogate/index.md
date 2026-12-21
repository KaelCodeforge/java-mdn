---
title: isSurrogate()
compat: java.lang.Character#isSurrogate
---

# isSurrogate()

```java
public static boolean isSurrogate(char character)
```

## 描述

判断给定的 `char` 是否是 Unicode 代理项代码单元（surrogate code unit）。代理项本身不代表字符，只在 UTF-16 编码中用来表示增补字符。一个 `char` 是代理项代码单元，当且仅当它是低代理项或高代理项。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要测试的 <code>char</code> 值。</dd>
</dl>

## 返回值

`char` 值落在 `MIN_SURROGATE`（`0xD800`）到 `MAX_SURROGATE`（`0xDFFF`）之间（含两端）时返回 `true`，否则返回 `false`。它等价于 `isLowSurrogate(ch) || isHighSurrogate(ch)`。

## 示例

<!-- doctest java/lang/Character/CharacterCategoryChecks004.java#isSurrogate-basic -->
```java
System.out.println("isSurrogate(0xD800)  -> " + Character.isSurrogate((char) 0xD800));
// => isSurrogate(0xD800)  -> true
System.out.println("isSurrogate(0xDBFF)  -> " + Character.isSurrogate((char) 0xDBFF));
// => isSurrogate(0xDBFF)  -> true
System.out.println("isSurrogate(0xDC00)  -> " + Character.isSurrogate((char) 0xDC00));
// => isSurrogate(0xDC00)  -> true
System.out.println("isSurrogate(0xDFFF)  -> " + Character.isSurrogate((char) 0xDFFF));
// => isSurrogate(0xDFFF)  -> true
System.out.println("isSurrogate(0xE000)  -> " + Character.isSurrogate((char) 0xE000));
// => isSurrogate(0xE000)  -> false
System.out.println("isSurrogate('a')     -> " + Character.isSurrogate('a'));
// => isSurrogate('a')     -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isSurrogate}}

## 参见

- {{Jref java.lang.Character#isHighSurrogate}} —— 区分高代理项
- {{Jref java.lang.Character#isLowSurrogate}} —— 区分低代理项
- {{Jref java.lang.Character#isSurrogatePair}} —— 判断一对高低代理项是否有效
- [`Character`](../index.md) —— 这个类型的全部成员
