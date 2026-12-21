---
title: replace()
compat: java.lang.String#replace
---

# replace()

```java
// 单字符：长度不变
public String replace(char oldChar, char newChar)

// 子串：长度可变，可删可增
public String replace(CharSequence target, CharSequence replacement)
```

## 描述

`String.replace()` 有两个重载，都做**全量、字面**替换：把字符串里所有出现的待替换内容换成新内容，返回替换后的字符串。`char` 版本换单个字符、长度不变，`CharSequence` 版本换任意长度的子串、长度可以变。两个都不是正则。

**参数按字面量解释**

这是 `replace` 和 `replaceAll` / `replaceFirst` 唯一的分界线：

| 方法 | 待替换的内容 | 替换成的文本 | 换几次 |
|---|---|---|---|
| `replace(char, char)` | 单个字符 | 单个字符 | 全部 |
| `replace(CharSequence, CharSequence)` | 字面子串 | 字面文本 | 全部 |
| {{Jref java.lang.String#replaceAll}} | 正则表达式 | 支持 `$1` 组引用 | 全部 |
| {{Jref java.lang.String#replaceFirst}} | 正则表达式 | 支持 `$1` 组引用 | 第一个 |

所以 `"v1.2.3".replace('.', '-')` 得到 `v1-2-3`；同样的正则写法 `replaceAll(".", "-")` 得到 `-----`，因为 `.` 在正则里匹配任意字符。这类需求优先用 `replace`：不会踩元字符，也不用付出编译正则的代价。

**`\` 和 `$` 都没有特殊含义**

最容易踩的是从正则写法里搬过来的双反斜杠：`replace("\\.", "-")` 在字面量语义下找的是「反斜杠 + 句号」两个字符，通常一个都换不掉。要换句号直接写 `replace(".", "-")`。

替换文本里的 `$1`、`\` 同样原样写入结果，不会被当成组引用，也不会报 `Illegal group reference`。下面两组对照可以逐条看输出：

**替换不递归、匹配不重叠**

从左到右扫一遍，替换进去的内容不再参与本轮的匹配：`"aaa".replace("aa", "b")` 得到 `"ba"`，而不是 `"bb"` 或 `"baa"`。两个重载和 `replaceAll` 都是这个规则。

**没有匹配时不复制**

一次也没匹配上时，两个重载都返回 `this`，不新建对象。但别用 `==` 判断有没有替换成功：`char` 版本在 `oldChar == newChar` 时同样返回 `this`。

### String.replace(char oldChar, char newChar)

<span id="replace-char-char"></span>

```java
public String replace(char oldChar, char newChar)
```

一轮扫描：遇到 `oldChar` 就写 `newChar`，否则原样复制。长度不变，所以它只能表达「改成什么」，不能删、也不能加长（想删用字符串版传空串）。区分大小写。参数是原始类型，没有 `null` 问题。

`char` 是按 UTF-16 码元匹配的：emoji、生僻字占两个码元，只替换其中一半会留下孤立的代理码元。

### String.replace(CharSequence target, CharSequence replacement)

<span id="replace-CharSequence-CharSequence"></span>

```java
public String replace(CharSequence target, CharSequence replacement)
```

按子串替换，长度自由：`replacement` 可以更长、更短，传空串就是删除。三条边界要记住：

- `target` 传空串时，每个字符位置都插入 `replacement`，两端也插：`"abc".replace("", "-")` 得到 `-a-b-c-`。
- `target` 或 `replacement` 为 `null` 抛 `NullPointerException`。
- `target` 与 `replacement` 内容相同不算「无匹配」，仍会生成新对象（与单字符版不同）。

实现上走 `Pattern.compile(target, Pattern.LITERAL)` 加 `Matcher.quoteReplacement`：语义是字面量，但仍然过了一次正则引擎，比单字符版慢。热路径上反复替换同一个子串时，自己用 `indexOf` 加 `StringBuilder` 扫更划算。

## 参数

<dl class="api-list">
<dt><code>oldChar</code></dt>
<dd>仅 <code>replace(char, char)</code> 有：要被替换的单个字符，按 UTF-16 码元匹配，区分大小写。</dd>
<dt><code>newChar</code></dt>
<dd>仅 <code>replace(char, char)</code> 有：用来替换的单个字符；与 <code>oldChar</code> 相同时返回原对象。</dd>
<dt><code>target</code></dt>
<dd>仅 <code>replace(CharSequence, CharSequence)</code> 有：要被替换的子串，按字面量解释（不是正则）。不能为 <code>null</code>；传空串时在每个字符位置及两端插入 <code>replacement</code>。</dd>
<dt><code>replacement</code></dt>
<dd>仅 <code>replace(CharSequence, CharSequence)</code> 有：用来替换的文本，按字面量写入（<code>$</code>、<code>\</code> 没有特殊含义）。不能为 <code>null</code>；传空串即删除 <code>target</code>。</dd>
</dl>

## 返回值

替换后的字符串。**没有可替换内容时返回原对象本身**（`==` 为 `true`），否则必是新对象。

## 示例

**字面量语义对照**

<!-- doctest java/lang/String/SliceReplace.java#replace-seq-literal -->
```java
String path = "a.b.c";
System.out.println("path.replace(\".\", \"-\")      -> " + path.replace(".", "-"));
// => path.replace(".", "-")      -> a-b-c
System.out.println("path.replace(\"\\\\.\", \"-\")    -> " + path.replace("\\.", "-"));
// => path.replace("\\.", "-")    -> a.b.c
System.out.println("path.replaceAll(\"\\\\.\", \"-\") -> " + path.replaceAll("\\.", "-"));
// => path.replaceAll("\\.", "-") -> a-b-c
System.out.println("\"a+b\".replace(\"+\", \"-\")    -> " + "a+b".replace("+", "-"));
// => "a+b".replace("+", "-")    -> a-b
```
<!-- /doctest -->

**`$` 与反斜杠原样写入**

<!-- doctest java/lang/String/SliceReplace.java#replace-seq-dollar -->
```java
System.out.println("\"a.b\".replace(\".\", \"$\")    -> " + "a.b".replace(".", "$"));
// => "a.b".replace(".", "$")    -> a$b
System.out.println("\"a1b\".replace(\"1\", \"$1\")   -> " + "a1b".replace("1", "$1"));
// => "a1b".replace("1", "$1")   -> a$1b
System.out.println("\"a.b\".replace(\".\", \"\\\\\")   -> [" + "a.b".replace(".", "\\") + "]");
// => "a.b".replace(".", "\\")   -> [a\b]
System.out.println("\"a1b\".replaceAll(\"(1)\", \"[$1]\") -> " + "a1b".replaceAll("(1)", "[$1]"));
// => "a1b".replaceAll("(1)", "[$1]") -> a[1]b
```
<!-- /doctest -->

**单字符替换**

<!-- doctest java/lang/String/SliceReplace.java#replace-char-basic -->
```java
String banana = "banana";
System.out.println("banana.replace('a', 'o')       -> " + banana.replace('a', 'o'));
// => banana.replace('a', 'o')       -> bonono
System.out.println("banana.replace(\"a\", \"o\")       -> " + banana.replace("a", "o"));
// => banana.replace("a", "o")       -> bonono
System.out.println("\"v1.2.3\".replace('.', '-')   -> " + "v1.2.3".replace('.', '-'));
// => "v1.2.3".replace('.', '-')   -> v1-2-3
System.out.println("banana                         -> " + banana);
// => banana                         -> banana
```
<!-- /doctest -->

**区分大小写与无匹配返回原对象**

<!-- doctest java/lang/String/SliceReplace.java#replace-char-same -->
```java
String h = "hello";
System.out.println("h.replace('x', 'y') == h -> " + (h.replace('x', 'y') == h));
// => h.replace('x', 'y') == h -> true
System.out.println("h.replace('l', 'l') == h -> " + (h.replace('l', 'l') == h));
// => h.replace('l', 'l') == h -> true
System.out.println("\"Hello\".replace('h', 'H') -> " + "Hello".replace('h', 'H') + "（区分大小写）");
// => "Hello".replace('h', 'H') -> Hello（区分大小写）
System.out.println("\"a+b\".replace('+', '-')   -> " + "a+b".replace('+', '-'));
// => "a+b".replace('+', '-')   -> a-b
```
<!-- /doctest -->

**代理码元只替换一半**

<!-- doctest java/lang/String/SliceReplace.java#replace-char-surrogate -->
```java
String smile = "A\uD83D\uDE00B";
String half = smile.replace('\uD83D', 'X');
System.out.println("smile.length() -> " + smile.length() + "（emoji 占两个 char）");
// => smile.length() -> 4（emoji 占两个 char）
System.out.println("换掉高位 \\uD83D 之后，length() -> " + half.length() + "，第 2 个码元 -> " + half.charAt(1));
// => 换掉高位 \uD83D 之后，length() -> 4，第 2 个码元 -> X
System.out.println("另一半成了孤立码元 -> " + (int) half.charAt(2));
// => 另一半成了孤立码元 -> 56832
System.out.println("整段删掉要改用字符串版 -> [" + smile.replace("\uD83D\uDE00", "") + "]");
// => 整段删掉要改用字符串版 -> [AB]
```
<!-- /doctest -->

**子串替换的边界**

<!-- doctest java/lang/String/SliceReplace.java#replace-seq-empty -->
```java
System.out.println("\"abc\".replace(\"\", \"-\")  -> " + "abc".replace("", "-"));
// => "abc".replace("", "-")  -> -a-b-c-
System.out.println("\"aaa\".replace(\"aa\", \"b\") -> " + "aaa".replace("aa", "b"));
// => "aaa".replace("aa", "b") -> ba
String nomatch = new String("hello");
System.out.println("无匹配时返回同一对象 -> " + (nomatch.replace("zz", "y") == nomatch));
// => 无匹配时返回同一对象 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#replace-CharSequence-CharSequence, java.lang.String#replace-char-char}}

## 参见

- {{Jref java.lang.String#replaceAll}} —— 按正则替换全部匹配
- {{Jref java.lang.String#replaceFirst}} —— 按正则只替换第一个匹配
- {{Jref java.lang.String#contains}} —— 只判断有没有目标子串，不做替换
