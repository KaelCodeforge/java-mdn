---
title: String.compareToIgnoreCase()
compat: java.lang.String#compareToIgnoreCase
---

# String.compareToIgnoreCase()

`String` 的 **`compareToIgnoreCase()`** 方法按字典序比较两个字符串，但**先把字符折叠成同一大小写再比**，所以 `"apple"` 与 `"APPLE"` 视为相同（返回 `0`）。

## 语法

```java
public int compareToIgnoreCase(String str)
```

### 参数

<dl class="api-list">
<dt><code>str</code></dt>
<dd>与此字符串比较的另一个字符串。不能为 <code>null</code>，传 <code>null</code> 抛 <code>NullPointerException</code>。</dd>
</dl>

### 返回值

折叠大小写后完全一致返回 `0`；否则返回首个差异位置上两个**折叠后**字符的差值，正负含义与 {{Jref java.lang.String#compareTo}} 相同（负数表示本字符串在前）。因此它的绝对值同样可能不是 `1`。

## 描述

做法是逐位折叠比较：对每一对字符先取 `Character.toUpperCase`，不等再取 `Character.toLowerCase`，全部相等则视为相同；一旦不一致就返回差值。

折叠规则来自 `Character`，**不读默认 `Locale`**：`"I".compareToIgnoreCase("i")` 在任何 JVM 上都是 `0`。同理，它也不做归一化——全角 `Ａ` 与 `a`、`é` 与 `e` 依然不同。

几个要点：

- 返回值的具体数值不要依赖。它是"折叠后字符"的差，方向可能和 `compareTo` 完全相反：`"a".compareTo("B")` 是 `31`，`"a".compareToIgnoreCase("B")` 是 `-1`（`'A' - 'B'`）。
- 只关心符号：`compareToIgnoreCase(x) < 0`。
- 与 `equalsIgnoreCase` 的关系：`compareToIgnoreCase(x) == 0` 与 `equalsIgnoreCase(x)` 一致，前者多了大小关系。
- 与 `Collator` 的区别：它只折叠大小写，不处理重音、变体、语言习惯（比如德语 `ß` 与 `ss`、中文拼音序）。需要语言相关排序时用 `java.text.Collator`，并把 strength 设成 `PRIMARY` 之类。
- 静态字段 {{Jref java.lang.String#CASE_INSENSITIVE_ORDER}} 就是基于这个语义的 `Comparator<String>`，给 `TreeMap`、`Collections.sort` 直接复用。

## 示例

### 基本行为

<!-- doctest java/lang/String/Compare.java#ctic-basic -->
```java
System.out.println("\"apple\".compareToIgnoreCase(\"APRICOT\") -> " + "apple".compareToIgnoreCase("APRICOT"));
// => "apple".compareToIgnoreCase("APRICOT") -> -2
System.out.println("\"APPLE\".compareToIgnoreCase(\"apple\") -> " + "APPLE".compareToIgnoreCase("apple"));
// => "APPLE".compareToIgnoreCase("apple") -> 0
System.out.println("\"a\".compareToIgnoreCase(\"B\") -> " + "a".compareToIgnoreCase("B"));
// => "a".compareToIgnoreCase("B") -> -1
```
<!-- /doctest -->

### 与 compareTo 对比

<!-- doctest java/lang/String/Compare.java#ctic-vs-compareto -->
```java
System.out.println("\"apple\".compareTo(\"Apple\") -> " + "apple".compareTo("Apple"));
// => "apple".compareTo("Apple") -> 32
System.out.println("\"apple\".compareToIgnoreCase(\"Apple\") -> " + "apple".compareToIgnoreCase("Apple"));
// => "apple".compareToIgnoreCase("Apple") -> 0
System.out.println("\"APPLE\".compareTo(\"apple\") -> " + "APPLE".compareTo("apple"));
// => "APPLE".compareTo("apple") -> -32
System.out.println("\"APPLE\".compareToIgnoreCase(\"apple\") -> " + "APPLE".compareToIgnoreCase("apple"));
// => "APPLE".compareToIgnoreCase("apple") -> 0
```
<!-- /doctest -->

### 不受默认 Locale 影响

<!-- doctest java/lang/String/Compare.java#ctic-locale -->
```java
Locale tr2 = new Locale("tr");
System.out.println("\"I\".compareToIgnoreCase(\"i\") -> " + "I".compareToIgnoreCase("i"));
// => "I".compareToIgnoreCase("i") -> 0
System.out.println("土耳其语 \"I\".toLowerCase(tr2) 的码点 -> U+" + Integer.toHexString("I".toLowerCase(tr2).charAt(0)));
// => 土耳其语 "I".toLowerCase(tr2) 的码点 -> U+131
System.out.println("\"I\".toLowerCase(tr2).compareTo(\"i\".toLowerCase(tr2)) -> " + "I".toLowerCase(tr2).compareTo("i".toLowerCase(tr2)));
// => "I".toLowerCase(tr2).compareTo("i".toLowerCase(tr2)) -> 200
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#compareToIgnoreCase}}

## 参见

- {{Jref java.lang.String#compareTo}} —— 区分大小写的字典序比较
- {{Jref java.lang.String#equalsIgnoreCase}} —— 只问相等，忽略大小写
- {{Jref java.lang.String#CASE_INSENSITIVE_ORDER}} —— 同一语义的现成比较器
