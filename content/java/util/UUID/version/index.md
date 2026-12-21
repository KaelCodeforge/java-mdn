---
title: version()
compat: java.util.UUID#version
---

# version()

```java
public int version()
```

## 描述

返回与此 UUID 关联的版本号。版本号描述这个 UUID 是如何生成的。

版本号的含义如下：

| 值 | 含义 |
|---|---|
| 1 | 基于时间的 UUID |
| 2 | DCE 安全 UUID |
| 3 | 基于名字的 UUID |
| 4 | 随机生成的 UUID |

版本号从高 64 位中 `version` 字段（掩码 `0x000000000000F000`）取出，共 4 位。`nameUUIDFromBytes()` 生成的 UUID 版本为 3，`randomUUID()` 生成的版本为 4；通过构造器或 `fromString` 可以构造出任意版本号的 UUID，本方法只读位，不校验它们是否合法。

## 返回值

返回这个 UUID 的版本号，类型为 `int`，取值范围 0 到 15；常见的四种类型分别对应 1、2、3、4。版本号 1 的 UUID 才能使用 `timestamp()`、`clockSequence()` 和 `node()`。

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#version-values -->
```java
UUID v1 = UUID.fromString("00000000-0000-1000-8000-000000000000");
UUID v2 = UUID.fromString("00000000-0000-2000-8000-000000000000");
UUID v3 = UUID.nameUUIDFromBytes("hello".getBytes(StandardCharsets.UTF_8));
UUID v4 = UUID.randomUUID();
System.out.println("v1.version() -> " + v1.version());
// => v1.version() -> 1
System.out.println("v2.version() -> " + v2.version());
// => v2.version() -> 2
System.out.println("nameUUIDFromBytes 的 version -> " + v3.version());
// => nameUUIDFromBytes 的 version -> 3
System.out.println("randomUUID 的 version -> " + v4.version());
// => randomUUID 的 version -> 4
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#version}}

## 参见

- {{Jref java.util.UUID#variant}} —— 描述位布局的变体号
- {{Jref java.util.UUID#randomUUID}} —— 生成版本 4 的 UUID
- {{Jref java.util.UUID#nameUUIDFromBytes}} —— 生成版本 3 的 UUID
- [`UUID`](../index.md) —— 这个类的全部成员
