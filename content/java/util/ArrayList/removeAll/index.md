---
title: removeAll()
compat: java.util.ArrayList#removeAll
---

# removeAll()

```java
public boolean removeAll(java.util.Collection<?> collection)
```

## 描述

`ArrayList` 的 **`removeAll`** 删掉**所有**出现在另一个集合里的元素，一个不留。

它的方向常被搞反：`a.removeAll(b)` 的意思是"把 `a` 里那些 **`b` 也有的**元素删掉"。想只保留交集，用 {{Jref java.util.ArrayList#retainAll}}。

实现上它会对参数做一次 `contains` 判定，所以传 `HashSet` 比传另一个 `ArrayList` 快得多——前者是 `O(1)` 查，后者是 `O(n)` 查。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要删掉的元素来源集合。参数类型是 <code>Collection&lt;?&gt;</code>，元素类型不必和当前列表相同——<code>List&lt;Object&gt;</code> 里的字符串可以通过传一个 <code>Set&lt;String&gt;</code> 删掉。</dd>
</dl>

## 返回值

| 情况 | 返回值 |
|---|---|
| 至少删掉了一个 | `true` |
| 一个都没删掉（`collection` 为空，或没有交集） | `false` |

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `collection` 为 `null` | `NullPointerException` |

`removeAll(this)` 会清空整个列表（每个元素都在「自己」里）。

## 示例

**批量删掉**

<!-- doctest java/util/ArrayList/Search.java#remove-all -->
```java
ArrayList<String> all = new ArrayList<String>(Arrays.asList("a", "b", "c", "b"));
all.removeAll(Arrays.asList("b", "c"));
System.out.println("批量删掉 b 和 c: " + all);
// => 批量删掉 b 和 c: [a]
```
<!-- /doctest -->

原列表 `[a, b, c, b]` 里的两个 `b` 和一个 `c` 都被删掉，只剩 `[a]`——删的是**所有出现**，不是第一个。

## 版本兼容性

{{Compat java.util.ArrayList#removeAll}}

## 参见

- {{Jref java.util.ArrayList#retainAll}} —— 反过来，只留交集
- {{Jref java.util.ArrayList#removeIf}} —— 条件比「是否在某个集合里」更复杂时用
- {{Jref java.util.ArrayList#clear}} —— 全清
