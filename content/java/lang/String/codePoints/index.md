---
title: codePoints()
compat: java.lang.String#codePoints
---

# codePoints()

```java
public IntStream codePoints()
```

## 描述

`String` 的 **`codePoints()`** 方法把字符串的 Unicode 码点变成一个 `IntStream`，每个元素是一个完整的字符（可能是 `0x10000` 以上的值）。

`codePoints()` 是处理「字符」而不是「代码单元」的流式入口：代理对在流里只出现一次，值就是完整码点。同一个 emoji 在三个 API 上的表现：

| 调用 | `"a😀"` |
|---|---|
| `length()` | `3` |
| `chars()` | `97, 55357, 56832` |
| `codePoints()` | `97, 128512` |

常见用法：

- 计数：`s.codePoints().count()`，得到 `long`，等价于 {{Jref java.lang.String#codePointCount}}。
- 过滤 / 处理单个字符：`s.codePoints().filter(cp -> cp > 0x7F).forEach(...)`。
- 转回字符串：把码点塞回 `int[]`，再用 `new String(cps, 0, cps.length)`；单个码点用 `new String(Character.toChars(cp))` 或先 `mapToObj` 再收集。
- 转成集合：`s.codePoints().boxed().collect(Collectors.toList())`，`collect` 需要 `import java.util.stream.Collectors`。

注意它同样是**延迟、单次**的流；`System.out.println(s.codePoints())` 只会打印流的对象标识，看不到内容。纯遍历场景下普通的 `for` + `codePointAt` 循环更轻量。

## 返回值

`java.util.stream.IntStream`，元素个数等于 `codePointCount(0, length())`。无参数，不抛异常；流延迟计算，只能消费一次。

## 示例

**逐个打印码点**

<!-- doctest java/lang/String/CharAccess.java#code-points-basic -->
```java
String cpSource = "a\uD83D\uDE00中";
System.out.println("cpSource = " + cpSource + "，length() -> " + cpSource.length());
// => cpSource = a😀中，length() -> 4
System.out.println("codePoints().count() -> " + cpSource.codePoints().count());
// => codePoints().count() -> 3
System.out.println("BMP 之外的码点个数   -> " + cpSource.codePoints().filter(cp -> cp > 0xFFFF).count());
// => BMP 之外的码点个数   -> 1
cpSource.codePoints().mapToObj(cp -> "U+" + Integer.toHexString(cp).toUpperCase()).forEach(cp -> System.out.println("码点 " + cp));
// => 码点 U+61
// => 码点 U+1F600
// => 码点 U+4E2D
```
<!-- /doctest -->

**码点数组能还原成原字符串**

<!-- doctest java/lang/String/CharAccess.java#code-points-back-to-string -->
```java
String pair2 = "\uD83D\uDE00\uD842\uDFB7";
int[] cps = pair2.codePoints().toArray();
String rebuilt = new String(cps, 0, cps.length);
System.out.println("pair.length() -> " + pair2.length() + "，码点数 -> " + cps.length);
// => pair.length() -> 4，码点数 -> 2
System.out.println("码点 -> " + java.util.Arrays.toString(cps));
// => 码点 -> [128512, 134071]
System.out.println("按码点重建 -> " + rebuilt + "，与原文 equals -> " + rebuilt.equals(pair2));
// => 按码点重建 -> 😀𠮷，与原文 equals -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#codePoints}}

## 参见

- [`IntStream`](../../../util/stream/IntStream/index.md) —— 本方法返回的流类型，元素是 Unicode 码点对应的 `int`
- {{Jref java.lang.String#chars}} —— 按 UTF-16 码元出流，代理对会被拆成两半
- {{Jref java.lang.String#codePointCount}} —— 不用建流就能数码点个数
- {{Jref java.lang.String#codePointAt}} —— 按下标取单个码点
- {{Jref java.lang.String#String-int-int-int}} —— 用 `int[]` 码点数组构造字符串
