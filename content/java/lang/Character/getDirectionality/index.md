---
title: getDirectionality()
compat: java.lang.Character#getDirectionality
---

# getDirectionality()

```java
public static byte getDirectionality(char character)
public static byte getDirectionality(int codePoint)
```

## 描述

`Character` 的 **`getDirectionality`** 方法返回字符的 Unicode 双向性（directionality）属性，用于计算文本在屏幕上的视觉排列顺序。未定义字符的双向性为 `DIRECTIONALITY_UNDEFINED`。

注意 `char` 重载不能处理增补字符：它会把传入的单个 `char` 当作代码单元查询，传入高代理或低代理只能得到该代码单元自身的结果。要支持所有 Unicode 字符（包括增补字符）应使用 `int` 重载。

## 参数

<dl class="api-list">
<dt><code>character</code></dt>
<dd>要查询双向性属性的 <code>char</code>。</dd>
<dt><code>codePoint</code></dt>
<dd>要查询双向性属性的字符（Unicode 码点），可以表示增补字符。</dd>
</dl>

## 返回值

返回 `byte`，取值为 `Character` 中定义的某个 `DIRECTIONALITY_*` 常量，例如 `DIRECTIONALITY_LEFT_TO_RIGHT`、`DIRECTIONALITY_RIGHT_TO_LEFT`、`DIRECTIONALITY_EUROPEAN_NUMBER`、`DIRECTIONALITY_WHITESPACE`、`DIRECTIONALITY_OTHER_NEUTRALS`；未定义或未分配的字符返回 `DIRECTIONALITY_UNDEFINED`（值为 `-1`）。返回值是基本类型，不涉及返回原对象。方法不抛异常。

## 示例

<!-- doctest java/lang/Character/CharacterJob003Classification.java#getDirectionality-basic -->
```java
System.out.println("getDirectionality('A') == LEFT_TO_RIGHT -> "
        + (Character.getDirectionality('A') == Character.DIRECTIONALITY_LEFT_TO_RIGHT));
// => getDirectionality('A') == LEFT_TO_RIGHT -> true
System.out.println("getDirectionality('\\u05D0') == RIGHT_TO_LEFT -> "
        + (Character.getDirectionality('\u05D0') == Character.DIRECTIONALITY_RIGHT_TO_LEFT));
// => getDirectionality('\u05D0') == RIGHT_TO_LEFT -> true
System.out.println("getDirectionality('1') == EUROPEAN_NUMBER -> "
        + (Character.getDirectionality('1') == Character.DIRECTIONALITY_EUROPEAN_NUMBER));
// => getDirectionality('1') == EUROPEAN_NUMBER -> true
System.out.println("getDirectionality(' ') == WHITESPACE -> "
        + (Character.getDirectionality(' ') == Character.DIRECTIONALITY_WHITESPACE));
// => getDirectionality(' ') == WHITESPACE -> true
System.out.println("getDirectionality('\\u0378') == UNDEFINED -> "
        + (Character.getDirectionality('\u0378') == Character.DIRECTIONALITY_UNDEFINED));
// => getDirectionality('\u0378') == UNDEFINED -> true
System.out.println("getDirectionality(0x1F600) == OTHER_NEUTRALS -> "
        + (Character.getDirectionality(0x1F600) == Character.DIRECTIONALITY_OTHER_NEUTRALS));
// => getDirectionality(0x1F600) == OTHER_NEUTRALS -> true
System.out.println("getDirectionality('\\uD83D') -> " + Character.getDirectionality('\uD83D')
        + "（char 重载只看单个代码单元）");
// => getDirectionality('\uD83D') -> 0（char 重载只看单个代码单元）
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#getDirectionality-char, java.lang.Character#getDirectionality-int}}

## 参见

- {{Jref java.lang.Character#DIRECTIONALITY_UNDEFINED}} —— 未定义字符的返回值
- {{Jref java.lang.Character#DIRECTIONALITY_LEFT_TO_RIGHT}} —— 从左到右
- {{Jref java.lang.Character#DIRECTIONALITY_RIGHT_TO_LEFT}} —— 从右到左
- {{Jref java.lang.Character#isMirrored}} —— 字符是否需要在从右到左文本中镜像显示
- [`Character`](../index.md) —— 这个类型的全部成员
