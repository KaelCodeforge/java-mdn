---
title: String.compareTo()
compat: java.lang.String#compareTo
---

# String.compareTo()

`String` 的 **`compareTo()`** 方法按**字典序**比较两个字符串，返回一个整数：负数表示本字符串排在参数前面，`0` 表示相同，正数表示排在后面。它是 `Comparable<String>` 接口的实现，排序、`TreeMap`、`TreeSet` 都靠它定序。

## 语法

```java
public int compareTo(String anotherString)
```

### 参数

<dl class="api-list">
<dt><code>anotherString</code></dt>
<dd>与此字符串比较的另一个字符串。不能为 <code>null</code>，传 <code>null</code> 抛 <code>NullPointerException</code>。</dd>
</dl>

### 返回值

`0` 表示两个字符串内容相同；负数表示本字符串字典序在前，正数在后。**返回值不是 `-1` / `1`**，而是首个不同字符的 `char` 差值——`"apple".compareTo("apricot")` 返回 `-2`（`'p' - 'r'`），`"apple".compareTo("Apple")` 返回 `32`。

## 描述

比较过程：从下标 `0` 开始逐位比 UTF-16 code unit，找到第一个不同的位置 `k` 就返回 `this.charAt(k) - anotherString.charAt(k)`；一路比完都相同，就返回两个字符串的长度差 `length() - anotherString.length()`，所以 `"app".compareTo("apple")` 是 `-2`。

由此得到几条实用结论：

- **只关心符号，别关心具体数值**。判断大小用 `compareTo(x) < 0`、`> 0`，不要写 `== -1`。
- **前缀相同的字符串按长度定序**，短的在前；空串比任何非空串都小。
- **和 `equals` 的关系**：对 `String` 来说 `compareTo(other) == 0` 与 `equals(other)` 完全等价——两者都要求逐字符一致。但 `Comparable` 契约只是"强烈建议"保持这个一致，并不强制：`new BigDecimal("1.0").compareTo(new BigDecimal("1.00"))` 是 `0`，而 `equals` 是 `false`，所以把它们放进 `TreeSet` 只会剩下一个。
- **它是 code unit 序，不是语言序**。`'Z'`（90）排在 `'a'`（97）前面，中文按 Unicode 码点排而不是拼音。要按语言习惯排序（忽略重音、按拼音/字母表），用 `java.text.Collator`。

`compareTo` 与 `equals` 都是最坏 O(n) 的逐位比较，性能上不存在谁明显更快，决定用哪个的是语义：要相等性用 `equals`，要先后顺序才用 `compareTo`。

## 示例

### 返回值是首处差异的真实差值

<!-- doctest java/lang/String/Compare.java#ct-basic -->
```java
System.out.println("\"apple\".compareTo(\"apricot\") -> " + "apple".compareTo("apricot"));
// => "apple".compareTo("apricot") -> -2
System.out.println("首处不同的字符：'p'(" + (int) 'p' + ") - 'r'(" + (int) 'r' + ") -> " + ('p' - 'r'));
// => 首处不同的字符：'p'(112) - 'r'(114) -> -2
System.out.println("\"apple\".compareTo(\"apple\") -> " + "apple".compareTo("apple"));
// => "apple".compareTo("apple") -> 0
System.out.println("\"apple\".compareTo(\"Apple\") -> " + "apple".compareTo("Apple"));
// => "apple".compareTo("Apple") -> 32
```
<!-- /doctest -->

### 前缀相同时返回长度差

<!-- doctest java/lang/String/Compare.java#ct-prefix -->
```java
System.out.println("\"app\".compareTo(\"apple\") -> " + "app".compareTo("apple"));
// => "app".compareTo("apple") -> -2
System.out.println("\"apple\".compareTo(\"app\") -> " + "apple".compareTo("app"));
// => "apple".compareTo("app") -> 2
System.out.println("\"\".compareTo(\"a\") -> " + "".compareTo("a"));
// => "".compareTo("a") -> -1
```
<!-- /doctest -->

### 与 equals 的关系

<!-- doctest java/lang/String/Compare.java#ct-zero-equals -->
```java
String a = "hello";
String b = "hel" + "lo";
System.out.println("a.compareTo(b) == 0 -> " + (a.compareTo(b) == 0));
// => a.compareTo(b) == 0 -> true
System.out.println("a.equals(b) -> " + a.equals(b));
// => a.equals(b) -> true
System.out.println("a.compareTo(\"Hello\") -> " + a.compareTo("Hello"));
// => a.compareTo("Hello") -> 32
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#compareTo}}

## 参见

- {{Jref java.lang.String#equals}} —— 只问相等，不问大小
- {{Jref java.lang.String#compareToIgnoreCase}} —— 忽略大小写定序
- {{Jref java.lang.String#CASE_INSENSITIVE_ORDER}} —— 现成的不区分大小写 `Comparator`
