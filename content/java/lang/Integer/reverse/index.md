---
title: reverse()
compat: java.lang.Integer#reverse
---

# reverse()

```java
public static int reverse(int value)
```

## 描述

静态位工具：把 32 个比特位**整体镜像翻转**——第 0 位换到第 31 位，第 1 位换到第 30 位……

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>待翻转比特位的 <code>int</code>。</dd>
</dl>

## 返回值

32 个比特位镜像翻转后的 `int`。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#reverse -->
```java
System.out.println("reverse(0x12345678) = " + Integer.toHexString(Integer.reverse(0x12345678)));
// => reverse(0x12345678) = 1e6a2c48
```
<!-- /doctest -->

**参见**：[reverseBytes()](../reverseBytes/) —— 只按字节反转，保序更快

## 版本兼容性

{{Compat java.lang.Integer#reverse}}
