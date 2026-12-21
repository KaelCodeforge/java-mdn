---
title: indexOf()
compat: java.util.ArrayList#indexOf
---

# indexOf()

```java
public int indexOf(Object object)
```

## 描述

`ArrayList` 的 **`indexOf`** 从头开始找某个元素第一次出现的位置，找不到返回 `-1`。

它是 `contains` 的加强版：`contains(object)` 本质上就是 `indexOf(object) >= 0`。同样是 `equals` 比较、同样 `O(n)`。

因为找不到时返回 `-1` 而不是抛异常，也不返回 `null`，所以判断「在不在」要写 `>= 0` 或 `!= -1`，别写成 `> 0`——元素正好在 0 号位时会出错。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要找的元素，可以是 <code>null</code>。</dd>
</dl>

## 返回值

| 情况 | 返回值 |
|---|---|
| 找到了 | 最小下标（`0` 起） |
| 没找到 | `-1` |
| 找 `null` 且列表里没有 `null` | `-1` |

**返回 `-1` 而不是抛异常，也不返回 `null`。**

## 示例

**找第一次出现的位置**

<!-- doctest java/util/ArrayList/Search.java#index-of -->
```java
ArrayList<String> dup = new ArrayList<String>(Arrays.asList("a", "b", "a"));
System.out.println("第一个 a 在下标: " + dup.indexOf("a"));
// => 第一个 a 在下标: 0
System.out.println("找不到返回: " + dup.indexOf("z"));
// => 找不到返回: -1
```
<!-- /doctest -->

列表是 `[a, b, a]`，`indexOf("a")` 给 0（第一个），`indexOf("z")` 给 -1。

**用下标做后续操作**

```java
int i = list.indexOf(target);
if (i >= 0) {
    list.set(i, replacement);
}
```

拿到下标后可以 `get` / `set` / `remove(int)`，这是「先找再改」的标准写法。要小心 `indexOf` 与随后的修改之间有没有别的线程在动这个列表。

## 版本兼容性

{{Compat java.util.ArrayList#indexOf}}

## 参见

- {{Jref java.util.ArrayList#lastIndexOf}} —— 从尾部往前找
- {{Jref java.util.ArrayList#contains}} —— 只关心在不在
- {{Jref java.util.ArrayList#get}} —— 拿到下标后取值
- {{Jref java.util.ArrayList#remove}} —— 拿到下标后删掉
