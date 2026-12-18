---
title: elementAt()
compat: java.util.Vector#elementAt
---

# elementAt()

```java
public E elementAt(int index)
```

## 描述

`Vector.elementAt(int)` 返回指定下标处的元素。功能上与 `List` 接口的 `get(int)` 完全相同。

这是集合框架之前就有的老式方法；新代码通常直接写 `get(index)`。下标从 0 开始，必须小于 `size()`。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要读取的元素下标，合法范围是 <code>0</code> 到 <code>size() - 1</code>。</dd>
</dl>

## 返回值

返回 `E`：指定下标处的元素。下标不在 `0` 到 `size() - 1` 范围内时抛 `ArrayIndexOutOfBoundsException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= size()` | `ArrayIndexOutOfBoundsException` |

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#elementAt -->
```java
Vector<String> elems = new Vector<String>(Arrays.asList("甲", "乙", "丙"));
System.out.println("elementAt(0)=" + elems.elementAt(0) + "，elementAt(2)=" + elems.elementAt(2));
// => elementAt(0)=甲，elementAt(2)=丙
try {
    elems.elementAt(3);
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("index == size: " + e.getClass().getSimpleName());
// => index == size: ArrayIndexOutOfBoundsException
}
try {
    elems.elementAt(-1);
} catch (IndexOutOfBoundsException e) {
    System.out.println("index < 0: " + e.getClass().getSimpleName());
// => index < 0: ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#elementAt}}

## 参见

- {{Jref java.util.Vector#get}} —— 对应的 `List` 接口方法
- {{Jref java.util.Vector#firstElement}} —— 取下标 0 的元素
- {{Jref java.util.Vector#lastElement}} —— 取最后一个元素
- [`Vector`](../index.md) —— 这个类型的全部成员
