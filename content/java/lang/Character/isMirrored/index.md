---
title: isMirrored()
compat: java.lang.Character#isMirrored
---

# isMirrored()

```java
public static boolean isMirrored(char character)
public static boolean isMirrored(int codePoint)
```

## 描述

按 Unicode 规范判断字符是否是镜像字符（mirrored）。镜像字符在从右到左排列的文本中显示时应将字形水平镜像：例如 `'('` 左括号在语义上是“开括号”，在从左到右的文本里显示为 `(`，在从右到左的文本里则显示为 `)`。`char` 重载无法处理增补字符，要覆盖全部 Unicode 字符，用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要查询镜像属性的 <code>char</code> 值。</dd>
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

字符是镜像字符时返回 `true`；不是镜像字符或没有定义时返回 `false`。左右圆括号、尖括号等都返回 `true`，普通字母返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterCategoryChecks004.java#isMirrored-basic -->
```java
System.out.println("isMirrored('(')      -> " + Character.isMirrored('('));
// => isMirrored('(')      -> true
System.out.println("isMirrored(')')      -> " + Character.isMirrored(')'));
// => isMirrored(')')      -> true
System.out.println("isMirrored('A')      -> " + Character.isMirrored('A'));
// => isMirrored('A')      -> false
System.out.println("isMirrored(0x2329)   -> " + Character.isMirrored(0x2329));
// => isMirrored(0x2329)   -> true
System.out.println("isMirrored(0x2202)   -> " + Character.isMirrored(0x2202));
// => isMirrored(0x2202)   -> true
System.out.println("isMirrored((char)0x2329) -> " + Character.isMirrored((char) 0x2329));
// => isMirrored((char)0x2329) -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isMirrored-char, java.lang.Character#isMirrored-int}}

## 参见

- {{Jref java.lang.Character#getDirectionality-char}} —— 查询字符的双向书写方向性
- {{Jref java.lang.Character#isDefined-char}} —— 判断码点在 Unicode 中是否有定义
- [`Character`](../index.md) —— 这个类型的全部成员
