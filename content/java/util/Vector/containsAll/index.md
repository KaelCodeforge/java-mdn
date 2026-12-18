---
title: containsAll()
compat: java.util.Vector#containsAll
---

# containsAll()

```java
public boolean containsAll(java.util.Collection<?> collection)
```

## 描述

`Vector.containsAll(Collection)` 判断这个 `Vector` 是否包含指定集合中的全部元素。

逐个元素做包含判断，比较规则与 `contains` 相同（元素自己的 `equals`）。传入空集合时，无论 `Vector` 装了什么，结果都是 `true`。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要检查其全部元素是否都在本 <code>Vector</code> 中的集合。</dd>
</dl>

## 返回值

返回 `boolean`：指定集合的每一个元素都在本 `Vector` 中时返回 `true`，否则返回 `false`。指定集合为空时返回 `true`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的集合为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#containsAll -->
```java
Vector<String> all = new Vector<String>(Arrays.asList("甲", "乙", "丙"));
System.out.println("containsAll([甲, 丙]): " + all.containsAll(Arrays.asList("甲", "丙")));
// => containsAll([甲, 丙]): true
System.out.println("containsAll([甲, 丁]): " + all.containsAll(Arrays.asList("甲", "丁")));
// => containsAll([甲, 丁]): false
System.out.println("containsAll(空集合): " + all.containsAll(new ArrayList<String>()));
// => containsAll(空集合): true
try {
    all.containsAll(null);
} catch (NullPointerException e) {
    System.out.println("containsAll(null): " + e.getClass().getSimpleName());
// => containsAll(null): NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#containsAll}}

## 参见

- {{Jref java.util.Vector#contains}} —— 判断单个元素是否存在
- {{Jref java.util.Vector#retainAll}} —— 只保留与指定集合共有的元素
- [`Vector`](../index.md) —— 这个类型的全部成员
