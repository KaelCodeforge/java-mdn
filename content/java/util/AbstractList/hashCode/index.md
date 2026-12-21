---
title: hashCode()
compat: java.util.AbstractList#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

`hashCode()` 返回此列表的哈希码。`AbstractList` 的默认实现与 `List.hashCode` 文档中的列表哈希函数完全一致：从 `hashCode = 1` 开始，按迭代顺序对每个元素 `e` 执行 `hashCode = 31 * hashCode + (e == null ? 0 : e.hashCode())`。因此内容相同的不同列表实现（`ArrayList`、`LinkedList`、`Arrays.asList` 等）得到的哈希码相同。

## 返回值

返回 `int`：按上述公式计算。空列表的哈希码为 `1`；`null` 元素按 `0` 参与计算。它与 {{Jref java.util.AbstractList#equals}} 一致：两个列表相等则哈希码必然相等。

## 示例

<!-- doctest java/util/AbstractList/AbstractListJob060.java#hashCode-formula -->
```java
ArrayBacked<String> list = new ArrayBacked<String>(Arrays.asList("a", "b"));
System.out.println("[\"a\", \"b\"] 的 hashCode: " + list.hashCode());
// => ["a", "b"] 的 hashCode: 4066
System.out.println("与 ArrayList 相同: " + (list.hashCode() == new ArrayList<String>(Arrays.asList("a", "b")).hashCode()));
// => 与 ArrayList 相同: true
System.out.println("与 Arrays.asList 相同: " + (list.hashCode() == Arrays.asList("a", "b").hashCode()));
// => 与 Arrays.asList 相同: true
System.out.println("空列表的 hashCode: " + new ArrayBacked<String>().hashCode());
// => 空列表的 hashCode: 1
System.out.println("单个 null 的 hashCode: " + new ArrayBacked<String>(Arrays.asList((String) null)).hashCode());
// => 单个 null 的 hashCode: 31
System.out.println("手工按 31*h + e.hashCode() 计算: " + (31 * (31 * 1 + "a".hashCode()) + "b".hashCode()));
// => 手工按 31*h + e.hashCode() 计算: 4066
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractList#hashCode}}

## 参见

- {{Jref java.util.AbstractList#equals}}: 只比较内容与顺序
- {{Jref java.util.List#hashCode}}: 接口定义的哈希公式
- [`AbstractList`](../index.md): 这个类型的全部成员
