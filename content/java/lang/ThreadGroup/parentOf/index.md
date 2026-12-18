---
title: parentOf()
compat: java.lang.ThreadGroup#parentOf
---

# parentOf()

```java
public final boolean parentOf(ThreadGroup group)
```

## 描述

`parentOf(ThreadGroup)` 测试本线程组是否就是参数给定的线程组，或是它的祖先线程组。

判断会沿父链向上查找：只要本组出现在 `group` 到顶层组的路径上就返回 `true`。注意接收者是「祖先候选」，参数是「后代」。

## 参数

<dl class="api-list">
<dt><code>group</code></dt>
<dd>要判断的线程组。传 <code>null</code> 时返回 <code>false</code>。</dd>
</dl>

## 返回值

`boolean`：本线程组就是 `group` 本身，或是 `group` 的祖先线程组时返回 `true`；否则返回 `false`。`group` 为 `null` 时返回 `false`。

## 示例

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#parentOf-basic -->
```java
ThreadGroup pRoot = new ThreadGroup("p-root");
ThreadGroup pChild = new ThreadGroup(pRoot, "p-child");
ThreadGroup pGrand = new ThreadGroup(pChild, "p-grandchild");
System.out.println("root.parentOf(root) -> " + pRoot.parentOf(pRoot));
// => root.parentOf(root) -> true
System.out.println("root.parentOf(grandchild) -> " + pRoot.parentOf(pGrand));
// => root.parentOf(grandchild) -> true
System.out.println("child.parentOf(grandchild) -> " + pChild.parentOf(pGrand));
// => child.parentOf(grandchild) -> true
System.out.println("child.parentOf(root) -> " + pChild.parentOf(pRoot));
// => child.parentOf(root) -> false
System.out.println("root.parentOf(null) -> " + pRoot.parentOf(null));
// => root.parentOf(null) -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#parentOf}}

## 参见

- {{Jref java.lang.ThreadGroup#getParent}}：取得直接父组
- [`ThreadGroup`](../index.md)：这个类型的全部成员
