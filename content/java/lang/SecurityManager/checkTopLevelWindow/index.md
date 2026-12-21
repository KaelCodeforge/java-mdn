---
title: checkTopLevelWindow()
compat: java.lang.SecurityManager#checkTopLevelWindow
---

# checkTopLevelWindow()

```java
public boolean checkTopLevelWindow(Object window)
```

## 描述

> **已废弃并已删除**：`SecurityManager` 已废弃，本成员随之废弃，且已在后续 JDK 中删除；此处仅保留供对照旧代码。

`SecurityManager.checkTopLevelWindow` 判断调用线程是否受信任弹出一个新的顶层窗口。返回 `false` 时，调用方仍然可以显示窗口，但应当附带某种可见的警告；返回 `true` 时可以不加特殊限制地显示。它和大多数 `check` 方法不同：拒绝访问时**不向外抛异常**，而是用布尔值表达“是否受信任”。

默认实现调用 `checkPermission(new AWTPermission("showWindowWithoutWarningBanner"))`：没有抛出 `SecurityException` 就返回 `true`，否则返回 `false`。在不包含 `java.awt` 的精简 Profile 中改为检查 `java.security.AllPermission`。子类如果重写这个方法，应在原本要返回 `false` 的位置调用 `super.checkTopLevelWindow`，并返回它的结果。

## 参数

<dl class="api-list">
<dt><code>window</code></dt>
<dd>正在创建的新顶层窗口对象。默认实现只检查它是否为 <code>null</code>，随后拿它作为检查 <code>showWindowWithoutWarningBanner</code> 权限的上下文；具体用法见 <code>java.awt.Window</code> 的相关说明。</dd>
</dl>

## 返回值

返回 `boolean`：调用线程受信任、可以不加警告横幅显示顶层窗口时返回 `true`；不被信任时返回 `false`。拒绝访问只表现为返回 `false`，不会抛出 `SecurityException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `window` 为 `null` | `NullPointerException`，消息为 `window can't be null` |

## 示例

**受信任：返回 `true`，并观察到被检查的权限**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#checkTopLevelWindow-trusted -->
```java
Probe pWindow = new Probe();
Object window = new Object();
System.out.println("放行时返回: " + pWindow.checkTopLevelWindow(window) + "，检查的权限: " + pWindow.lastPermission);
// => 放行时返回: true，检查的权限: AWTPermission(showWindowWithoutWarningBanner)
```
<!-- /doctest -->

**不受信任：`checkPermission` 抛出异常后被内部捕获，方法返回 `false`，异常不会传播出来**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#checkTopLevelWindow-untrusted -->
```java
Probe denyWindow = new Probe();
denyWindow.denyTopLevelWindow = true;
Object windowArg = new Object();
System.out.println("拒绝时返回: " + denyWindow.checkTopLevelWindow(windowArg) + "，不向外抛异常");
// => 拒绝时返回: false，不向外抛异常
```
<!-- /doctest -->

**参数为 `null`：直接抛出 `NullPointerException`**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#checkTopLevelWindow-null -->
```java
try {
    new Probe().checkTopLevelWindow(null);
} catch (NullPointerException e) {
    System.out.println("window 为 null: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => window 为 null: NullPointerException，消息: window can't be null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkTopLevelWindow}}

## 参见

- {{Jref java.lang.SecurityManager#checkSystemClipboardAccess}}：同样是依赖 AWT 权限的检查方法
- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：直接执行权限检查的通用入口
- {{Jref java.lang.SecurityManager#checkAwtEventQueueAccess}}：检查是否可访问 AWT 事件队列
- [`SecurityManager`](../index.md)：这个类型的全部成员
