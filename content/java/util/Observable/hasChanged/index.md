---
title: hasChanged()
compat: java.util.Observable#hasChanged
---

# hasChanged()

```java
public boolean hasChanged()
```

## 描述

> **已废弃**：`Observable` 与 `Observer` 已废弃，本成员随之废弃，新代码不应再使用。

`Observable` 的 `hasChanged` 测试本对象当前是否处于「已变更」状态。

判断规则是：只有当最近一次 `setChanged()` 调用比最近一次 `clearChanged()` 调用更晚时返回 `true`；否则返回 `false`。`notifyObservers` 在发出通知后会调用 `clearChanged()`，所以一次成功通知之后 `hasChanged()` 会回到 `false`。

## 返回值

返回 `boolean`：若最近一次调用的是 `setChanged`（比 `clearChanged` 更晚），返回 `true`；否则返回 `false`。新创建的对象返回 `false`。

## 示例

**初始、置位、通知后自动清除与手动清除**

<!-- doctest java/util/Observable/ObservableOps.java#has-changed -->
```java
Counter changedCounter = new Counter();
System.out.println("初始: " + changedCounter.hasChanged());
// => 初始: false
changedCounter.markChanged();
System.out.println("setChanged 后: " + changedCounter.hasChanged());
// => setChanged 后: true
changedCounter.notifyObservers();
System.out.println("notifyObservers 后（自动清标记）: " + changedCounter.hasChanged());
// => notifyObservers 后（自动清标记）: false
changedCounter.markChanged();
changedCounter.clearChangedDirectly();
System.out.println("clearChanged 后: " + changedCounter.hasChanged());
// => clearChanged 后: false
```
<!-- /doctest -->

`notifyObservers()` 执行后标记被自动清掉，`hasChanged()` 重新变为 `false`；再次置位后调用 `clearChanged()` 也会得到同样的结果。

## 版本兼容性

{{Compat java.util.Observable#hasChanged}}

## 参见

- {{Jref java.util.Observable#setChanged}}：把标记置为已变更
- {{Jref java.util.Observable#clearChanged}}：把标记清为未变更
- {{Jref java.util.Observable#notifyObservers}}：根据该标记决定是否发出通知
- [`Observable`](../index.md)：这个类型的全部成员
