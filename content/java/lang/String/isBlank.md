---
title: String.isBlank()
compat: java.lang.String#isBlank
---

# String.isBlank()

`String` 的 **`isBlank()`** 方法判断字符串是否为空，或**只包含空白字符**。空白按 `Character.isWhitespace()` 判定。Java 11 加入。

## 语法

```java
public boolean isBlank()
```

### 返回值

字符串为空（`""`）或每个字符都是 `Character.isWhitespace()` 认可的空白时返回 `true`；只要有一个非空白字符就返回 `false`。

## 描述

`isBlank()` 回答的问题是"**有没有实际内容**"，比 {{Jref java.lang.String#isEmpty}} 更贴近校验场景：

| 字符串 | `isEmpty()` | `isBlank()` |
|---|---|---|
| `""` | `true` | `true` |
| `"  "`（只有空格） | `false` | `true` |
| `" a "` | `false` | `false` |

判定用 `Character.isWhitespace()`，和 {{Jref java.lang.String#strip}} 同一套口径：`\t`、`\n`、全角空格 `U+3000` 都算空白；**NBSP `U+00A0` 不算**——`"\u00A0".isBlank()` 是 `false`，"肉眼看着是空白"和"算法认的空白"不是一回事。完整判定表见 [strip() 页](./strip.md)。

接收器为 `null` 时抛 `NullPointerException`——它是个实例方法，`null` 上调不了。校验外部输入（HTTP 参数、表单字段）时先判 `null`：

```java
if (id == null || id.isBlank()) { /* 没填 */ }
```

Java 8 里没有这个方法，近似写法是 `s.trim().isEmpty()`，但注意 `trim()` 只删码点 `<= U+0020` 的字符，全角空格开头的串会被漏判为"非空白"（更接近的等价是 `s.chars().allMatch(Character::isWhitespace)`）。

## 示例

### blank 与 empty 的区别

<!-- doctest java/lang/String/CaseWhitespace.java#isblank-vs-empty -->
```java
String spaces = "  ";
System.out.println("\"  \".isBlank() -> " + spaces.isBlank() + "，isEmpty() -> " + spaces.isEmpty());
// => "  ".isBlank() -> true，isEmpty() -> false
String empty = "";
System.out.println("\"\".isBlank() -> " + empty.isBlank() + "，isEmpty() -> " + empty.isEmpty());
// => "".isBlank() -> true，isEmpty() -> true
String text = " a ";
System.out.println("\" a \".isBlank() -> " + text.isBlank());
// => " a ".isBlank() -> false
```
<!-- /doctest -->

### 判定边界：NBSP 不算空白

<!-- doctest java/lang/String/CaseWhitespace.java#isblank-range -->
```java
System.out.println("\"\\u3000\".isBlank() -> " + "\u3000".isBlank());
// => "\u3000".isBlank() -> true
System.out.println("\"\\u00A0\".isBlank() -> " + "\u00A0".isBlank() + "（NBSP 不算空白）");
// => "\u00A0".isBlank() -> false（NBSP 不算空白）
System.out.println("混合 \" \\t\\n \".isBlank() -> " + " \t\n ".isBlank());
// => 混合 " \t\n ".isBlank() -> true
```
<!-- /doctest -->

### null 抛 NPE

<!-- doctest java/lang/String/CaseWhitespace.java#isblank-null -->
```java
try {
    String nul = null;
    System.out.println("null.isBlank() -> " + nul.isBlank());
// => null.isBlank() -> NullPointerException
} catch (NullPointerException e) {
    System.out.println("null.isBlank() -> NullPointerException");
}

// ---------- toLowerCase ----------
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#isBlank}}

## 参见

- {{Jref java.lang.String#isEmpty}} —— 只看长度是否为 0
- {{Jref java.lang.String#strip}} —— 删掉首尾空白，判定口径相同
- {{Jref java.lang.String#trim}} —— Java 1.0 的去空白方法
- {{Jref java.lang.String#chars}} —— Java 8 手写 isBlank 等价逻辑的原料
