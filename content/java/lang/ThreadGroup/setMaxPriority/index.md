---
title: setMaxPriority()
compat: java.lang.ThreadGroup#setMaxPriority
---

# setMaxPriority()

```java
public final void setMaxPriority(int priority)
```

## 描述

`setMaxPriority(int)` 设置本线程组的最大优先级。组内已经拥有更高优先级的线程不受影响；方法先调用本组的 `checkAccess()`，启用安全管理器且没有权限时抛 `SecurityException`。

具体规则分三步：

1. 如果参数小于 `Thread.MIN_PRIORITY` 或大于 `Thread.MAX_PRIORITY`，最大优先级保持不变，方法直接返回。
2. 否则，本组的上限设为参数值与父组当前上限中的较小者；系统线程组没有父组，直接设为参数值。
3. 然后对属于本组的每个直接子组递归调用 `setMaxPriority(priority)`，所以整棵子树的线程组会一起收紧。

## 参数

<dl class="api-list">
<dt><code>priority</code></dt>
<dd>新的最大优先级。合法范围是 <code>Thread.MIN_PRIORITY</code> 到 <code>Thread.MAX_PRIORITY</code>，超出范围时调用不产生任何变化。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前线程没有修改本线程组的权限 | `SecurityException` |

## 示例

**不能超过父组上限；设置合法值后生效**

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#setMaxPriority-basic -->
```java
ThreadGroup priParent = new ThreadGroup("pri-parent");
priParent.setMaxPriority(7);
ThreadGroup priChild = new ThreadGroup(priParent, "pri-child");
System.out.println("子组初始继承父组上限 -> " + priChild.getMaxPriority());
// => 子组初始继承父组上限 -> 7
priChild.setMaxPriority(9);
System.out.println("子组设 9（不能超过父组上限 7）-> " + priChild.getMaxPriority());
// => 子组设 9（不能超过父组上限 7）-> 7
priChild.setMaxPriority(2);
System.out.println("子组设 2 -> " + priChild.getMaxPriority());
// => 子组设 2 -> 2
```
<!-- /doctest -->

**超出合法范围的值被忽略**

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#setMaxPriority-invalid -->
```java
ThreadGroup invalid = new ThreadGroup("invalid-priority");
invalid.setMaxPriority(4);
System.out.println("先设为 4 -> " + invalid.getMaxPriority());
// => 先设为 4 -> 4
invalid.setMaxPriority(Thread.MIN_PRIORITY - 1);
System.out.println("小于 MIN_PRIORITY 时不变 -> " + invalid.getMaxPriority());
// => 小于 MIN_PRIORITY 时不变 -> 4
invalid.setMaxPriority(Thread.MAX_PRIORITY + 1);
System.out.println("大于 MAX_PRIORITY 时不变 -> " + invalid.getMaxPriority());
// => 大于 MAX_PRIORITY 时不变 -> 4
```
<!-- /doctest -->

**修改父组上限会递归作用到所有子组**

<!-- doctest java/lang/ThreadGroup/ThreadGroupBasics.java#setMaxPriority-subgroups -->
```java
ThreadGroup parentGroup = new ThreadGroup("max-parent");
parentGroup.setMaxPriority(8);
ThreadGroup maxChild = new ThreadGroup(parentGroup, "max-child");
ThreadGroup grandGroup = new ThreadGroup(maxChild, "max-grandchild");
System.out.println("三组初始 -> " + parentGroup.getMaxPriority()
        + " / " + maxChild.getMaxPriority() + " / " + grandGroup.getMaxPriority());
// => 三组初始 -> 8 / 8 / 8
parentGroup.setMaxPriority(4);
System.out.println("父组改 4 后递归生效 -> " + parentGroup.getMaxPriority()
        + " / " + maxChild.getMaxPriority() + " / " + grandGroup.getMaxPriority());
// => 父组改 4 后递归生效 -> 4 / 4 / 4
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ThreadGroup#setMaxPriority}}

## 参见

- {{Jref java.lang.ThreadGroup#getMaxPriority}}：查询当前最大优先级
- {{Jref java.lang.Thread#MIN_PRIORITY}} / {{Jref java.lang.Thread#MAX_PRIORITY}}：优先级合法范围
- {{Jref java.lang.ThreadGroup#checkAccess}}：修改前执行的权限检查
- [`ThreadGroup`](../index.md)：这个类型的全部成员
