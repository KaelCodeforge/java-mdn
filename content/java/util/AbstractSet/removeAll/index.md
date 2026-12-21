---
title: removeAll()
compat: java.util.AbstractSet#removeAll
---

# removeAll()

```java
public boolean removeAll(java.util.Collection<?> collection)
```

## 描述

从当前集合中删除所有也包含在指定集合里的元素（可选操作）。如果指定集合本身也是一个 `Set`，这个操作的效果就是把当前集合改成两个集合的**非对称差集**（当前集合减去指定集合）。

本类实现按集合大小选择迭代方向，尽量少遍历：

1. 先对 `collection` 做非空检查（为 `null` 直接抛出 `NullPointerException`）。
2. 分别调用当前集合与 `collection` 的 `size()` 比较大小。
3. 如果当前集合元素更多，就遍历 `collection`，对其中每个元素调用当前集合的 `remove(Object)`，把出现在当前集合里的删掉。
4. 否则（当前集合元素不多于指定集合），遍历当前集合，用 `collection.contains` 检查每个元素，对出现在指定集合里的元素调用迭代器的 `remove()` 删除。

因此无论走哪条路径，最终都依赖子类的可变性：如果 `iterator()` 返回的迭代器不支持 `remove()`，或者子类没有实现可修改的集合，本操作会抛出 `UnsupportedOperationException`。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>包含要从此集合中移除的元素的集合。不能为 <code>null</code>，实现开头就做非空校验。</dd>
</dl>

## 返回值

返回 `boolean`：本次调用至少删掉了一个元素（集合发生了变化）时返回 `true`；没有任何元素被移除时返回 `false`。返回的是布尔结果，不是集合本身。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 本集合不支持 `removeAll` 操作（例如迭代器未实现 `remove`） | `UnsupportedOperationException` |
| 本集合中某个元素的类型与指定集合不兼容（可选限制） | `ClassCastException` |
| 本集合含有 `null` 元素而指定集合不允许 `null`（可选限制）；或者指定集合 `collection` 为 `null` | `NullPointerException` |

## 示例

**基本用法与差集语义**

<!-- doctest java/util/AbstractSet/AbstractSetBasics.java#removeAll-basic -->
```java
ArraySet<String> raSet = setOf(Arrays.asList("a", "b", "c", "d"));
boolean first = raSet.removeAll(Arrays.asList("b", "d"));
System.out.println("第一次 removeAll 返回: " + first + "，剩余: " + raSet);
// => 第一次 removeAll 返回: true，剩余: [a, c]
boolean second = raSet.removeAll(Arrays.asList("b", "d"));
System.out.println("再次 removeAll 同一集合返回: " + second + "，剩余: " + raSet);
// => 再次 removeAll 同一集合返回: false，剩余: [a, c]
ArraySet<String> raOther = setOf(Arrays.asList("c", "z"));
System.out.println("与集合 " + raOther + " 做差集前: " + raSet);
// => 与集合 [c, z] 做差集前: [a, c]
boolean third = raSet.removeAll(raOther);
System.out.println("removeAll(集合) 返回: " + third + "，剩余: " + raSet);
// => removeAll(集合) 返回: true，剩余: [a]
```
<!-- /doctest -->

第一次删除 `b`、`d` 返回 `true`；再次传入同一集合没有元素可删，返回 `false`；用另一个 `Set` 做参数时，剩余元素正好是当前集合减去对方。

**指定集合为 null**

<!-- doctest java/util/AbstractSet/AbstractSetBasics.java#removeAll-null -->
```java
ArraySet<String> nullSet = setOf(Arrays.asList("a", "b"));
try {
    nullSet.removeAll(null);
} catch (NullPointerException e) {
    System.out.println("collection 为 null 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => collection 为 null 抛: NullPointerException，消息: null
}
```
<!-- /doctest -->

`collection` 为 `null` 时，实现开头的非空检查直接抛出 `NullPointerException`，消息为 `null`；注意这是集合本身为 `null` 的情况，而不是集合里含有 `null` 元素。

**只读集合不支持删除**

<!-- doctest java/util/AbstractSet/AbstractSetBasics.java#removeAll-unsupported -->
```java
ReadOnlySet<String> readOnly = new ReadOnlySet<String>(Arrays.asList("a", "b"));
try {
    readOnly.removeAll(Arrays.asList("a", "b", "c", "d"));
} catch (UnsupportedOperationException e) {
    System.out.println("本集合较小、走迭代器 remove 时抛: " + e.getClass().getSimpleName() + "，" + e.getMessage());
// => 本集合较小、走迭代器 remove 时抛: UnsupportedOperationException，只读集合不支持删除
}
try {
    readOnly.removeAll(Collections.singleton("a"));
} catch (UnsupportedOperationException e) {
    System.out.println("指定集合较小、走 remove(Object) 时抛: " + e.getClass().getSimpleName() + "，" + e.getMessage());
// => 指定集合较小、走 remove(Object) 时抛: UnsupportedOperationException，只读集合不支持删除
}
```
<!-- /doctest -->

两次调用分别覆盖了实现里的两条分支：当前集合较小时走迭代器 `remove()`，指定集合较小时走当前集合的 `remove(Object)`，最终都在只读迭代器上抛出 `UnsupportedOperationException`。

## 版本兼容性

{{Compat java.util.AbstractSet#removeAll}}

## 参见

- {{Jref java.util.AbstractSet#equals}} —— 先用 `equals` 确认两个集合内容相同，再看 `removeAll` 的结果
- {{Jref java.util.Set#removeAll}} —— `Set` 接口对批量删除的规范说明
- {{Jref java.util.AbstractCollection#remove}} —— 指定集合更小时实现所走的单元素删除方法
- [`AbstractSet`](../index.md) —— 这个类型的全部成员
