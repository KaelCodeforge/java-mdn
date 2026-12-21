---
title: chars()
compat: java.lang.String#chars
---

# chars()

```java
public IntStream chars()
```

## 描述

`String` 的 **`chars()`** 方法把字符串的 UTF-16 **码元**（code unit，即一个 `char`）转成 `IntStream`，每个元素是该码元的无符号值（`char` 零扩展后的 `int`，范围 `0`–`0xFFFF`）。

`chars()` 是流式版的 {{Jref java.lang.String#charAt}}：把逐个下标取值改成一次拿到整串。因为元素是 `char`，所以它给的仍是 **UTF-16 码元值**，BMP 之外的字符会被拆成两半：

| 字符串 | `chars()` 的元素 |
|---|---|
| `"abc"` | `97, 98, 99` |
| `"a😀"` | `97, 55357, 56832`（高代理 + 低代理） |
| `""` | 空流 |

想要真正的字符（码点）用 {{Jref java.lang.String#codePoints}}，它在内部会把代理对合并。判断依据很简单：结果里出现 `0xD800`–`0xDFFF` 区间的数，就说明有字符被拆开了。

使用上有三件事要记住：

- **流只能消费一次**。`IntStream` 和别的 `Stream` 一样，遍历过就废了，需要再遍历时重新调 `s.chars()`（每次调用返回新的流，开销很小）。
- **返回的是 `IntStream`**（`java.util.stream.IntStream`），不是 `Stream<Character>`。要转成对象流得用 `mapToObj`，比如 `s.chars().mapToObj(c -> (char) c)`。
- **打印要看清楚**。`System.out.println(s.chars())` 打印的是流对象的 `toString`（如 `java.util.stream.IntStream@...`），想看到内容得先收集：`.boxed().collect(Collectors.toList())` 或 `Arrays.toString(s.chars().toArray())`。

不需要流的场景下，普通 `for` 循环加 `charAt` 更快也更省内存。

## 返回值

返回 `java.util.stream.IntStream`，每个元素是一个 UTF-16 码元值（`char` 零扩展后的 `int`，`0`–`0xFFFF`），元素个数等于 `length()`。无参数，不抛异常；流是延迟计算的，只有在终端操作（`count`、`toArray`、`forEach`、`collect`……）时才真正遍历。

## 示例

**拿到代码单元序列**

<!-- doctest java/lang/String/CharAccess.java#chars-basic -->
```java
System.out.println("\"abc\".chars()  -> " + java.util.Arrays.toString("abc".chars().toArray()));
// => "abc".chars()  -> [97, 98, 99]
System.out.println("\"abc\".chars().count() -> " + "abc".chars().count());
// => "abc".chars().count() -> 3
System.out.println("\"中文\".chars() -> " + java.util.Arrays.toString("中文".chars().toArray()));
// => "中文".chars() -> [20013, 25991]
System.out.println("\"\".chars().count()    -> " + "".chars().count());
// => "".chars().count()    -> 0
System.out.println("boxed().collect() -> " + "abc".chars().boxed().collect(java.util.stream.Collectors.toList()));
// => boxed().collect() -> [97, 98, 99]
```
<!-- /doctest -->

**与 codePoints() 对比：emoji 被拆成两个元素**

<!-- doctest java/lang/String/CharAccess.java#chars-vs-codepoints -->
```java
String mixed2 = "a\uD83D\uDE00";
System.out.println("mixed.length() -> " + mixed2.length());
// => mixed.length() -> 3
System.out.println("chars()      -> " + java.util.Arrays.toString(mixed2.chars().toArray()));
// => chars()      -> [97, 55357, 56832]
System.out.println("codePoints() -> " + java.util.Arrays.toString(mixed2.codePoints().toArray()));
// => codePoints() -> [97, 128512]
System.out.println("chars() 给出 55357（高代理），codePoints() 才给出 128512");
// => chars() 给出 55357（高代理），codePoints() 才给出 128512
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#chars}}

## 参见

- [`IntStream`](../../../util/stream/IntStream/index.md) —— 本方法返回的流类型，元素是 `int` 码元值
- {{Jref java.lang.String#codePoints}} —— 按码点出流，自动合并代理对
- {{Jref java.lang.String#charAt}} —— 按下标取单个代码单元
- {{Jref java.lang.String#length}} —— 代码单元个数，等于 `chars().count()`
- {{Jref java.lang.String#toCharArray}} —— 想要数组而不是流时用它
