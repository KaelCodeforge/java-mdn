---
title: chars()
compat: java.lang.CharSequence#chars
---

# chars()

```java
public IntStream chars()
```

## 描述

返回一个 `IntStream`，逐个输出本序列的 `char` 值并零扩展为 `int`。

每个元素是序列中的一个 `char`（16 位代码单元）做无符号零扩展到 `int` 的结果：普通 BMP 字符直接得到其 `char` 数值，代理项也**原样透传、不做解释**，不会合并成码点。

如果流在读取过程中序列被修改，结果是未定义的。

该方法是一个默认方法。要合并代理对、按 Unicode 码点遍历，见 {{Jref java.lang.CharSequence#codePoints}}。

## 返回值

返回本序列 `char` 值的 `IntStream`，按序列顺序输出，每个 `char` 恰好对应流中的一个元素，元素值为该 `char` 零扩展后的 `int`。

## 示例

<!-- doctest java/lang/CharSequence/CharSequenceJob081.java#chars-basic -->
```java
CharSequence charsCs = "abc";
List<Integer> charsValues = charsCs.chars().boxed().collect(Collectors.toList());
System.out.println("abc 的 chars() -> " + charsValues);
// => abc 的 chars() -> [97, 98, 99]
System.out.println("char 总数 -> " + charsCs.chars().count());
// => char 总数 -> 3
int[] charsArr = "AZ".chars().toArray();
System.out.println("AZ 的 chars() 数组 -> " + Arrays.toString(charsArr));
// => AZ 的 chars() 数组 -> [65, 90]
CharSequence charsMerged = "A\uD83D\uDE00";
List<Integer> charsUnits = charsMerged.chars().boxed().collect(Collectors.toList());
System.out.println("A😀 length() -> " + charsMerged.length() + "，chars() -> " + charsUnits);
// => A😀 length() -> 3，chars() -> [65, 55357, 56832]
System.out.println("字面量 \"abc\".chars().sum() -> " + "abc".chars().sum());
// => 字面量 "abc".chars().sum() -> 294
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.CharSequence#chars}}

## 参见

- {{Jref java.lang.CharSequence#codePoints}} —— 合并代理对，输出码点
- {{Jref java.lang.CharSequence#charAt}} —— 按下标取单个 `char`
- {{Jref java.lang.CharSequence#length}} —— 流的元素个数等于它
- [`CharSequence`](../index.md) —— 这个接口的全部成员
