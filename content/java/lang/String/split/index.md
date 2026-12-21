---
title: split()
compat: java.lang.String#split
---

# split()

```java
public String[] split(String regex)

public String[] split(String regex, int limit)
```

## 描述

`String.split()` 有两个重载，都用**正则表达式**把字符串切成若干段，返回 `String[]`。`split(regex)` 等价于 `split(regex, 0)`：能切多少刀切多少刀，末尾的空串丢掉。带 `limit` 的版本额外控制两件事——最多切几刀、要不要保留尾部空串。

**参数是正则，不是字面量**

哪怕分隔符只有一个字符，也按正则解释。元字符必须转义，或者用 `Pattern.quote` 包一层：

- `split(",")`：正常切分。`,` 不是元字符。
- `split(".")`：得到**空数组**。`.` 匹配任意字符，整串被切光、尾部空串再被丢掉。正确写法是 `split("\\.")` 或 `split(Pattern.quote("."))`。
- `split("|")`：把字符串**按每个字符拆开**。`|` 表示「或」，两侧都是空串，每个位置都零宽匹配一次。正确写法是 `split("\\|")`。
- `split("\\")`：抛 `PatternSyntaxException`，正则里单独的 `\` 是残缺的转义。按反斜杠切要写 `split("\\\\")`，或用 `Pattern.quote("\\")`。

正则元字符一共这些：`. $ | ( ) [ ] { } ^ ? * + \`。其余单字符（逗号、短横、顿号）直接写就行。`regex` 为 `null` 抛 `NullPointerException`，正则语法错误抛 `PatternSyntaxException`。

`regex` 是单个非元字符（或 `\` 加一个非字母数字字符）时走 `indexOf` 快速路径、不编译正则，其余情况才进正则引擎。

**limit 的三种取值**

| `limit` | 最多切几刀 | 尾部空串 | 典型用途 |
|---|---|---|---|
| `> 0` | `limit - 1` | 保留 | 只关心前几列，剩下的整体留在最后一列 |
| `= 0` | 不限 | **丢弃** | 默认行为，`split(regex)` 就是这种 |
| `< 0` | 不限 | 保留 | 列数必须严格对齐的 CSV、定长日志 |

用 `"a,b,,"` 对比三种取值：`limit` 为 0 得到 `["a", "b"]`（2 段），为 -1 得到 `["a", "b", "", ""]`（4 段），为 2 得到 `["a", "b,,"]`。

正数的关键细节：切到第 `limit - 1` 刀就停，**剩余部分（含没处理的分隔符）整体作为最后一个元素**。所以 `"a,b,c,d".split(",", 3)` 是 `["a", "b", "c,d"]`，不是 `["a", "b", "c"]`。`limit` 大于实际需要的段数时，刀数等同不限，但尾部空串照样保留——`"a,b,,".split(",", 9)` 是 4 段，而 `split(",")` 只有 2 段。

**空串与空元素的固定答案**

- `"".split(",")` 得到 `[""]`：长度 1，元素是空串，永远不会是长度 0 的数组。
- `",".split(",")` 得到长度 0 的数组：两段都是空串，尾部被丢掉后一个不剩。
- `",a,b".split(",")` 得到 `["", "a", "b"]`：**开头**的空串会保留，只有尾部的会被丢。

### String.split(String regex)

<span id="split-String"></span>

```java
public String[] split(String regex)
```

等价于 `split(regex, 0)`。没有匹配时返回长度 1、元素是原串的数组；整串都被匹配掉时返回长度 0 的数组。

### String.split(String regex, int limit)

<span id="split-String-int"></span>

```java
public String[] split(String regex, int limit)
```

与上一个的差别只在 `limit`，正则语义完全一样——`limit` 不会把参数变成字面量。`limit == 1` 时一刀不切，返回只含原串的单元素数组。

## 参数

<dl class="api-list">
<dt><code>regex</code></dt>
<dd>分隔用的正则表达式，不是字面量；元字符需转义或用 <code>Pattern.quote</code> 包裹。不能为 <code>null</code>，语法错误抛 <code>PatternSyntaxException</code>。</dd>
<dt><code>limit</code></dt>
<dd>仅 <code>split(String, int)</code> 有：大于 0 时最多切 <code>limit - 1</code> 刀并保留尾部空串；等于 0 时不限刀数并丢弃尾部空串（单参数版等价于 <code>0</code>）；小于 0 时不限刀数并保留尾部空串。</dd>
</dl>

## 返回值

`String[]`：匹配不上的部分依次入数组；`limit` 为 `0` 时丢弃尾部空串，只匹配到开头时返回空数组，对空字符串调用返回 `[""]`。

## 示例

**正则元字符的陷阱**

<!-- doctest java/lang/String/SliceReplace.java#split-traps -->
```java
System.out.println("\"a.b.c\".split(\".\") 长度 -> " + "a.b.c".split(".").length);
// => "a.b.c".split(".") 长度 -> 0
System.out.println("\"a.b.c\".split(\"\\\\.\") -> " + Arrays.toString("a.b.c".split("\\.")));
// => "a.b.c".split("\\.") -> [a, b, c]
System.out.println("\"a|b|c\".split(\"|\") -> " + Arrays.toString("a|b|c".split("|")));
// => "a|b|c".split("|") -> [a, |, b, |, c]
System.out.println("\"a|b|c\".split(\"\\\\|\") -> " + Arrays.toString("a|b|c".split("\\|")));
// => "a|b|c".split("\\|") -> [a, b, c]
System.out.println("Pattern.quote(\".\") -> " + Arrays.toString("a.b.c".split(Pattern.quote("."))));
// => Pattern.quote(".") -> [a, b, c]
```
<!-- /doctest -->

**默认 limit=0 的基本行为**

<!-- doctest java/lang/String/SliceReplace.java#split-basic -->
```java
String csv = "a,b,,";
System.out.println("csv.split(\",\") 长度 -> " + csv.split(",").length);
// => csv.split(",") 长度 -> 2
System.out.println("csv.split(\",\") 内容 -> " + Arrays.toString(csv.split(",")));
// => csv.split(",") 内容 -> [a, b]
System.out.println("\",a,b\".split(\",\") -> " + Arrays.toString(",a,b".split(",")));
// => ",a,b".split(",") -> [, a, b]
System.out.println("\"\".split(\",\") -> 长度 " + "".split(",").length + "，唯一元素是空串");
// => "".split(",") -> 长度 1，唯一元素是空串
```
<!-- /doctest -->

**正 limit**

<!-- doctest java/lang/String/SliceReplace.java#split-limit-positive -->
```java
String s2 = "a,b,c,d";
System.out.println("limit 1 -> " + Arrays.toString(s2.split(",", 1)));
// => limit 1 -> [a,b,c,d]
System.out.println("limit 2 -> " + Arrays.toString(s2.split(",", 2)));
// => limit 2 -> [a, b,c,d]
System.out.println("limit 3 -> " + Arrays.toString(s2.split(",", 3)));
// => limit 3 -> [a, b, c,d]
System.out.println("limit 9 -> " + Arrays.toString(s2.split(",", 9)));
// => limit 9 -> [a, b, c, d]
```
<!-- /doctest -->

**limit 为 0 与负数**

<!-- doctest java/lang/String/SliceReplace.java#split-limit-zero-negative -->
```java
String s3 = "a,b,,";
System.out.println("limit  0 -> " + Arrays.toString(s3.split(",", 0)));
// => limit  0 -> [a, b]
System.out.println("limit -1 -> " + Arrays.toString(s3.split(",", -1)));
// => limit -1 -> [a, b, , ]
System.out.println("limit -5 -> " + Arrays.toString(s3.split(",", -5)));
// => limit -5 -> [a, b, , ]
System.out.println("默认参数 -> " + Arrays.toString(s3.split(",")));
// => 默认参数 -> [a, b]
```
<!-- /doctest -->

**空元素与尾部空串**

<!-- doctest java/lang/String/SliceReplace.java#split-limit-empty-parts -->
```java
System.out.println("\",\".split(\",\", -1) 长度 -> " + ",".split(",", -1).length);
// => ",".split(",", -1) 长度 -> 2
System.out.println("\",\".split(\",\") 长度 -> " + ",".split(",").length);
// => ",".split(",") 长度 -> 0
System.out.println("\"\".split(\",\", -1) 长度 -> " + "".split(",", -1).length);
// => "".split(",", -1) 长度 -> 1
System.out.println("\"a b \".split(\" \", -1) -> " + Arrays.toString("a b ".split(" ", -1)));
// => "a b ".split(" ", -1) -> [a, b, ]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#split-String, java.lang.String#split-String-int}}

## 参见

- {{Jref java.lang.String#splitWithDelimiters}} —— 分隔符也一起留在结果里
- {{Jref java.lang.String#replaceAll}} —— 只想把分隔符换掉时，比切完再拼省事
- {{Jref java.lang.String#matches}} —— 只判断整串是否匹配某个正则
