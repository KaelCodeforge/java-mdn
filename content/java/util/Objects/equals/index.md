---
title: equals()
compat: java.util.Objects#equals
---

# equals()

`Objects` 的 **`equals`** 是「两边都可能是 `null`」的安全版 `equals`：`a.equals(b)` 在 `a` 为 `null` 时直接崩，`Objects.equals(a, b)` 不会。

```java
public static boolean equals(Object, Object)
```

它的实现就是两行：

```java
public static boolean equals(Object a, Object b) {
    return (a == b) || (a != null && a.equals(b));
}
```

先比引用（同一个对象省一次 `equals`），再判 `a` 非空后调 `a.equals(b)`。所以判断规则完全由 `a` 的 `equals` 决定。

## 参数

<dl class="api-list">
<dt><code>a</code></dt>
<dd>第一个对象，可以为 <code>null</code>。<strong>判定规则用的是它的 <code>equals</code></strong>。</dd>
<dt><code>b</code></dt>
<dd>第二个对象，可以为 <code>null</code>。</dd>
</dl>

## 返回值

| 情况 | 返回值 |
|---|---|
| 两个都是 `null` | `true` |
| 只有一个是 `null` | `false` |
| 同一个对象（`a == b`） | `true` |
| 否则 | `a.equals(b)` 的结果 |

注意 `equals` 不对称是个真问题：`a` 的 `equals` 认为相等、`b` 的 `equals` 认为不等时，`Objects.equals(a, b)` 和 `Objects.equals(b, a)` 结果会不一样。所以自己写 `equals` 时参数类型要用具体类或接口，别用 `Object` 随便兼容。

## 示例

**两边都可能为 null**

<!-- doctest java/util/Objects/Utility.java#equals -->
```java
System.out.println("两边都是 null: " + Objects.equals(null, null));
// => 两边都是 null: true
System.out.println("一边 null: " + Objects.equals("a", null));
// => 一边 null: false
System.out.println("内容相同: " + Objects.equals(new String("hi"), "hi"));
// => 内容相同: true
System.out.println("值对象相同: " + Objects.equals(new Point(1, 2), new Point(1, 2)));
// => 值对象相同: true
```
<!-- /doctest -->

`Objects.equals(null, null)` 给 `true`——这正是直接调 `.equals` 做不到的。

**写自己的 equals 时**

```java
@Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Point)) return false;
    Point p = (Point) o;
    return x == p.x && Objects.equals(name, p.name);   // name 可能是 null
}
```

## 版本兼容性

{{Compat java.util.Objects#equals}}

## 参见

- {{Jref java.util.Objects#deepEquals}} —— 参数是数组时的版本
- {{Jref java.util.Objects#hashCode}} —— 与 `equals` 配对，重写一个就得重写另一个
- {{Jref java.util.Objects#isNull}} —— 只想判断"是不是 `null`"
