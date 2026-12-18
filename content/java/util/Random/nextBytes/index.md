---
title: nextBytes()
compat: java.util.Random#nextBytes
---

# nextBytes()

```java
public void nextBytes(byte[] bytes)
```

## 描述

`Random` 的 **`nextBytes`** 生成随机字节并填入用户提供的字节数组，产生的随机字节数等于数组的长度。

类 `Random` 对 `nextBytes` 的实现等价于：循环调用 `nextInt()`，每次把得到的 32 位按 4 个字节依次写入数组，直到把数组填满。

## 参数

<dl class="api-list">
<dt><code>bytes</code></dt>
<dd>用来接收随机字节的字节数组，调用后其中每个元素都被随机字节覆盖。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `bytes` 为 `null` | `NullPointerException` |

## 示例

**填充字节数组**

<!-- doctest java/util/Random/RandomJob065.java#nextBytes-basic -->
```java
Random byteRng = new Random(42L);
byte[] bytes = new byte[8];
byteRng.nextBytes(bytes);
System.out.println("填好的字节 -> " + Arrays.toString(bytes));
// => 填好的字节 -> [53, -99, 65, -70, -9, -118, -2, 13]
byte[] empty = new byte[0];
byteRng.nextBytes(empty);
System.out.println("空数组长度不变 -> " + empty.length);
// => 空数组长度不变 -> 0
try {
    byteRng.nextBytes(null);
} catch (NullPointerException e) {
    System.out.println("nextBytes(null) 抛: " + e.getClass().getSimpleName());
// => nextBytes(null) 抛: NullPointerException
}
```
<!-- /doctest -->

数组的每个位置都被随机字节覆盖；空数组长度不变；传入 `null` 会抛 `NullPointerException`。

## 版本兼容性

{{Compat java.util.Random#nextBytes}}

## 参见

- {{Jref java.util.Random#nextInt}} —— 提供底层随机位的随机整数方法
- {{Jref java.util.Random#nextLong}} —— 生成随机 `long`
- [`Random`](../index.md) —— 这个类型的全部成员
