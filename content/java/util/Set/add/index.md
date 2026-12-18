---
title: add()
compat: java.util.Set#add
---

# add()

```java
public abstract boolean add(E element)
```

## 描述

如果这个 set 还不包含指定元素，就把它加入（可选操作）。更正式地：当且仅当 set 中不存在元素 `e2` 满足 `(element==null ? e2==null : element.equals(e2))` 时，把 `element` 加入。如果 set 已经包含该元素，调用不会改变 set 并返回 `false`。这一规定与构造器的约定结合，确保 set 永远不会包含重复元素。

上面的规定并不意味着 set 必须接受所有元素：set 可以拒绝加入某个元素（包括 `null`）并抛出异常，具体见 `Collection.add` 的规范。各实现应当在文档中写明自己对可包含元素的限制，例如 `TreeSet` 按自然顺序排序时不允许放入 `null`。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要加入这个 set 的元素。</dd>
</dl>

## 返回值

如果这个 set 之前不包含指定元素、本次调用确实把它加入了，返回 `true`；如果元素已经存在、set 保持不变，返回 `false`。支持该操作的实现不能用 `false` 表示「因为别的原因拒绝」。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 set 不支持 `add` 操作 | `UnsupportedOperationException` |
| 指定元素的类型不允许加入这个 set | `ClassCastException` |
| 指定元素为 `null` 且这个 set 不允许 `null` 元素 | `NullPointerException` |
| 元素的某个属性不允许它加入这个 set | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/Set/SetJob063.java#add-basic -->
```java
Set<String> added = new LinkedHashSet<String>();
System.out.println("add 新元素 -> " + added.add("x"));
// => add 新元素 -> true
System.out.println("再次 add 同一元素 -> " + added.add("x"));
// => 再次 add 同一元素 -> false
System.out.println("add null -> " + added.add(null));
// => add null -> true
System.out.println("内容 -> " + added);
// => 内容 -> [x, null]
Set<String> readOnly = Collections.unmodifiableSet(new LinkedHashSet<String>());
try {
    readOnly.add("x");
} catch (UnsupportedOperationException ex) {
    System.out.println("不可修改 Set add -> " + ex.getClass().getSimpleName());
// => 不可修改 Set add -> UnsupportedOperationException
}
Set<String> sortedAdd = new TreeSet<String>();
try {
    sortedAdd.add(null);
} catch (NullPointerException ex) {
    System.out.println("TreeSet add null -> " + ex.getClass().getSimpleName());
// => TreeSet add null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#add}}

## 参见

- {{Jref java.util.Set#addAll}} —— 一次并入另一个集合的全部元素
- {{Jref java.util.Set#contains}} —— 先判断在不在，再决定是否 `add`
- {{Jref java.util.Set#remove}} —— 反向操作：删掉一个元素
- [`Set`](../index.md) —— 这个接口的全部成员
