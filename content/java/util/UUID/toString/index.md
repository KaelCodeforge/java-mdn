---
title: toString()
compat: java.util.UUID#toString
---

# toString()

```java
public String toString()
```

## 描述

返回表示这个 UUID 的 `String` 对象。UUID 的字符串表示由下面的 BNF 描述：

```text
UUID                   = <time_low> "-" <time_mid> "-"
                         <time_high_and_version> "-"
                         <variant_and_sequence> "-"
                         <node>
time_low               = 4*<hexOctet>
time_mid               = 2*<hexOctet>
time_high_and_version  = 2*<hexOctet>
variant_and_sequence   = 2*<hexOctet>
node                   = 6*<hexOctet>
hexOctet               = <hexDigit><hexDigit>
hexDigit               = "0" | "1" | ... | "9" | "a" | ... | "f" | "A" | ... | "F"
```

也就是说，它把 128 位拆成 `8-4-4-4-12` 共五组十六进制数字，组间用连字符连接，总计 36 个字符。当前实现输出的字母**总是小写**，高位的前导零也会补齐。这个字符串正是 `fromString` 接受的格式。

## 返回值

返回这个 UUID 的字符串表示：36 个字符，四个连字符固定在下标 8、13、18、23 处，其余为小写十六进制数字；返回的总是新字符串，与任何内部状态无关。

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#toString-format -->
```java
System.out.println("全零 -> " + new UUID(0L, 0L));
// => 全零 -> 00000000-0000-0000-0000-000000000000
UUID formatted = UUID.fromString("123E4567-E89B-12D3-A456-426614174000");
System.out.println("大写输入解析后 toString -> " + formatted);
// => 大写输入解析后 toString -> 123e4567-e89b-12d3-a456-426614174000
String text = formatted.toString();
System.out.println("长度 -> " + text.length() + "，连字符位置 -> " + text.charAt(8) + text.charAt(13) + text.charAt(18) + text.charAt(23));
// => 长度 -> 36，连字符位置 -> ----
System.out.println("十六进制为小写 -> " + text.equals(text.toLowerCase()));
// => 十六进制为小写 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#toString}}

## 参见

- {{Jref java.util.UUID#fromString}} —— 把这种字符串解析回 UUID
- {{Jref java.util.UUID#UUID}} —— 由两个 long 构造 UUID
- [`UUID`](../index.md) —— 这个类的全部成员
