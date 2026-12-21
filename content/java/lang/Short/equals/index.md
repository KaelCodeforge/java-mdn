---
title: equals()
compat: java.lang.Short#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`Short` 的 **`equals(Object)`** 比较当前对象与指定对象：当且仅当参数不为 `null`、且是一个数值相同的 `Short` 对象时返回 `true`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与之比较的对象。</dd>
</dl>

## 返回值

参数是 `Short` 且保存的 `short` 值与当前对象相等时返回 `true`；参数为 `null`、是其他类型（包括 `Integer` 等其它包装类）或数值不同时返回 `false`。比较的是数值，因此 `new Short((short) 5)` 与另一个 `new Short((short) 5)` 也相等。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#equals-basic -->
```java
Short a = new Short((short) 5);
Short b = new Short((short) 5);
Short c = new Short((short) 6);
System.out.println("a.equals(b) = " + a.equals(b));
// => a.equals(b) = true
System.out.println("a.equals(c) = " + a.equals(c));
// => a.equals(c) = false
System.out.println("a.equals(null) = " + a.equals(null));
// => a.equals(null) = false
System.out.println("a.equals(Integer.valueOf(5)) = " + a.equals(Integer.valueOf(5)));
// => a.equals(Integer.valueOf(5)) = false
System.out.println("a.equals(\"5\") = " + a.equals("5"));
// => a.equals("5") = false
System.out.println("a == b: " + (a == b));
// => a == b: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#equals}}

## 参见

- {{Jref java.lang.Short#hashCode}} —— 与 `equals` 配套的哈希值
- {{Jref java.lang.Short#compareTo}} —— 需要大小关系时用它
- [`Short`](../index.md) —— 这个类型的全部成员
