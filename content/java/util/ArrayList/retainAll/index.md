---
title: retainAll()
compat: java.util.ArrayList#retainAll
---

# retainAll()

```java
public boolean retainAll(java.util.Collection<?> collection)
```

## 描述

`ArrayList` 的 **`retainAll`** 是 `removeAll` 的反面：**只保留**那些也出现在另一个集合里的元素，其余全删。

换成集合论的说法：`a.retainAll(b)` 让 `a` 变成 `a ∩ b`。它是**就地**修改，不返回新列表。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要保留的元素来源集合。参数类型是 <code>Collection&lt;?&gt;</code>，元素类型不必相同。</dd>
</dl>

## 返回值

| 情况 | 返回值 |
|---|---|
| 确实删掉了东西 | `true` |
| 什么都没删（`a` 本来就是 `b` 的子集） | `false` |

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `collection` 为 `null` | `NullPointerException` |

给空集合会清空整个列表（`a ∩ ∅ = ∅`）；`retainAll(this)` 什么都不做。

## 示例

**只留交集**

<!-- doctest java/util/ArrayList/Search.java#retain-all -->
```java
ArrayList<String> keep = new ArrayList<String>(Arrays.asList("a", "b", "c", "b"));
keep.retainAll(Arrays.asList("b", "c"));
System.out.println("只留下 b 和 c: " + keep);
// => 只留下 b 和 c: [b, c, b]
```
<!-- /doctest -->

原列表 `[a, b, c, b]` 只留下 `b` 和 `c`，重复的 `b` 两个都留着——`retainAll` 不做去重，要顺带去重得自己再走一遍 `LinkedHashSet`。

**求交集但不想破坏原列表**

```java
List<String> both = new ArrayList<>(a);   // 先复制
both.retainAll(b);                        // 交集落在副本上
```

## 版本兼容性

{{Compat java.util.ArrayList#retainAll}}

## 参见

- {{Jref java.util.ArrayList#removeAll}} —— 反方向，删掉交集
- {{Jref java.util.ArrayList#removeIf}} —— 用任意条件筛
- {{Jref java.util.ArrayList#ArrayList}} —— 想保留原列表时先按它复制一份
