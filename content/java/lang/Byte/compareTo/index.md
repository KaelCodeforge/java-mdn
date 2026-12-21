---
title: compareTo()
compat: java.lang.Byte#compareTo
---

# compareTo()

```java
public int compareTo(Byte anotherByte)
```

## 描述

`Byte` 的实例方法 **`compareTo(Byte)`** 按有符号数值比较两个 `Byte` 对象，是 `Comparable<Byte>` 的实现。

## 参数

<dl class="api-list">
<dt><code>anotherByte</code></dt>
<dd>要比较的另一个 <code>Byte</code> 对象。</dd>
</dl>

## 返回值

返回 `int`：当前对象与该参数数值相等时返回 `0`，当前对象数值小于参数时返回小于 `0` 的值，大于参数时返回大于 `0` 的值（有符号比较）。这一自然顺序与 `equals` 一致，因此 `Byte` 对象可以直接排序或放入有序集合。

## 异常

参数为 `null` 时，访问其内部值会抛出 `NullPointerException`。

| 情况 | 抛出的异常 |
|---|---|
| `anotherByte` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Byte/ByteJob049.java#compareTo-basic -->
```java
Byte ca = Byte.valueOf((byte) 10);
Byte cb = Byte.valueOf((byte) 20);
System.out.println("a.compareTo(b) < 0: " + (ca.compareTo(cb) < 0));
// => a.compareTo(b) < 0: true
System.out.println("a.compareTo(a) == 0: " + (ca.compareTo(ca) == 0));
// => a.compareTo(a) == 0: true
System.out.println("b.compareTo(a) > 0: " + (cb.compareTo(ca) > 0));
// => b.compareTo(a) > 0: true
List<Byte> list = new ArrayList<>(Arrays.asList((byte) 3, (byte) -1, (byte) 2));
Collections.sort(list);
System.out.println("排序后: " + list);
// => 排序后: [-1, 2, 3]
Byte[] array = {(byte) 3, (byte) -1, (byte) 2};
Arrays.sort(array);
System.out.println("数组排序后: " + Arrays.toString(array));
// => 数组排序后: [-1, 2, 3]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Byte#compareTo}}

## 参见

- {{Jref java.lang.Byte#compare}} —— 静态版本，比较两个原始 `byte`
- {{Jref java.lang.Byte#equals}} —— 只判断是否相等
- [`Byte`](../index.md) —— 这个类型的全部成员
