---
title: regionMatches()
compat: java.lang.String#regionMatches
---

# regionMatches()

```java
public boolean regionMatches(int offset, String other, int otherOffset, int length)
public boolean regionMatches(boolean ignoreCase, int offset, String other, int otherOffset, int length)
```

## 描述

`String` 的 **`regionMatches()`** 方法比较**本字符串的一段**与**另一个字符串的一段**是否逐字符相同，共有两个重载：区分大小写的四参版本，和多一个 `ignoreCase` 开关的五参版本。

语义：比较 `this` 从 `offset` 开始的 `length` 个字符，与 `other` 从 `otherOffset` 开始的 `length` 个字符，两个区间都左闭右开。`offset` 与 `otherOffset` 指的是**各自字符串**里的下标，互不相干——本字符串取一段、参数字符串取另一段，两个起点可以完全不同，`length` 是**长度**而不是结束下标。

两个重载共有的行为：

- **越界不抛异常，只返回 `false`**。触发条件有四种：`offset < 0`、`otherOffset < 0`、`offset + length > length()`、`otherOffset + length > other.length()`。与 `substring` / `charAt` 一越界就抛 `IndexOutOfBoundsException` 不同，这里把「区间不合法」当成「不相等」处理，适合防御式地扫描输入。
- `length == 0` 是例外——空区间永远相等，返回 `true`。
- `other` 传 `null` 抛 `NullPointerException`，这是唯一的异常来源。
- 比较单位是 UTF-16 `char`：`length` 按 `char` 计，区间若把代理对切成两半，比的就是半个字符。
- `length` 传负数属于无效输入，实测返回 `true`（逐字符的循环一次也不执行），不要依赖这个行为。

