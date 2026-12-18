---
title: StringTokenizer
compat: java.util.StringTokenizer
---

# StringTokenizer

**`StringTokenizer`** 把字符串切成若干 token（片段），分隔符可以在创建时指定，也可以在逐个取 token 时更换。

```java
public class StringTokenizer implements java.util.Enumeration<java.lang.Object>
```

## 描述

`StringTokenizer` 的切分方式比 `StreamTokenizer` 简单得多：它不区分标识符、数字和带引号的字符串，也不会识别和跳过注释。

分隔符字符集合（即隔开各个 token 的字符）可以在创建对象时指定，也可以在每次取 token 时临时指定。`StringTokenizer` 的行为取决于创建时的 `returnDelims` 标志：

- 标志为 `false` 时，分隔符字符只用来分隔 token；一个 token 是连续的一段非分隔符字符。
- 标志为 `true` 时，分隔符字符本身也算作 token；因此一个 token 要么是单个分隔符字符，要么是连续的一段非分隔符字符。

对象内部维护一个当前位置，部分操作会把当前位置推进到已处理字符之后。返回的 token 是从创建对象时传入的字符串中截出的子串。

最基本的用法：

```java
StringTokenizer st = new StringTokenizer("this is a test");
while (st.hasMoreTokens()) {
    System.out.println(st.nextToken());
}
```

这段代码依次输出 `this`、`is`、`a`、`test`。

`StringTokenizer` 是为兼容性而保留的遗留类，不鼓励在新代码中使用。需要这类功能时，推荐改用 `String` 的 `split` 方法或 `java.util.regex` 包。例如：

```java
String[] result = "this is a test".split("\\s");
for (int x = 0; x < result.length; x++) {
    System.out.println(result[x]);
}
```

同样依次输出 `this`、`is`、`a`、`test`。注意 `split` 的行为与 `StringTokenizer` 并不完全相同（例如对连续分隔符、结尾空串的处理），迁移时要留意边界情况。

成员分工：

| 想做什么 | 成员 | 一句话 |
|---|---|---|
| 创建 | {{Jref java.util.StringTokenizer#constructors}} | 默认空白分隔、自定义分隔符，或把分隔符也返回 |
| 判断是否还有 token | {{Jref java.util.StringTokenizer#hasMoreTokens}} | 最常用的循环条件 |
| 以 `Enumeration` 风格判断 | {{Jref java.util.StringTokenizer#hasMoreElements}} | 与 `hasMoreTokens` 等价 |
| 取出下一个 token | {{Jref java.util.StringTokenizer#nextToken}} | 可无参，也可顺便更换分隔符 |
| 以 `Enumeration` 风格取出 | {{Jref java.util.StringTokenizer#nextElement}} | 与 `nextToken` 等价，返回类型为 `Object` |
| 统计剩余 token 数 | {{Jref java.util.StringTokenizer#countTokens}} | 不推进当前位置 |

## 示例

**基本切分，以及用 `split` 的替代写法**

<!-- doctest java/util/StringTokenizer/StringTokenizerJob084.java#class-basic -->
```java
StringTokenizer legacy = new StringTokenizer("this is a test");
StringBuilder tokens = new StringBuilder();
while (legacy.hasMoreTokens()) {
    tokens.append("[").append(legacy.nextToken()).append("]");
}
System.out.println("StringTokenizer -> " + tokens);
// => StringTokenizer -> [this][is][a][test]
String[] parts = "this is a test".split("\\s");
System.out.println("split 结果长度=" + parts.length + "，第一项=" + parts[0]);
// => split 结果长度=4，第一项=this
```
<!-- /doctest -->

## 成员一览

{{Members java.util.StringTokenizer}}

## 版本兼容性

{{Compat java.util.StringTokenizer}}

{{MemberCompat java.util.StringTokenizer}}

## 参见

- [`Enumeration`](../Enumeration/index.md) —— 本类实现的接口，`hasMoreElements` / `nextElement` 来自这里
- `java.util.regex` 包 —— 更完整的正则切分工具
- [`java.util`](../index.md) —— 本包全部类型
