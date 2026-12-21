---
title: compareTo()
compat: java.util.UUID#compareTo
---

# compareTo()

```java
public int compareTo(java.util.UUID value)
```

## 描述

把这个 UUID 与指定的 UUID 比较大小。两个 UUID 比较时，第一个不相同的最高有效字段较大的那个 UUID 更大；由于 `UUID` 实现了 `Comparable<UUID>`，可以直接交给排序和比较工具使用。

当前实现先把两个 UUID 当作由高 64 位、低 64 位组成的数来比：先比 `getMostSignificantBits()`，不同就定出结果；高 64 位相同再比 `getLeastSignificantBits()`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要与此 UUID 比较的 UUID。</dd>
</dl>

## 返回值

返回 `int`：当这个 UUID 小于、等于、大于 `value` 时，分别返回 `-1`、`0`、`1`（严格来说返回值的符号有意义，不保证是别的负整数）。`value` 为 `null` 时按 `Comparable` 约定抛 `NullPointerException`。

## 示例

<!-- doctest java/util/UUID/UuidJob063.java#compareTo-order -->
```java
UUID u1 = UUID.fromString("00000000-0000-0000-0000-000000000001");
UUID u2 = UUID.fromString("00000000-0000-0000-0000-000000000002");
UUID u3 = UUID.fromString("00000000-0001-0000-0000-000000000000");
System.out.println("u1.compareTo(u2) -> " + u1.compareTo(u2) + "（高位相同，再比低位）");
// => u1.compareTo(u2) -> -1（高位相同，再比低位）
System.out.println("u2.compareTo(u1) -> " + u2.compareTo(u1));
// => u2.compareTo(u1) -> 1
System.out.println("u1.compareTo(u1) -> " + u1.compareTo(u1));
// => u1.compareTo(u1) -> 0
System.out.println("u2.compareTo(u3) -> " + u2.compareTo(u3) + "（u3 高位更大，低位不参与）");
// => u2.compareTo(u3) -> -1（u3 高位更大，低位不参与）
List<UUID> sorted = new ArrayList<UUID>(Arrays.asList(u3, u2, u1));
Collections.sort(sorted);
System.out.println("排序后 -> " + sorted);
// => 排序后 -> [00000000-0000-0000-0000-000000000001, 00000000-0000-0000-0000-000000000002, 00000000-0001-0000-0000-000000000000]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.UUID#compareTo}}

## 参见

- {{Jref java.util.UUID#equals}} —— 判断逐位是否相同
- {{Jref java.util.UUID#getMostSignificantBits}} / {{Jref java.util.UUID#getLeastSignificantBits}} —— 比较时用到的两半
- [`UUID`](../index.md) —— 这个类的全部成员
