---
title: lastIndexOf()
compat: java.util.ArrayList#lastIndexOf
---

# lastIndexOf()

```java
public int lastIndexOf(Object object)
```

## 描述

`ArrayList` 的 **`lastIndexOf`** 从尾部往前找某个元素**最后一次**出现的位置，找不到返回 `-1`。

和 `indexOf` 是一对反方向的方法。判断逻辑一样（`equals`），一样 `O(n)`，区别只在扫描方向：`lastIndexOf` 从 `size() - 1` 往 0 走，返回的是**下标最大**的那个匹配。

`indexOf(object) == lastIndexOf(object)` 是「这个元素只出现一次」的简便判据（都为 `-1` 时说明一次都没出现）。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要找的元素，可以是 <code>null</code>。</dd>
</dl>

## 返回值

| 情况 | 返回值 |
|---|---|
| 找到了 | 最大下标 |
| 没找到 | `-1` |
| 只有一个匹配 | 和 `indexOf` 相同 |

## 示例

**找最后一次出现的位置**

<!-- doctest java/util/ArrayList/Search.java#last-index-of -->
```java
ArrayList<String> dup2 = new ArrayList<String>(Arrays.asList("a", "b", "a"));
System.out.println("最后一个 a 在下标: " + dup2.lastIndexOf("a"));
// => 最后一个 a 在下标: 2
System.out.println("找不到返回: " + dup2.lastIndexOf("z"));
// => 找不到返回: -1
```
<!-- /doctest -->

列表是 `[a, b, a]`，`lastIndexOf("a")` 给 2，而 `indexOf("a")` 给 0。

**删掉最后一个匹配**

```java
int i = list.lastIndexOf(target);
if (i >= 0) {
    list.remove(i);
}
```

`remove(Object)` 删的是第一个匹配，想删最后一个只能先取下标再 `remove(int)`。

## 版本兼容性

{{Compat java.util.ArrayList#lastIndexOf}}

## 参见

- {{Jref java.util.ArrayList#indexOf}} —— 从头找第一次出现
- {{Jref java.util.ArrayList#remove}} —— 按值删只删第一个匹配
- {{Jref java.util.ArrayList#contains}} —— 只关心在不在
