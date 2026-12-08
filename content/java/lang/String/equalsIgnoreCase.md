---
title: String.equalsIgnoreCase()
compat: java.lang.String#equalsIgnoreCase
---

# String.equalsIgnoreCase()

`String` 的 **`equalsIgnoreCase()`** 方法按**忽略大小写**的方式比较两个字符串：长度相同、且每一对字符经大小写折叠后相同，才返回 `true`。

## 语法

```java
public boolean equalsIgnoreCase(String anotherString)
```

### 参数

<dl class="api-list">
<dt><code>anotherString</code></dt>
<dd>与此字符串比较的另一个字符串。可以传 <code>null</code>，不会抛异常，直接返回 <code>false</code>。</dd>
</dl>

### 返回值

忽略大小写后内容相同返回 `true`，否则返回 `false`。长度不同、参数为 `null`、字符折叠后仍不同（全角字母、emoji 等）都返回 `false`。

## 描述

判定规则只有三步：

1. 两个引用相同（`this == anotherString`）时直接 `true`；
2. `length()` 不同直接 `false`——它只按 `char` 逐位比较，不做任何跨字符边界的处理；
3. 逐位比较：先比 `Character.toUpperCase(c)`，仍不等再比 `Character.toLowerCase(c)`，还不等就 `false`。

折叠用的是 `Character` 里**与区域设置无关**的规则，所以结果不受默认 `Locale` 影响：`"I".equalsIgnoreCase("i")` 在任何 JVM 上都是 `true`。

这正是它和 `toLowerCase().equals()` 的分水岭。`toLowerCase()` 走默认 `Locale` 的规则，土耳其语区域里 `I` 的小写是 `ı`（U+0131），于是 `"I".toLowerCase().equals("i".toLowerCase())` 会变成 `false`，而 `equalsIgnoreCase` 依然 `true`。要按某个语言的大小写规则比较，显式用 `toLowerCase(Locale)`；要按语言的排序和重音规则比较，用 `java.text.Collator`。

它也不做任何归一化：全角 `Ａ` 与 `a`、`é` 与 `e`、`😀` 与 `😁` 全部算不同，字符折不出来就返回 `false`。

## 示例

### 基本比较

<!-- doctest java/lang/String/Compare.java#eic-basic -->
```java
System.out.println("\"Hello\".equalsIgnoreCase(\"HELLO\") -> " + "Hello".equalsIgnoreCase("HELLO"));
// => "Hello".equalsIgnoreCase("HELLO") -> true
System.out.println("\"Hello\".equalsIgnoreCase(\"hello!\") -> " + "Hello".equalsIgnoreCase("hello!"));
// => "Hello".equalsIgnoreCase("hello!") -> false
System.out.println("\"Hello\".equalsIgnoreCase(null) -> " + "Hello".equalsIgnoreCase(null));
// => "Hello".equalsIgnoreCase(null) -> false
```
<!-- /doctest -->

### 与 toLowerCase 比较的差异

<!-- doctest java/lang/String/Compare.java#eic-locale -->
```java
Locale tr = new Locale("tr");
System.out.println("\"I\".equalsIgnoreCase(\"i\") -> " + "I".equalsIgnoreCase("i"));
// => "I".equalsIgnoreCase("i") -> true
System.out.println("土耳其语 \"I\".toLowerCase(tr) 的码点 -> U+" + Integer.toHexString("I".toLowerCase(tr).charAt(0)));
// => 土耳其语 "I".toLowerCase(tr) 的码点 -> U+131
System.out.println("\"I\".toLowerCase(tr).equals(\"i\".toLowerCase(tr)) -> " + "I".toLowerCase(tr).equals("i".toLowerCase(tr)));
// => "I".toLowerCase(tr).equals("i".toLowerCase(tr)) -> false
System.out.println("英文 Locale 下同样两个字符 -> " + "I".toLowerCase(Locale.ENGLISH).equals("i".toLowerCase(Locale.ENGLISH)));
// => 英文 Locale 下同样两个字符 -> true
```
<!-- /doctest -->

### 折叠不出来的字符

<!-- doctest java/lang/String/Compare.java#eic-rules -->
```java
System.out.println("长度不同：\"abc\" 与 \"ab\" -> " + "abc".equalsIgnoreCase("ab"));
// => 长度不同："abc" 与 "ab" -> false
System.out.println("全角字母：\"Ａbc\" 与 \"abc\" -> " + "\uFF21bc".equalsIgnoreCase("abc"));
// => 全角字母："Ａbc" 与 "abc" -> false
System.out.println("代理对：😀 与 😁 -> " + "\uD83D\uDE00".equalsIgnoreCase("\uD83D\uDE01"));
// => 代理对：😀 与 😁 -> false
System.out.println("代理对：😀 与 😀 -> " + "\uD83D\uDE00".equalsIgnoreCase("\uD83D\uDE00"));
// => 代理对：😀 与 😀 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#equalsIgnoreCase}}

## 参见

- {{Jref java.lang.String#equals}} —— 大小写敏感的版本
- {{Jref java.lang.String#compareToIgnoreCase}} —— 忽略大小写地比较大小
- {{Jref java.lang.String#regionMatches-boolean-int-String-int-int}} —— 只比较其中一段
- {{Jref java.lang.String#toLowerCase-Locale}} —— 依赖区域设置的大小写转换
