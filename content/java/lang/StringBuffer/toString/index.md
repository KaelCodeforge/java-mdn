---
title: toString()
compat: java.lang.StringBuffer#toString
---

# toString()

```java
public String toString()
```

## 描述

`StringBuffer` 的 **`toString`** 返回一个表示当前序列数据的字符串：会分配一个新的 `String` 对象，并用本对象当前表示的字符序列初始化它，然后返回这个 `String`。返回的是调用那一刻的内容快照：之后继续修改缓冲区，不会影响已经拿到的字符串。

## 返回值

返回本字符序列的字符串表示：一个内容等于当前缓冲区字符序列的 `String`；缓冲区为空时返回 `""`。返回值是新的字符串值，与 `StringBuffer` 不是同一个对象，也不随后续 `append`、`insert`、`setLength` 等修改而变化。每次需要字符串时都可以调用它，修改缓冲区后应重新调用以取得最新内容。

## 示例

**取得当前内容的字符串快照**

<!-- doctest java/lang/StringBuffer/StringBufferJob043.java#toString-basic -->
```java
StringBuffer text = new StringBuffer("abc");
String first = text.toString();
System.out.println("toString() -> " + first);
// => toString() -> abc
System.out.println("是 String 实例 -> " + (first instanceof String));
// => 是 String 实例 -> true
text.append("def");
String second = text.toString();
System.out.println("append 后 toString() -> " + second);
// => append 后 toString() -> abcdef
System.out.println("之前的字符串快照不变 -> " + first);
// => 之前的字符串快照不变 -> abc
System.out.println("两个结果内容不同 -> " + !first.equals(second));
// => 两个结果内容不同 -> true
System.out.println("空缓冲区 toString() -> [" + new StringBuffer().toString() + "]");
// => 空缓冲区 toString() -> []
System.out.println("再次 toString() 内容相等 -> " + second.equals(text.toString()));
// => 再次 toString() 内容相等 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#toString}}

## 参见

- {{Jref java.lang.StringBuffer#append}} —— 修改缓冲区内容
- {{Jref java.lang.StringBuffer#length}} —— 快照的字符数等于它
- {{Jref java.lang.StringBuffer#substring}} —— 只取其中一段
- [`StringBuffer`](../index.md) —— 这个类型的全部成员
