---
title: IllegalFormatCodePointException(...)
compat: java.util.IllegalFormatCodePointException#IllegalFormatCodePointException
---

# IllegalFormatCodePointException(...)

```java
public IllegalFormatCodePointException(int value)
```

## 描述

用指定的非法 Unicode 码点构造一个 `IllegalFormatCodePointException` 实例。

构造器把传入的码点原样保存，供 {{Jref java.util.IllegalFormatCodePointException#getCodePoint}} 读取；{{Jref java.util.IllegalFormatCodePointException#getMessage}} 会把它格式化为 `Code point = 0x...`。`Formatter` 的 `%c` 转换遇到非法码点时，内部就是用这个构造器创建并抛出异常的。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>非法的 Unicode 码点。合法的码点范围是 <code>0</code> 到 <code>0x10FFFF</code>，范围外的值（如负数或 <code>0x110000</code>）属于非法码点。构造器本身不校验该范围，传入的值会被原样保存。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**直接构造并读取码点与消息**

<!-- doctest java/util/IllegalFormatCodePointException/IllegalFormatCodePointExceptionJob092.java#IllegalFormatCodePointException-constructor -->
```java
IllegalFormatCodePointException e = new IllegalFormatCodePointException(0x110000);
System.out.println("codePoint = " + e.getCodePoint());
// => codePoint = 1114112
System.out.println("message = " + e.getMessage());
// => message = Code point = 0x110000
System.out.println("是 RuntimeException: " + (e instanceof RuntimeException));
// => 是 RuntimeException: true
```
<!-- /doctest -->

**构造器不校验范围，Formatter 也用同一个构造器**

<!-- doctest java/util/IllegalFormatCodePointException/IllegalFormatCodePointExceptionJob092.java#IllegalFormatCodePointException-constructor-preserves-value -->
```java
IllegalFormatCodePointException negative = new IllegalFormatCodePointException(-1);
IllegalFormatCodePointException surrogate = new IllegalFormatCodePointException(0xD800);
System.out.println("构造器不校验，-1 原样保存: " + negative.getCodePoint());
// => 构造器不校验，-1 原样保存: -1
System.out.println("0xD800 也是 isValidCodePoint 认可的值，原样保存: " + surrogate.getCodePoint());
// => 0xD800 也是 isValidCodePoint 认可的值，原样保存: 55296
try {
    String.format("%c", 0x110000);
} catch (IllegalFormatCodePointException ex) {
    System.out.println("Formatter 内部用同样的构造器创建: " + ex.getCodePoint() + " -> " + ex.getMessage());
// => Formatter 内部用同样的构造器创建: 1114112 -> Code point = 0x110000
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IllegalFormatCodePointException#IllegalFormatCodePointException}}

## 参见

- {{Jref java.util.IllegalFormatCodePointException#getCodePoint}}：读取构造时保存的码点
- {{Jref java.util.IllegalFormatCodePointException#getMessage}}：读取格式化后的消息
- [`IllegalFormatCodePointException`](../index.md)：这个类型的全部成员
