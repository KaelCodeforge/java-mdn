---
title: String.splitWithDelimiters()
compat: java.lang.String#splitWithDelimiters
---

# String.splitWithDelimiters()

`String` 的 **`splitWithDelimiters(String regex, int limit)`** 按正则拆字符串，但把**分隔符本身也留下**：返回「片段、分隔符、片段、分隔符……」交替排列的数组。

## 语法

```java
public String[] splitWithDelimiters(String regex, int limit)
```

### 参数

<dl class="api-list">
<dt><code>regex</code></dt>
<dd>分隔符正则。不能为 <code>null</code>，写错（如 <code>"["</code>）抛 <code>PatternSyntaxException</code>。</dd>
<dt><code>limit</code></dt>
<dd>与 {{Jref java.lang.String#split-String-int}} 一致：正数限制片段数，<code>0</code> 丢弃尾部空片段，负数保留尾部空片段。</dd>
</dl>

### 返回值

`String[]`：下标 `0`、`2`、`4`…… 是片段，`1`、`3`、`5`…… 是对应的分隔符原文。没有匹配时分隔符不存在，数组只有原串一个元素。

## 描述

Java 21 起才有，Java 8 里没有它；那时想保留分隔符只能用 `Matcher` 自己循环切。`limit` 的语义和 `split` 相同，但数组长度要注意：

| `limit` | 行为（以 `"a,b,c"` 为例） |
|---|---|
| `> 1` | 最多切成 `limit` 个片段，尾巴整段留在最后一个片段：`2` → `"a"`、`","`、`"b,c"` |
| `1` | 不拆，返回只含原串的数组：`"a,b,c"`，长度 **1**，不是 2 倍 |
| `0` | 不限制片段数，丢弃尾部空片段：`"a"`、`","`、`"b"`、`","`、`"c"` |
| `< 0` | 不限制片段数，保留尾部空片段；此例与 `0` 结果相同 |

一般数组长度是 `2n - 1`（`n` 是片段数，末尾是片段）。但因为 `limit == 0` 会丢掉尾部空片段，数组可能以分隔符结尾：`"a,b,,".splitWithDelimiters(",", 0)` 长度 6、末位是 `","`；同一输入给 `-1` 才是长度 7 的完整交替。要保留末尾空串就显式传 `-1`。

其余行为与 `split` 一样：没有匹配返回长度 1 的数组，空串返回 `[""]`，`regex` 为 `null` 抛 `NullPointerException`。两者的差别只在于——`split` 把分隔符扔了，想还原就得回头猜原文。

## 示例

### 片段与分隔符交替出现

<!-- doctest java/lang/String/NewTextApi.java#splitWithDelimiters-basic -->
```java
String csv = "a,b,c";
String[] parts = csv.splitWithDelimiters(",", 0);
StringBuilder shown = new StringBuilder();
for (int i = 0; i < parts.length; i++) {
    shown.append(i % 2 == 0 ? "片段[" : "分隔符[").append(parts[i]).append("] ");
}
System.out.println("长度 " + parts.length + " 的数组：" + shown.toString().trim());
// => 长度 5 的数组：片段[a] 分隔符[,] 片段[b] 分隔符[,] 片段[c]
```
<!-- /doctest -->

### limit 的三种取值

<!-- doctest java/lang/String/NewTextApi.java#splitWithDelimiters-limit -->
```java
String[] limit2 = "a,b,c".splitWithDelimiters(",", 2);
System.out.println("limit=2 -> " + Arrays.stream(limit2).map(x -> "\"" + x + "\"").collect(Collectors.joining(", ")));
// => limit=2 -> "a", ",", "b,c"
String[] limit1 = "a,b,c".splitWithDelimiters(",", 1);
System.out.println("limit=1 -> " + Arrays.toString(limit1) + "，长度 " + limit1.length);
// => limit=1 -> [a,b,c]，长度 1
System.out.println("split(2) -> " + Arrays.toString("a,b,c".split(",", 2)));
// => split(2) -> [a, b,c]
```
<!-- /doctest -->

### 没有匹配、空串、尾部空片段、非法正则

<!-- doctest java/lang/String/NewTextApi.java#splitWithDelimiters-edge -->
```java
System.out.println("没有匹配 -> " + Arrays.toString("abc".splitWithDelimiters(",", 0)));
// => 没有匹配 -> [abc]
System.out.println("空串     -> " + Arrays.toString("".splitWithDelimiters(",", 0)));
// => 空串     -> []
String[] words = "a1b22c".splitWithDelimiters("[0-9]+", 0);
System.out.println("变长分隔 -> " + Arrays.stream(words).map(x -> "\"" + x + "\"").collect(Collectors.joining(", ")));
// => 变长分隔 -> "a", "1", "b", "22", "c"
String[] trim0 = "a,b,,".splitWithDelimiters(",", 0);
System.out.println("尾部空片段 limit=0  -> 长度 " + trim0.length + "，末位 \"" + trim0[trim0.length - 1] + "\"");
// => 尾部空片段 limit=0  -> 长度 6，末位 ","
System.out.println("尾部空片段 limit=-1 -> 长度 " + "a,b,,".splitWithDelimiters(",", -1).length);
// => 尾部空片段 limit=-1 -> 长度 7
try {
    "a,b".splitWithDelimiters("[", 0);
} catch (java.util.regex.PatternSyntaxException e) {
    System.out.println("正则非法 -> PatternSyntaxException");
// => 正则非法 -> PatternSyntaxException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#splitWithDelimiters}}

## 参见

- {{Jref java.lang.String#split-String-int}} —— 不带分隔符的拆分
- {{Jref java.lang.String#split-String}} —— 默认 `limit = 0` 的重载
- {{Jref java.lang.String#join-CharSequence-CharSequence}} —— 反方向：把片段拼回去
