---
title: randomUUID()
compat: java.util.UUID#randomUUID
---

# randomUUID()

```java
public static UUID randomUUID()
```

## 描述

静态工厂方法，返回一个类型 4（伪随机生成）的 UUID。这个 UUID 使用密码学强度的伪随机数生成器产生。

生成过程取 16 个随机字节，把其中第 6 个字节的高 4 位设为版本号 4、第 8 个字节的高 2 位设为 IETF 变体，其余位全部随机。因此每次调用得到的值几乎不可能相同，适合作为订单号、会话 ID、文件名等需要全局唯一的标识；需要可复现、由固定输入决定的 UUID 时改用 `nameUUIDFromBytes()`。

## 返回值

返回一个随机生成的 `UUID`，其 `version()` 为 4、`variant()` 为 2，`toString()` 是标准的 36 字符小写十六进制字符串。

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#randomUUID-v4 -->
```java
UUID r1 = UUID.randomUUID();
System.out.println("version -> " + r1.version());
// => version -> 4
System.out.println("variant -> " + r1.variant());
// => variant -> 2
System.out.println("toString 长度 -> " + r1.toString().length());
// => toString 长度 -> 36
System.out.println("toString 能解析回相等的 UUID -> " + r1.equals(UUID.fromString(r1.toString())));
// => toString 能解析回相等的 UUID -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#randomUUID}}

## 参见

- {{Jref java.util.UUID#nameUUIDFromBytes}} —— 确定性生成的名字 UUID（版本 3）
- {{Jref java.util.UUID#version}} / {{Jref java.util.UUID#variant}} —— 确认随机 UUID 的版本与变体
- [`UUID`](../index.md) —— 这个类的全部成员
