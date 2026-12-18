---
title: StringJoiner
compat: java.util.StringJoiner
---

# StringJoiner

**`StringJoiner`** 用来把一串字符用分隔符拼接起来，可以再指定开头的固定前缀和结尾的固定后缀。

```java
public final class StringJoiner
```

## 描述

`StringJoiner` 构造一个由分隔符隔开的字符序列，并可选地以给定的前缀开头、以给定的后缀结尾。在还没有向其中添加任何元素的时候，`toString()` 默认返回 `prefix + suffix`；如果事先调用过 {{Jref java.util.StringJoiner#setEmptyValue}}，则改为返回设定的 `emptyValue`。这个特性适合表达“空集合”的记号：例如用集合写法表示空集 `"{}"` 时，把前缀设为 `"{"`、后缀设为 `"}"`，不添加任何元素即可。

把 `":"` 当分隔符、`"["` 和 `"]"` 当前后缀，可以拼出 `[George:Sally:Fred]`：

```java
StringJoiner sj = new StringJoiner(":", "[", "]");
sj.add("George").add("Sally").add("Fred");
String desiredString = sj.toString();
```

`add` 返回 `StringJoiner` 本身，因此可以像上面这样链式调用；要添加多个已有元素，也可以配合流和 `Collectors.joining(...)` 生成格式化输出：

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
String commaSeparatedNumbers = numbers.stream()
    .map(i -> i.toString())
    .collect(Collectors.joining(", "));
```

成员分工：

| 想做什么 | 成员 | 一句话 |
|---|---|---|
| 创建 | {{Jref java.util.StringJoiner#constructors}} | 只给分隔符，或同时给前缀、分隔符、后缀 |
| 添加元素 | {{Jref java.util.StringJoiner#add}} | 追加一个元素，返回自身便于链式调用 |
| 合并另一个 joiner | {{Jref java.util.StringJoiner#merge}} | 把另一个 joiner 的内容作为下一个元素并入 |
| 设定空值文本 | {{Jref java.util.StringJoiner#setEmptyValue}} | 没有元素时改用指定文本代替默认的前后缀 |
| 查看结果 | {{Jref java.util.StringJoiner#toString}} | 拼出完整字符串 |
| 查看长度 | {{Jref java.util.StringJoiner#length}} | 等价于 `toString().length()` |

注意“空”的判定：只要调用过 `add`，哪怕添加的是空字符串 `""`，`StringJoiner` 也不再被视为空，之后就不再使用 `emptyValue` 或默认的 `prefix + suffix`，而是按“已有元素”的规则拼接。

## 示例

用 `Collectors.joining` 把流里的数字拼成字符串：

<!-- doctest java/util/StringJoiner/StringJoinerJob084.java#class-stream -->
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
String commaSeparatedNumbers = numbers.stream()
    .map(i -> i.toString())
    .collect(Collectors.joining(", "));
System.out.println("Collectors.joining -> " + commaSeparatedNumbers);
// => Collectors.joining -> 1, 2, 3, 4
String formatted = numbers.stream()
    .map(i -> i.toString())
    .collect(Collectors.joining(":", "[", "]"));
System.out.println("带前后缀的 joining -> " + formatted);
// => 带前后缀的 joining -> [1:2:3:4]
```
<!-- /doctest -->

## 成员一览

{{Members java.util.StringJoiner}}

## 版本兼容性

{{Compat java.util.StringJoiner}}

{{MemberCompat java.util.StringJoiner}}

## 参见

- [`java.util.stream.Collectors#joining`](../stream/Collectors/joining/index.md) —— 用流收集元素时拼接字符串
- [`StringBuilder`](../../lang/StringBuilder/index.md) —— 没有分隔符和前后缀需求时的通用字符串拼接
- [`java.util`](../index.md) —— 本包全部类型
