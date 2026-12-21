---
title: removeRange()
compat: java.util.Vector#removeRange
---

# removeRange()

```java
protected void removeRange(int value, int other)
```

## 描述

删除列表中下标位于 `fromIndex`（含）到 `toIndex`（不含）之间的所有元素。后续元素整体左移（下标减小），列表长度缩短 `toIndex - fromIndex`。当 `toIndex == fromIndex` 时不做任何修改。

这是一个 **protected** 方法，只能由 `Vector` 的子类或同包代码调用，常见用途是让子类对外暴露按区间删除的能力。若两个下标之外的参数不合法，底层数组复制会抛下标相关异常，调用方应先自行校验区间。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>区间起点下标（包含），对应源码中的 <code>fromIndex</code>。</dd>
<dt><code>other</code></dt>
<dd>区间终点下标（不包含），对应源码中的 <code>toIndex</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

示例在测试类里定义了一个子类，借它的公开方法调用 protected 的 `removeRange`。

<!-- doctest java/util/Vector/VectorOps.java#removeRange-basic -->
```java
CuttableVector<String> v15 = new CuttableVector<>();
v15.addAll(Arrays.asList("a", "b", "c", "d", "e"));
v15.cut(1, 4);
System.out.println("删 [1, 4) 后: " + v15);
// => 删 [1, 4) 后: [a, e]
v15.cut(1, 1);
System.out.println("空区间无变化: " + v15);
// => 空区间无变化: [a, e]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#removeRange}}

## 参见

- {{Jref java.util.Vector#subList}} —— 拿到区间视图后调用 `clear()`，是不写子类也能删区间的方法
- {{Jref java.util.Vector#removeElementAt}} —— 删除单个下标
- [`Vector`](../index.md) —— 这个类型的全部成员
