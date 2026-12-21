---
title: StringTokenizer(...)
compat: java.util.StringTokenizer#constructors
---

# StringTokenizer(...)

```java
public StringTokenizer(String string)
public StringTokenizer(String string, String delimiter)
public StringTokenizer(String string, String delimiter, boolean returnDelims)
```

## 描述

`StringTokenizer` 的构造器用于为指定字符串创建分词器：可以只传字符串使用默认分隔符，也可以指定分隔符字符集合，并决定是否把分隔符本身也作为 token 返回。

- 单参数重载使用默认分隔符集合，即空格、制表符 `\t`、换行符 `\n`、回车符 `\r` 和换页符 `\f`；分隔符字符本身不会作为 token 返回。
- 双参数重载以 `delimiter` 中的每个字符作为分隔符，分隔符字符本身不会作为 token 返回。注意：`delimiter` 为 `null` 时构造器**不会**抛异常，但对得到的对象调用其他方法可能抛 `NullPointerException`。
- 三参数重载同样以 `delimiter` 中所有字符作为分隔符。若 `returnDelims` 为 `true`，分隔符字符也会作为 token 返回，每个分隔符对应一个长度为 1 的字符串；若为 `false`，分隔符被跳过，只起分隔作用。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要解析的字符串。</dd>
<dt><code>delimiter</code></dt>
<dd>分隔符字符集合；其中出现的每个字符都视为分隔符（后两个重载使用）。</dd>
<dt><code>returnDelims</code></dt>
<dd>是否把分隔符也作为 token 返回（仅三参数重载）。<code>true</code> 时每个分隔符单独返回，<code>false</code> 时只分隔、不返回。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 为 `null` | `NullPointerException` |
| `delimiter` 为 `null` 后再调用 `hasMoreTokens`、`nextToken`、`countTokens` 等方法 | `NullPointerException`（构造器本身不抛） |

## 示例

**默认分隔符与自定义分隔符**

<!-- doctest java/util/StringTokenizer/StringTokenizerJob084.java#constructors-default -->
```java
StringTokenizer st = new StringTokenizer("this is a test");
while (st.hasMoreTokens()) {
    System.out.println(st.nextToken());
// => this
// => is
// => a
// => test
}
```
<!-- /doctest -->

<!-- doctest java/util/StringTokenizer/StringTokenizerJob084.java#constructors-delim -->
```java
StringTokenizer csv = new StringTokenizer("a,b,,c", ",");
System.out.println("count=" + csv.countTokens());
// => count=3
while (csv.hasMoreTokens()) {
    System.out.println("token=[" + csv.nextToken() + "]");
// => token=[a]
// => token=[b]
// => token=[c]
}
```
<!-- /doctest -->

**returnDelims 为 true 与 false 的区别**

<!-- doctest java/util/StringTokenizer/StringTokenizerJob084.java#constructors-returnDelims -->
```java
StringTokenizer keep = new StringTokenizer("a,b", ",", true);
StringBuilder kept = new StringBuilder();
while (keep.hasMoreTokens()) {
    kept.append("[").append(keep.nextToken()).append("]");
}
System.out.println("returnDelims=true -> " + kept);
// => returnDelims=true -> [a][,][b]
StringTokenizer skip = new StringTokenizer("a,b", ",", false);
StringBuilder skipped = new StringBuilder();
while (skip.hasMoreTokens()) {
    skipped.append("[").append(skip.nextToken()).append("]");
}
System.out.println("returnDelims=false -> " + skipped);
// => returnDelims=false -> [a][b]
```
<!-- /doctest -->

**null 参数的边界行为**

<!-- doctest java/util/StringTokenizer/StringTokenizerJob084.java#constructors-null -->
```java
try {
    new StringTokenizer(null);
} catch (NullPointerException e) {
    System.out.println("str 为 null 构造时 -> " + e.getClass().getSimpleName());
// => str 为 null 构造时 -> NullPointerException
}
StringTokenizer nullDelim = new StringTokenizer("a b", null);
System.out.println("delim 为 null 构造成功");
// => delim 为 null 构造成功
try {
    nullDelim.hasMoreTokens();
} catch (NullPointerException e) {
    System.out.println("之后调用 hasMoreTokens -> " + e.getClass().getSimpleName());
// => 之后调用 hasMoreTokens -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.StringTokenizer#StringTokenizer-String, java.util.StringTokenizer#StringTokenizer-String-String, java.util.StringTokenizer#StringTokenizer-String-String-boolean}}

## 参见

- {{Jref java.util.StringTokenizer#nextToken}} —— 取出下一个 token
- {{Jref java.util.StringTokenizer#hasMoreTokens}} —— 判断是否还有 token
- [`StringTokenizer`](../index.md) —— 这个类型的全部成员
