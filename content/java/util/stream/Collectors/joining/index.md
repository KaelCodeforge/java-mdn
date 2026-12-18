---
title: joining()
compat: java.util.stream.Collectors#joining
---

# joining()

```java
public static Collector<CharSequence, ?, String> joining()
public static Collector<CharSequence, ?, String> joining(CharSequence delimiter)
public static Collector<CharSequence, ?, String> joining(CharSequence delimiter, CharSequence prefix, CharSequence suffix)
```

## 描述

`Collectors` 的 **`joining`** 返回一个把 `CharSequence` 元素按遇到顺序拼接成 `String` 的收集器，共 3 个重载：

- `joining()`：直接首尾相接，不加分隔符。
- `joining(delimiter)`：相邻元素之间插入 `delimiter`。
- `joining(delimiter, prefix, suffix)`：除分隔符外，在结果开头加 `prefix`、结尾加 `suffix`。

元素类型必须是 `CharSequence`（`String`、`StringBuilder`、`StringBuffer` 都可以）；数字等其它类型要先经过 `map(Object::toString)` 再收集。

## 参数

<dl class="api-list">
<dt><code>delimiter</code></dt>
<dd>相邻元素之间插入的分隔符。</dd>
<dt><code>prefix</code></dt>
<dd>放在拼接结果最前面的字符序列。</dd>
<dt><code>suffix</code></dt>
<dd>放在拼接结果最后面的字符序列。</dd>
</dl>

## 返回值

返回 `Collector<CharSequence, ?, String>`，三个重载的结果都是按遇到顺序拼接出的 `String`。

- 空流：不带前后缀的重载返回空串 `""`；带 `prefix` / `suffix` 时返回 `prefix + suffix`（例如 `joining(", ", "[", "]")` 对空流得到 `"[]"`）。
- 只有一个元素时不会出现分隔符，前后缀仍会保留。

## 示例

**无分隔符、带分隔符与空流**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Basic.java#joining-basic -->
```java
System.out.println("joining() 空流 = [" + Stream.<String>empty().collect(Collectors.joining()) + "]");
// => joining() 空流 = []
System.out.println("joining() 拼接 = " + Stream.of("a", "b", "c").collect(Collectors.joining()));
// => joining() 拼接 = abc
System.out.println("joining(\", \") = " + Stream.of("a", "b", "c").collect(Collectors.joining(", ")));
// => joining(", ") = a, b, c
System.out.println("joining 单个元素 = " + Stream.of("only").collect(Collectors.joining(", ")));
// => joining 单个元素 = only
System.out.println("joining 空流 = [" + Stream.<String>empty().collect(Collectors.joining(", ")) + "]");
// => joining 空流 = []
```
<!-- /doctest -->

**带前后缀**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Basic.java#joining-prefix-suffix -->
```java
String withBrackets = Stream.of("1", "2", "3")
        .collect(Collectors.joining(", ", "[", "]"));
System.out.println("joining(\", \", \"[\", \"]\") = " + withBrackets);
// => joining(", ", "[", "]") = [1, 2, 3]
System.out.println("空流带前后缀 = "
        + Stream.<String>empty().collect(Collectors.joining(", ", "[", "]")));
// => 空流带前后缀 = []
```
<!-- /doctest -->

**拼接 StringBuilder 与 StringBuffer**

<!-- doctest java/util/stream/Collectors/CollectorsJob045Basic.java#joining-charsequence -->
```java
String sbJoined = Stream.<CharSequence>of(new StringBuilder("x"), new StringBuilder("y"), new StringBuffer("z"))
        .collect(Collectors.joining("-"));
System.out.println("拼接 StringBuilder/StringBuffer = " + sbJoined);
// => 拼接 StringBuilder/StringBuffer = x-y-z
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collectors#joining, java.util.stream.Collectors#joining-CharSequence, java.util.stream.Collectors#joining-CharSequence-CharSequence-CharSequence}}

## 参见

- {{Jref java.util.stream.Collectors#mapping}}：先转换元素再拼接
- {{Jref java.util.stream.Collectors#toList}}：收集为列表
- {{Jref java.util.stream.Collectors#reducing}}：自定义字符串归约
- [`Collectors`](../index.md)：这个类型的全部成员
