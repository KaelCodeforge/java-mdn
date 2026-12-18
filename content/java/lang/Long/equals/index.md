---
title: equals()
compat: java.lang.Long#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

判断当前 `Long` 对象与指定对象是否**值相等**：当且仅当参数不为 `null` 且是 `Long` 对象、并且包装的 `long` 值相同，才返回 `true`。

包装类比较数值要用 `equals` 而不是 `==`：`==` 比的是引用，只有 `valueOf` 对 `-128 ~ 127` 的缓存范围会复用同一个对象，超出范围每次装箱都可能是新对象。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要比较的对象，可以为 <code>null</code>；是其他包装类型（如 <code>Integer</code>）时一律返回 <code>false</code>。</dd>
</dl>

## 返回值

返回 `boolean`：参数是 `Long` 且数值与当前对象相等时为 `true`，否则（包括 `null` 和非 `Long` 对象）为 `false`。比较的是数值内容，不看引用身份，所以两份独立创建的 `Long.valueOf(1000L)` 用 `equals` 相等。

## 示例

**值相等、类型不同与 null**

<!-- doctest java/lang/Long/LongJob24.java#equals-basic -->
```java
Long a = Long.valueOf(1000L);
Long b = Long.valueOf(1000L);
Long c = Long.valueOf(2000L);
System.out.println("a.equals(b)（值相同）: " + a.equals(b));
// => a.equals(b)（值相同）: true
System.out.println("a.equals(c)（值不同）: " + a.equals(c));
// => a.equals(c)（值不同）: false
System.out.println("a == b（缓存外是两个对象）: " + (a == b));
// => a == b（缓存外是两个对象）: false
System.out.println("a.equals(1000)（Integer）: " + a.equals(1000));
// => a.equals(1000)（Integer）: false
System.out.println("a.equals(null): " + a.equals(null));
// => a.equals(null): false
```
<!-- /doctest -->

**缓存范围内的 == 恰好为 true**

<!-- doctest java/lang/Long/LongJob24.java#equals-cache -->
```java
System.out.println("Long.valueOf(127L) == Long.valueOf(127L): " + (Long.valueOf(127L) == Long.valueOf(127L)));
// => Long.valueOf(127L) == Long.valueOf(127L): true
System.out.println("Long.valueOf(-128L) == Long.valueOf(-128L): " + (Long.valueOf(-128L) == Long.valueOf(-128L)));
// => Long.valueOf(-128L) == Long.valueOf(-128L): true
System.out.println("Long.valueOf(128L) == Long.valueOf(128L): " + (Long.valueOf(128L) == Long.valueOf(128L)));
// => Long.valueOf(128L) == Long.valueOf(128L): false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#equals}}

## 参见

- {{Jref java.lang.Long#hashCode}}：与 `equals` 配套的哈希值
- {{Jref java.lang.Long#compareTo}}：数值大小比较
- {{Jref java.lang.Long#valueOf-long}}：装箱缓存
- [`Long`](../index.md)：这个类型的全部成员