与相近方法的关系：{{Jref java.lang.String#startsWith-String-int}} 相当于 `regionMatches(offset, prefix, 0, prefix.length())`；需要拿到那段内容再比较时用 `substring` 后 `equals`，代价是新建对象。

### regionMatches(int, String, int, int)

<span id="regionMatches-int-String-int-int"></span>

```java
public boolean regionMatches(int offset, String other, int otherOffset, int length)
```

区分大小写的版本。要区分大小写就写它，别写成 `regionMatches(false, ...)`——选哪个重载是表达意图的问题，不是性能问题。

### regionMatches(boolean, int, String, int, int)

比四参版本多一个 `ignoreCase` 开关，其余语义完全相同。`ignoreCase` 为 `true` 时逐个字符折叠大小写再比较：先按 `Character.toUpperCase` 比一次，仍不等再按 `Character.toLowerCase` 比一次——与 {{Jref java.lang.String#equalsIgnoreCase}} 同一套折叠规则，不读默认 `Locale`。范围判断、`length == 0`、`null` 抛 `NullPointerException` 的行为都与四参版本一致。

## 参数

<dl class="api-list">
<dt><code>offset</code></dt>
<dd>本字符串中待比较区间的起点下标（含），从 0 开始；不能为负。</dd>
<dt><code>other</code></dt>
<dd>另一个要比较的字符串，不能为 <code>null</code>。</dd>
<dt><code>otherOffset</code></dt>
<dd><code>other</code> 中待比较区间的起点下标（含），从 0 开始；不能为负。</dd>
<dt><code>length</code></dt>
<dd>要比较的字符数（按 UTF-16 <code>char</code> 计），不是结束下标。</dd>
<dt><code>ignoreCase</code></dt>
<dd>仅五参重载有：为 <code>true</code> 时忽略大小写比较（按 <code>Character.toUpperCase</code> / <code>Character.toLowerCase</code> 折叠，不依赖默认 <code>Locale</code>）；四参重载等价于传 <code>false</code>。</dd>
</dl>

## 返回值

两个重载都返回 `boolean`：两段区间逐字符相同返回 `true`。`length` 小于等于 `0` 时是**空区间，直接返回 `true`**（不抛异常）；区间越界返回 `false`；`other` 为 `null` 抛 `NullPointerException`。

## 示例

<!-- doctest java/lang/String/Compare.java#rm-basic -->
```java
String s = "Hello, World";
System.out.println("s.regionMatches(7, \"World\", 0, 5) -> " + s.regionMatches(7, "World", 0, 5));
// => s.regionMatches(7, "World", 0, 5) -> true
System.out.println("s.regionMatches(0, \"hello\", 0, 5) -> " + s.regionMatches(0, "hello", 0, 5));
// => s.regionMatches(0, "hello", 0, 5) -> false
System.out.println("s.regionMatches(1, \"ello!\", 0, 4) -> " + s.regionMatches(1, "ello!", 0, 4));
// => s.regionMatches(1, "ello!", 0, 4) -> true
```
<!-- /doctest -->

越界返回 `false` 而不抛异常，见上面的通用规则。

<!-- doctest java/lang/String/Compare.java#rm-range -->
```java
System.out.println("\"Hello\".regionMatches(0, \"Hello\", 0, 10) -> " + "Hello".regionMatches(0, "Hello", 0, 10));
// => "Hello".regionMatches(0, "Hello", 0, 10) -> false
System.out.println("\"Hello\".regionMatches(0, \"Hi\", 0, 5) -> " + "Hello".regionMatches(0, "Hi", 0, 5));
// => "Hello".regionMatches(0, "Hi", 0, 5) -> false
System.out.println("\"Hello\".regionMatches(0, \"Hello\", 0, 5) -> " + "Hello".regionMatches(0, "Hello", 0, 5));
// => "Hello".regionMatches(0, "Hello", 0, 5) -> true
System.out.println("\"Hello\".regionMatches(0, \"Hello\", 0, 0) -> " + "Hello".regionMatches(0, "Hello", 0, 0));
// => "Hello".regionMatches(0, "Hello", 0, 0) -> true
System.out.println("\"Hello\".regionMatches(-1, \"Hello\", 0, 2) -> " + "Hello".regionMatches(-1, "Hello", 0, 2));
// => "Hello".regionMatches(-1, "Hello", 0, 2) -> false
```
<!-- /doctest -->

<!-- doctest java/lang/String/Compare.java#rm-vs-substring -->
```java
String s2 = "Hello, World";
System.out.println("s.regionMatches(0, \"Hello\", 0, 5) -> " + s2.regionMatches(0, "Hello", 0, 5));
// => s.regionMatches(0, "Hello", 0, 5) -> true
System.out.println("s.startsWith(\"Hello\") -> " + s2.startsWith("Hello"));
// => s.startsWith("Hello") -> true
System.out.println("s.regionMatches(7, \"World\", 0, 5) -> " + s2.regionMatches(7, "World", 0, 5));
// => s.regionMatches(7, "World", 0, 5) -> true
System.out.println("s.substring(7).equals(\"World\") -> " + s2.substring(7).equals("World"));
// => s.substring(7).equals("World") -> true
```
<!-- /doctest -->

**String.regionMatches(boolean, int, String, int, int)**

<span id="regionMatches-boolean-int-String-int-int"></span>

```java
public boolean regionMatches(boolean ignoreCase, int offset, String other, int otherOffset, int length)
```

比四参版本多一个 `ignoreCase` 开关，其余语义完全相同：传 `false` 时与四参版本行为一致。

`ignoreCase` 为 `true` 时逐个字符折叠大小写再比较：每个字符先按 `Character.toUpperCase` 比一次，仍不等再按 `Character.toLowerCase` 比一次——与 {{Jref java.lang.String#equalsIgnoreCase}} 同一套折叠规则。这套规则**不读默认 `Locale`**，所以土耳其语环境下 `"I".regionMatches(true, 0, "i", 0, 1)` 也是 `true`，而 `toLowerCase().equals()` 在那里是 `false`。

范围判断、`length == 0`、`null` 抛 NPE 的行为都与四参版本一致，见通用规则。

<!-- doctest java/lang/String/Compare.java#rmi-basic -->
```java
String s3 = "Hello, World";
System.out.println("(true, 0, \"hello\", 0, 5) -> " + s3.regionMatches(true, 0, "hello", 0, 5));
// => (true, 0, "hello", 0, 5) -> true
System.out.println("(0, \"hello\", 0, 5) -> " + s3.regionMatches(0, "hello", 0, 5));
// => (0, "hello", 0, 5) -> false
System.out.println("(true, 7, \"WORLD\", 0, 5) -> " + s3.regionMatches(true, 7, "WORLD", 0, 5));
// => (true, 7, "WORLD", 0, 5) -> true
System.out.println("(true, 7, \"WORLD\", 0, 4) -> " + s3.regionMatches(true, 7, "WORLD", 0, 4));
// => (true, 7, "WORLD", 0, 4) -> true
```
<!-- /doctest -->

<!-- doctest java/lang/String/Compare.java#rmi-range -->
```java
System.out.println("\"Hello\".regionMatches(true, 0, \"Hello\", 0, 10) -> " + "Hello".regionMatches(true, 0, "Hello", 0, 10));
// => "Hello".regionMatches(true, 0, "Hello", 0, 10) -> false
System.out.println("\"Hello\".regionMatches(true, 4, \"Hello\", 0, 5) -> " + "Hello".regionMatches(true, 4, "Hello", 0, 5));
// => "Hello".regionMatches(true, 4, "Hello", 0, 5) -> false
System.out.println("\"Hello\".regionMatches(true, 0, \"Hello\", 0, 0) -> " + "Hello".regionMatches(true, 0, "Hello", 0, 0));
// => "Hello".regionMatches(true, 0, "Hello", 0, 0) -> true
```
<!-- /doctest -->

<!-- doctest java/lang/String/Compare.java#rmi-turkish -->
```java
Locale tr3 = new Locale("tr");
System.out.println("\"I\".regionMatches(true, 0, \"i\", 0, 1) -> " + "I".regionMatches(true, 0, "i", 0, 1));
// => "I".regionMatches(true, 0, "i", 0, 1) -> true
System.out.println("土耳其语 \"I\".toLowerCase(tr3) 的码点 -> U+" + Integer.toHexString("I".toLowerCase(tr3).charAt(0)));
// => 土耳其语 "I".toLowerCase(tr3) 的码点 -> U+131
System.out.println("\"I\".toLowerCase(tr3).equals(\"i\".toLowerCase(tr3)) -> " + "I".toLowerCase(tr3).equals("i".toLowerCase(tr3)));
// => "I".toLowerCase(tr3).equals("i".toLowerCase(tr3)) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#regionMatches-boolean-int-String-int-int, java.lang.String#regionMatches-int-String-int-int}}

## 参见

- {{Jref java.lang.String#equalsIgnoreCase}} —— 整串忽略大小写比较，同一套折叠规则
- {{Jref java.lang.String#startsWith-String-int}} —— 从某个下标起判断前缀，相当于区间比较的特例
- {{Jref java.lang.String#toLowerCase-Locale}} —— 依赖区域设置的大小写转换，与折叠规则的差别
