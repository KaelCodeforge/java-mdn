---
title: contains()
compat: java.util.ArrayDeque#contains
---

# contains()

```java
public boolean contains(Object object)
```

## 描述

`ArrayDeque` 的 **`contains`** 判断双端队列中是否包含指定元素：当且仅当队列中至少存在一个元素 `e` 满足 `o.equals(e)` 时返回 `true`。

由于 `ArrayDeque` 禁止 `null` 元素，传入 `null` 直接返回 `false`，不会抛异常。判断是线性扫描：它按队列顺序逐个用 `equals` 比较（是给定参数调用元素的 `equals`，不是反过来），所以时间复杂度与队列长度成正比。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要检查是否在队列中的对象，对应 javadoc 中的 <code>o</code>；可以为 <code>null</code>，此时总是返回 <code>false</code>。</dd>
</dl>

## 返回值

返回 `boolean`：队列中存在与参数 `equals` 的元素时返回 `true`，否则返回 `false`（`null` 参数也返回 `false`）。它只做判断，不修改队列，不返回元素本身。

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#contains-basic -->
```java
{
ArrayDeque<String> deque = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
System.out.println("contains(b)    -> " + deque.contains("b"));
// => contains(b)    -> true
System.out.println("contains(z)    -> " + deque.contains("z"));
// => contains(z)    -> false
System.out.println("contains(null) -> " + deque.contains(null));
// => contains(null) -> false

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#contains}}

## 参见

- {{Jref java.util.ArrayDeque#remove-Object}}：删除指定元素的一个实例
- {{Jref java.util.ArrayDeque#isEmpty}}：判断队列是否为空
- {{Jref java.util.ArrayDeque#iterator}}：遍历队列元素
- [`ArrayDeque`](../index.md)：这个类型的全部成员
