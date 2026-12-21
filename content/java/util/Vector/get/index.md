---
title: get()
compat: java.util.Vector#get
---

# get()

```java
public E get(int index)
```

## 描述

`Vector.get(int)` 返回这个 `Vector` 中指定位置的元素。

下标从 0 开始，必须小于 `size()`。因为 `Vector` 实现了 `RandomAccess` 且底层是数组，按下标读取是常数时间。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要返回元素的下标，合法范围是 <code>0</code> 到 <code>size() - 1</code>。</dd>
</dl>

## 返回值

返回 `E`：指定下标处的元素。下标不在 `0` 到 `size() - 1` 范围内时抛 `ArrayIndexOutOfBoundsException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= size()` | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#get -->
```java
Vector<String> indexed = new Vector<String>(Arrays.asList("甲", "乙", "丙"));
System.out.println("get(0)=" + indexed.get(0) + "，get(2)=" + indexed.get(2));
// => get(0)=甲，get(2)=丙
try {
    indexed.get(3);
} catch (ArrayIndexOutOfBoundsException ex) {
    System.out.println("index == size: " + ex.getClass().getSimpleName());
// => index == size: ArrayIndexOutOfBoundsException
}
try {
    indexed.get(-1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("index < 0: " + ex.getClass().getSimpleName());
// => index < 0: ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#get}}

## 参见

- {{Jref java.util.Vector#elementAt}} —— 功能相同的老式方法
- {{Jref java.util.Vector#set}} —— 替换指定位置的元素
- {{Jref java.util.Vector#indexOf-Object}} —— 按值反查下标
- [`Vector`](../index.md) —— 这个类型的全部成员
