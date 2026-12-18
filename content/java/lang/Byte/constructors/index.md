---
title: Byte(...)
compat: java.lang.Byte#constructors
---

# Byte(...)

```java
public Byte(String string)
public Byte(byte value)
```

## 描述

`Byte` 的构造器重载组：

- `Byte(byte value)`：直接包装给定的 `byte` 值。
- `Byte(String string)`：把 `String` 解析成 `byte` 后包装。

`new Byte(byte)` 每次调用都会分配新对象；需要装箱时优先用 `Byte.valueOf(byte)` 或自动装箱，后者对全部 `byte` 取值都复用缓存对象。`new Byte(String)` 等价于 `Byte.valueOf(Byte.parseByte(string))`，但不会复用缓存。

## 参数

<dl class="api-list">
<dt><code>string</code></dt>
<dd>要转换成 <code>Byte</code> 的字符串，按十进制 <code>parseByte</code> 的规则解析。</dd>
<dt><code>value</code></dt>
<dd>要包装的 <code>byte</code> 值。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `string` 不是合法的十进制 `byte`（空串、非法字符或超出 `-128` 到 `127`） | `NumberFormatException` |

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#constructors-basic -->
```java
Byte fromPrimitive = new Byte((byte) 12);
Byte fromString = new Byte("123");
System.out.println("new Byte((byte) 12) = " + fromPrimitive);
// => new Byte((byte) 12) = 12
System.out.println("new Byte(\"123\") = " + fromString);
// => new Byte("123") = 123
System.out.println("new Byte(\"-128\") = " + new Byte("-128"));
// => new Byte("-128") = -128
try {
    new Byte("128");
} catch (NumberFormatException e) {
    System.out.println("new Byte(\"128\") -> " + e.getClass().getSimpleName());
// => new Byte("128") -> NumberFormatException
    System.out.println("消息: " + e.getMessage());
// => 消息: Value out of range. Value:"128" Radix:10
}
System.out.println("new 的对象与缓存对象不同: " + (new Byte((byte) 1) != Byte.valueOf((byte) 1)));
// => new 的对象与缓存对象不同: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#Byte-String, java.lang.Byte#Byte-byte}}

## 参见

- {{Jref java.lang.Byte#parseByte-String}} —— `Byte(String)` 使用的解析规则
- {{Jref java.lang.Byte#valueOf-byte}} —— 更推荐的装箱入口
- [`Byte`](../index.md) —— 这个类型的全部成员
