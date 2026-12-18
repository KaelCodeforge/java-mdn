---
title: contains()
compat: java.util.TreeSet#contains
---

# contains()

```java
public boolean contains(Object object)
```

## 描述

`TreeSet` 的 **`contains`** 判断集合是否包含指定元素：存在则返回 `true`，否则返回 `false`。它只查找，不修改集合。按规范，形式化条件是存在某个元素 `e` 满足 `(o == null ? e == null : o.equals(e))`；但 `TreeSet` 实际按 `compareTo` / `compare` 的查找路径判断，比较结果为 0 就视为命中，所以排序规则与 `equals` 一致时，两种口径的结果才相同。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要检查是否在当前集合中的对象。</dd>
</dl>

## 返回值

集合包含指定元素时返回 `true`，否则返回 `false`；空集合恒返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定对象无法与集合中现有的元素比较 | `ClassCastException` |
| 指定元素为 `null`，且集合使用自然顺序，或比较器不允许 `null` | `NullPointerException` |

## 示例

**判断元素是否存在**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#contains-basic -->
```java
TreeSet<String> contained = new TreeSet<>();
contained.add("apple");
contained.add("banana");
System.out.println("contains(\"apple\") -> " + contained.contains("apple"));
// => contains("apple") -> true
System.out.println("contains(\"cherry\") -> " + contained.contains("cherry"));
// => contains("cherry") -> false
System.out.println("空集合 contains(\"apple\") -> " + new TreeSet<String>().contains("apple"));
// => 空集合 contains("apple") -> false
try {
    contained.contains(null);
} catch (NullPointerException ex) {
    System.out.println("自然顺序下 contains(null) -> " + ex.getClass().getSimpleName());
// => 自然顺序下 contains(null) -> NullPointerException
}
TreeSet<Object> containedMixed = new TreeSet<>();
containedMixed.add("a");
try {
    containedMixed.contains(Integer.valueOf(1));
} catch (ClassCastException ex) {
    System.out.println("不可比较的类型 -> " + ex.getClass().getSimpleName());
// => 不可比较的类型 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#contains}}

## 参见

- {{Jref java.util.TreeSet#add}} —— 加入元素
- {{Jref java.util.TreeSet#remove}} —— 移除元素
- {{Jref java.util.TreeSet#ceiling}} —— 查找最近的元素
- [`TreeSet`](../index.md) —— 这个类型的全部成员
