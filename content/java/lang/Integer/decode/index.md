---
title: decode()
compat: java.lang.Integer#decode
---

# decode()

```java
public static Integer decode(String name) throws NumberFormatException
```

## 描述

把字符串解码成 `Integer`，比 `parseInt` 多认三种进制**记号**：`0x` / `0X` 前缀是十六进制、`#` 前缀也是十六进制、前导 `0` 是八进制，没记号按十进制。适合解析用户输入的「带前缀」写法（`#1f` 这种常见于配置文件）。

## 参数

<dl class="api-list">
<dt><code>numberString</code></dt>
<dd>待解码字符串（签名块中写作 <code>name</code>），可带正负号。</dd>
</dl>

## 返回值

包装对象。`"31"`、`"0x1f"`、`"#1f"`、`"037"` 得到同一个数 31。

## 示例

<!-- doctest java/lang/Integer/IntegerParse.java#decode -->
```java
System.out.println("decode(\"31\") = " + Integer.decode("31"));
// => decode("31") = 31
System.out.println("decode(\"0x1f\") = " + Integer.decode("0x1f"));
// => decode("0x1f") = 31
System.out.println("decode(\"#1f\") = " + Integer.decode("#1f"));
// => decode("#1f") = 31
System.out.println("decode(\"037\")（前导 0 是八进制）= " + Integer.decode("037"));
// => decode("037")（前导 0 是八进制）= 31
System.out.println("decode(\"-0x10\") = " + Integer.decode("-0x10"));
// => decode("-0x10") = -16
```
<!-- /doctest -->

**参见**：[parseInt()](../parseInt/) —— 只认纯数字（可带符号），进制由参数显式给

## 版本兼容性

{{Compat java.lang.Integer#decode}}
