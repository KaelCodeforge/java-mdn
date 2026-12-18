---
title: equals()
compat: java.util.Comparator#equals
---

# equals()

```java
public abstract boolean equals(Object object)
```

## 描述

`Comparator` 的 **`equals`** 方法判断另一个对象是否「等于」这个比较器：只有对方也是比较器、并且施加完全相同的排序时，才允许返回 `true`。它用来判断两个不同实例的比较器不必须逐个元素比较，就能确认它们给出的顺序一致。

### 契约与实现建议

这个方法必须遵守 `Object.equals(Object)` 的一般契约（自反、对称、传递、一致，与 `hashCode` 相容）。这里还加了一条更强的限制：**两个比较器「相等」只看它们是否施加同一个排序，而不看其他状态**。所以一个比较器类如果按排序规则重写了 `equals`，也必须相应地重写 `hashCode`。

javadoc 特别说明：**不重写 `Object.equals(Object)` 永远是安全的**。`Object` 的默认实现按对象身份比较，因此直接用 Lambda 或匿名类做比较器时，两个内容相同的 Lambda 也互不相等。重写 `equals` 只可能在某些场景下提升性能，让程序能快速判断两个不同实例的比较器施加同样的顺序。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与之比较的对象引用。</dd>
</dl>

## 返回值

返回 `boolean`。只有 `object` 也是比较器，且它施加的排序与本比较器相同，才返回 `true`。具体地说，`comp1.equals(comp2)` 为 `true` 蕴含：对任意两个对象引用 `o1`、`o2`，都有 `sgn(comp1.compare(o1, o2)) == sgn(comp2.compare(o1, o2))`。

## 示例

<!-- doctest java/util/Comparator/ComparatorBasics.java#equals-basic -->
```java
ByLength a = new ByLength();
ByLength b = new ByLength();
System.out.println("同一个实例 equals 自己 -> " + a.equals(a));
// => 同一个实例 equals 自己 -> true
System.out.println("按排序规则重写 equals 的两个实例 -> " + a.equals(b));
// => 按排序规则重写 equals 的两个实例 -> true
Comparator<String> lambda1 = (x, y) -> Integer.compare(x.length(), y.length());
Comparator<String> lambda2 = (x, y) -> Integer.compare(x.length(), y.length());
System.out.println("两个 Lambda 默认按对象身份比较 -> " + lambda1.equals(lambda2));
// => 两个 Lambda 默认按对象身份比较 -> false
System.out.println("同一个 Lambda 引用 -> " + lambda1.equals(lambda1));
// => 同一个 Lambda 引用 -> true
System.out.println("重写 equals 的比较器与 Lambda 比较 -> " + a.equals(lambda1));
// => 重写 equals 的比较器与 Lambda 比较 -> false
```
<!-- /doctest -->

示例里 `ByLength` 认为所有同类的实例都施加同一规则，所以两个不同实例 `equals` 返回 `true`；而两个语义相同的 Lambda 各自是不同对象，默认的 `Object.equals` 只能返回 `false`。

## 版本兼容性

{{Compat java.util.Comparator#equals}}

## 参见

- {{Jref java.util.Comparator#compare}} —— 定义的排序规则，也是 `equals` 的判断依据
- {{Jref java.util.Comparator#reversed}} —— 返回新比较器，通常不会与原比较器相等
- [`Comparator`](../index.md) —— 这个类型的全部成员
