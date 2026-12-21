---
title: nameUUIDFromBytes()
compat: java.util.UUID#nameUUIDFromBytes
---

# nameUUIDFromBytes()

```java
public static UUID nameUUIDFromBytes(byte[] name)
```

## 描述

静态工厂方法，根据指定的字节数组获取一个类型 3（基于名字）的 UUID。

实现上对字节数组计算 MD5 摘要，再把摘要的第 6 个字节高 4 位设为版本 3、第 8 个字节高 2 位设为 IETF 变体。因此这是一个**确定性**的映射：同一个字节数组在任何时候、任何机器上都得到相同的 UUID；数组内容有任何变化，结果就不同。需要随机 UUID 时用 `randomUUID()`；要按“名字空间 + 名字”生成时，调用方自行把这两部分拼进字节数组。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>用于构造 UUID 的字节数组；常用 <code>String.getBytes(StandardCharsets.UTF_8)</code> 把名字转成字节。</dd>
</dl>

## 返回值

返回根据指定数组生成的 `UUID`，其 `version()` 为 3、`variant()` 为 2。相同字节数组总是返回相等的 UUID。

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#nameUUIDFromBytes-md5 -->
```java
UUID named = UUID.nameUUIDFromBytes("hello".getBytes(StandardCharsets.UTF_8));
System.out.println("nameUUIDFromBytes(\"hello\") -> " + named);
// => nameUUIDFromBytes("hello") -> 5d41402a-bc4b-3a76-b971-9d911017c592
System.out.println("version -> " + named.version() + "，variant -> " + named.variant());
// => version -> 3，variant -> 2
UUID again = UUID.nameUUIDFromBytes("hello".getBytes(StandardCharsets.UTF_8));
System.out.println("同样字节结果相同 -> " + named.equals(again));
// => 同样字节结果相同 -> true
UUID another = UUID.nameUUIDFromBytes("hellp".getBytes(StandardCharsets.UTF_8));
System.out.println("字节不同结果不同 -> " + (!named.equals(another)));
// => 字节不同结果不同 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#nameUUIDFromBytes}}

## 参见

- {{Jref java.util.UUID#randomUUID}} —— 每次不同的随机 UUID（版本 4）
- {{Jref java.util.UUID#version}} —— 确认生成结果属于版本 3
- [`UUID`](../index.md) —— 这个类的全部成员
