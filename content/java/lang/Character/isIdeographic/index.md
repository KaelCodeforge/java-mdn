---
title: isIdeographic()
compat: java.lang.Character#isIdeographic
---

# isIdeographic()

```java
public static boolean isIdeographic(int codePoint)
```

## 描述

判断指定的 Unicode 码点是否是 CJKV（中文、日文、韩文、越南文）表意文字（ideograph），判定依据是 Unicode 标准。只有 `int` 码点重载，可以直接判断增补平面中的扩展区汉字。

## 参数

<dl class="api-list">
<dt><code>codePoint</code></dt>
<dd>要测试的字符（Unicode 码点）。</dd>
</dl>

## 返回值

码点是 Unicode 表意文字字符时返回 `true`，否则返回 `false`。汉字「中」与 CJK 扩展 B 区的码点返回 `true`；拉丁字母、假名以及表意文字以外的符号返回 `false`。

## 示例

<!-- doctest java/lang/Character/CharacterCategoryChecks004.java#isIdeographic-basic -->
```java
System.out.println("isIdeographic('中')  -> " + Character.isIdeographic('中'));
// => isIdeographic('中')  -> true
System.out.println("isIdeographic('A')   -> " + Character.isIdeographic('A'));
// => isIdeographic('A')   -> false
System.out.println("isIdeographic('あ')  -> " + Character.isIdeographic('あ'));
// => isIdeographic('あ')  -> false
System.out.println("isIdeographic(0x3007) -> " + Character.isIdeographic(0x3007));
// => isIdeographic(0x3007) -> true
System.out.println("isIdeographic(0x20000) -> " + Character.isIdeographic(0x20000));
// => isIdeographic(0x20000) -> true
System.out.println("isIdeographic(0x1F600) -> " + Character.isIdeographic(0x1F600));
// => isIdeographic(0x1F600) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#isIdeographic}}

## 参见

- {{Jref java.lang.Character#isAlphabetic}} —— 判断是否为字母类字符
- {{Jref java.lang.Character#isDefined-char}} —— 判断码点在 Unicode 中是否有定义
- {{Jref java.lang.Character#getType-int}} —— 查看码点的一般类别
- [`Character`](../index.md) —— 这个类型的全部成员
