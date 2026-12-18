---
title: equals()
compat: java.util.AbstractSet#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

`AbstractSet` 的 `equals` 实现：把当前集合与指定对象按**内容**比较。当且仅当指定对象也是一个集合（`Set`）、两个集合大小相同，并且指定集合中的每一个成员都包含在当前集合中时返回 `true`。

这个实现让 `equals` 能跨不同的 `Set` 实现正确工作：例如一个 `HashSet` 与一个继承 `AbstractSet` 的自定义集合，只要元素相同、大小相同，彼此调用 `equals` 都返回 `true`。

本类实现的具体步骤：

1. 如果指定对象就是当前集合自己（`object == this`），直接返回 `true`。
2. 如果指定对象不是 `Set`，返回 `false`。
3. 把指定对象当作集合，若它与当前集合的 `size()` 不同，返回 `false`。
4. 否则返回 `containsAll((Collection) object)`；源码还会捕获 `containsAll` 过程中可能抛出的 `ClassCastException` 与 `NullPointerException`，遇到时同样返回 `false`。

注意：本方法依赖子类实现的 `iterator`、`size` 和元素自身的 `equals`。集合中的元素必须正确实现 `equals`，否则包含同一批元素的两个集合也可能比较为不相等。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与此集合比较相等性的对象。可以是任意对象：不是 <code>Set</code> 或为 <code>null</code> 时返回 <code>false</code>。</dd>
</dl>

## 返回值

返回 `boolean`：

- 指定对象就是本集合自身时返回 `true`，不进一步遍历。
- 指定对象是 `Set`、大小与本集合相同且包含本集合的全部元素时返回 `true`，跨不同 `Set` 实现也成立。
- 指定对象不是 `Set`、为 `null`、大小不同或缺少任一元素时返回 `false`。
- 比较过程中 `containsAll` 抛出的 `ClassCastException` / `NullPointerException` 会被本类实现捕获并转成 `false`，不会向外抛出。

## 示例

<!-- doctest java/util/AbstractSet/AbstractSetBasics.java#equals-same-and-different-impl -->
```java
ArraySet<String> eqCustom = setOf(Arrays.asList("x", "y"));
HashSet<String> eqHashSet = new HashSet<String>(Arrays.asList("y", "x"));
System.out.println("ArraySet 与 HashSet 元素相同: " + eqCustom.equals(eqHashSet));
// => ArraySet 与 HashSet 元素相同: true
System.out.println("反向 HashSet.equals(ArraySet): " + eqHashSet.equals(eqCustom));
// => 反向 HashSet.equals(ArraySet): true
System.out.println("同一个对象: " + eqCustom.equals(eqCustom));
// => 同一个对象: true
System.out.println("大小相同但元素不同: " + eqCustom.equals(new HashSet<String>(Arrays.asList("x", "z"))));
// => 大小相同但元素不同: false
System.out.println("大小不同: " + eqCustom.equals(Collections.singleton("x")));
// => 大小不同: false
System.out.println("不是 Set（List）: " + eqCustom.equals(Arrays.asList("x", "y")));
// => 不是 Set（List）: false
System.out.println("参数为 null: " + eqCustom.equals(null));
// => 参数为 null: false
```
<!-- /doctest -->

前三行输出 `true` 说明内容相同即相等、与底层实现无关；传入大小相同的不同元素、大小不同的集合、`List` 或 `null` 都得到 `false`。

## 版本兼容性

{{Compat java.util.AbstractSet#equals}}

## 参见

- {{Jref java.util.AbstractSet#hashCode}} —— 与 `equals` 配套的哈希计算，保证相等对象哈希码相同
- {{Jref java.util.Set#equals}} —— `Set` 接口对相等性的规范定义
- {{Jref java.util.AbstractCollection#containsAll}} —— 本实现最终依赖的包含检查
- [`AbstractSet`](../index.md) —— 这个类型的全部成员
