---
title: codePoints()
compat: java.lang.CharSequence#codePoints
---

# codePoints()

```java
public IntStream codePoints()
```

## 描述

返回一个 `IntStream`，输出本序列的 Unicode 码点值。

序列中遇到的代理对会像 `Character.toCodePoint` 那样合并成一个码点再送入流；其他所有代码单元，包括普通 BMP 字符、未配对的孤立代理项以及未定义的代码单元，都被零扩展为 `int` 值后直接送入流。

因此对于包含代理对的文本，`codePoints().count()` 得到的是**字符（码点）数**，可能小于 `length()` 的 `char` 数；而孤立的代理项不会被合并，仍各自作为一个值输出。

如果流在读取过程中序列被修改，结果是未定义的。该方法是一个默认方法。

## 返回值

返回本序列 Unicode 码点组成的 `IntStream`，按序列顺序输出：代理对合并后的增补码点以及零扩展的单个代码单元依次作为流的元素。

## 示例

<!-- doctest java/lang/CharSequence/CharSequenceJob081.java#codePoints-basic -->
```java
CharSequence cpAscii = "abc";
System.out.println("abc 的 codePoints() -> " + cpAscii.codePoints().boxed().collect(Collectors.toList()));
// => abc 的 codePoints() -> [97, 98, 99]
CharSequence cpMerged = "A\uD83D\uDE00";
List<Integer> cpValues = cpMerged.codePoints().boxed().collect(Collectors.toList());
System.out.println("A😀 的 codePoints() -> " + cpValues);
// => A😀 的 codePoints() -> [65, 128512]
System.out.println("codePoints 数量 -> " + cpMerged.codePoints().count());
// => codePoints 数量 -> 2
CharSequence cpLone = "A\uD83D";
System.out.println("孤立高代理的 codePoints() -> " + cpLone.codePoints().boxed().collect(Collectors.toList()));
// => 孤立高代理的 codePoints() -> [65, 55357]
System.out.println("String 字面量 \"😀\".codePoints().sum() -> " + "\uD83D\uDE00".codePoints().sum());
// => String 字面量 "😀".codePoints().sum() -> 128512
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.CharSequence#codePoints}}

## 参见

- {{Jref java.lang.CharSequence#chars}} —— 不合并代理对，按 `char` 代码单元输出
- {{Jref java.lang.CharSequence#length}} —— 按 `char` 计数，与码点数可能不同
- {{Jref java.lang.CharSequence#charAt}} —— 按下标取单个 `char`
- [`CharSequence`](../index.md) —— 这个接口的全部成员
