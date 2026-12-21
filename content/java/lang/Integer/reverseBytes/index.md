---
title: reverseBytes()
compat: java.lang.Integer#reverseBytes
---

# reverseBytes()

```java
public static int reverseBytes(int value)
```

## 描述

静态位工具：把 32 位**按 8 位一组反转**（大端 ↔ 小端）。`0x12345678` → `0x78563412`。读网络字节序、文件二进制格式时的标准操作。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>待按字节反转的 <code>int</code>，它的 32 位按 8 位一组分成 4 个字节处理。</dd>
</dl>

## 返回值

按字节反转后的 `int`（`0x12345678` → `0x78563412`）。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#reverse-bytes -->
```java
System.out.println("reverseBytes(0x12345678) = " + Integer.toHexString(Integer.reverseBytes(0x12345678)));
// => reverseBytes(0x12345678) = 78563412
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#reverseBytes}}
