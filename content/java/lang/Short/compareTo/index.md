---
title: compareTo()
compat: java.lang.Short#compareTo
---

# compareTo()

```java
public int compareTo(Short anotherShort)
```

## 描述

`Short` 的实例方法 **`compareTo(Short)`** 按有符号数值比较当前对象与另一个 `Short`，是 `Comparable<Short>` 的实现。

## 参数

<dl class="api-list">
<dt><code>anotherShort</code></dt>
<dd>要与当前对象比较的 <code>Short</code>。</dd>
</dl>

## 返回值

返回 `int`：与参数数值相等时为 `0`，当前对象小于参数时为负数，当前对象大于参数时为正数。自然顺序与 {{Jref java.lang.Short#equals}} 一致，所以 `Collections.sort`、`Arrays.sort` 和有序集合都能直接对 `Short` 排序。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#compareTo-basic -->
```java
Short ca = Short.valueOf((short) 10);
Short cb = Short.valueOf((short) 20);
System.out.println("a.compareTo(b) < 0: " + (ca.compareTo(cb) < 0));
// => a.compareTo(b) < 0: true
System.out.println("a.compareTo(a) == 0: " + (ca.compareTo(ca) == 0));
// => a.compareTo(a) == 0: true
System.out.println("b.compareTo(a) > 0: " + (cb.compareTo(ca) > 0));
// => b.compareTo(a) > 0: true
List<Short> list = new ArrayList<>(Arrays.asList((short) 3, (short) -1, (short) 2));
Collections.sort(list);
System.out.println("排序后: " + list);
// => 排序后: [-1, 2, 3]
Short[] array = {(short) 3, (short) -1, (short) 2};
Arrays.sort(array);
System.out.println("数组排序后: " + Arrays.toString(array));
// => 数组排序后: [-1, 2, 3]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#compareTo}}

## 参见

- {{Jref java.lang.Short#compare}} —— 静态版本，比较两个原始 `short`
- {{Jref java.lang.Short#equals}} —— 只判断是否相等
- [`Short`](../index.md) —— 这个类型的全部成员
