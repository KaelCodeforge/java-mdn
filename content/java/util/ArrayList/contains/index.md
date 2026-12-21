---
title: contains()
compat: java.util.ArrayList#contains
---

# contains()

```java
public boolean contains(Object object)
```

## 描述

`ArrayList` 的 **`contains`** 判断列表里有没有某个元素，判断依据是 `equals`，不是引用。

实现上就是从下标 0 一路 `equals` 到末尾，**`O(n)`**。所以"每次都 `contains` 再 `add`"来去重的写法是 `O(n²)`，元素多了应该换 `HashSet`。

`String`、`Integer` 这些值对象比较的是内容；自己写的类如果没有重写 `equals`，比的就是引用，两个内容相同的对象会判为不相等。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要找的元素。可以是 <code>null</code>——此时找的是「列表里有没有 <code>null</code> 元素」，结果可能是 <code>true</code>。</dd>
</dl>

## 返回值

| 情况 | 返回值 |
|---|---|
| 找到至少一个 `equals` 相等的元素 | `true` |
| 一个都没有 | `false` |
| 列表为空 | `false` |
| `object` 为 `null` 且列表里有 `null` | `true` |

## 示例

**找在不在**

<!-- doctest java/util/ArrayList/Search.java#contains -->
```java
ArrayList<String> list = new ArrayList<String>(Arrays.asList("甲", "乙", "丙"));
System.out.println("找乙: " + list.contains("乙"));
// => 找乙: true
System.out.println("找丁: " + list.contains("丁"));
// => 找丁: false
System.out.println("找 null: " + list.contains(null));
// => 找 null: false
```
<!-- /doctest -->

`找 null: false` 说明列表里没有 `null` 元素——`contains(null)` 本身不会抛异常。

**为什么自己的类要重写 `equals`**

```java
class Point {
    int x, y;
    Point(int x, int y) { this.x = x; this.y = y; }
}

List<Point> ps = new ArrayList<>();
ps.add(new Point(1, 2));
System.out.println(ps.contains(new Point(1, 2)));   // false，没有 equals 就是比引用
```

要让上面打印 `true`，得给 `Point` 补上 `equals` 与 `hashCode`（用 {{Jref java.util.Objects#equals}} / {{Jref java.util.Objects#hash}} 写最省事）。

## 版本兼容性

{{Compat java.util.ArrayList#contains}}

## 参见

- {{Jref java.util.ArrayList#indexOf}} —— 不但知道在不在，还知道在哪
- {{Jref java.util.ArrayList#remove}} —— 按值删的时候用的也是同一套 `equals` 判定
- {{Jref java.util.Objects#equals}} —— 写自己的 `equals` 时用它兜住 `null`
