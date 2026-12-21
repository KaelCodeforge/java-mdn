---
title: removeElement()
compat: java.util.Vector#removeElement
---

# removeElement()

```java
public boolean removeElement(Object object)
```

## 描述

删除参数在向量中第一次出现（下标最小）的那一个。若找到，则从该位置起的所有后续元素整体前移一位（下标减 1），向量大小减 1。

它与 `remove(Object)` 方法功能相同，是 `Vector` 早期接口风格的老式写法。相等判断遵循：参数为 `null` 时匹配 `null` 元素，否则用 `equals` 比较。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要被删除的元素，可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `boolean`：如果该参数原本是向量中的一个元素并已被删除，返回 `true`；否则返回 `false`，向量保持不变。

## 示例

<!-- doctest java/util/Vector/VectorOps.java#removeElement-basic -->
```java
Vector<String> v12 = new Vector<>(Arrays.asList("a", "b", "a"));
System.out.println("删第一个 a: " + v12.removeElement("a") + "，剩余: " + v12);
// => 删第一个 a: true，剩余: [b, a]
System.out.println("删不存在的 z: " + v12.removeElement("z") + "，剩余: " + v12);
// => 删不存在的 z: false，剩余: [b, a]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#removeElement}}

## 参见

- {{Jref java.util.Vector#remove-Object}} —— `List` 接口上的对应方法
- {{Jref java.util.Vector#removeElementAt}} —— 按下标删除
- {{Jref java.util.Vector#removeAllElements}} —— 清空全部元素
- [`Vector`](../index.md) —— 这个类型的全部成员
