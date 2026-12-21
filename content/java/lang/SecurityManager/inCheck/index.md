---
title: inCheck
compat: java.lang.SecurityManager#inCheck
---

# inCheck

```java
protected boolean inCheck
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager.inCheck` 是受保护的 `boolean` 字段，表示当前是否正在执行安全检查：正在检查时为 `true`，否则为 `false`。它是留给 `SecurityManager` 子类（尤其是旧式自行编写 `check` 方法的安全管理器）使用的状态标记，由子类负责维护；基类自身不会自动改写它。

## 字段值

类型 `boolean`，默认 `false`。子类可以在进入自己的检查逻辑时把它置为 `true`、检查结束后恢复，其他代码则通过 `getInCheck()` 读取它，判断自己是否正处在某次安全检查之中。

## 示例

**默认 `false`；子类在 `checkPermission` 期间把它置为 `true`，结束后恢复为 `false`**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#inCheck -->
```java
Probe pField = new Probe();
System.out.println("初始 inCheck: " + pField.readInCheck());
// => 初始 inCheck: false
pField.checkWrite("probe.txt");
System.out.println("checkPermission 执行期间 getInCheck(): " + pField.observedInCheck + "，结束后 inCheck: " + pField.readInCheck());
// => checkPermission 执行期间 getInCheck(): true，结束后 inCheck: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#inCheck}}

## 参见

- {{Jref java.lang.SecurityManager#getInCheck}}：返回这个字段当前的值
- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：直接执行权限检查的通用入口
- [`SecurityManager`](../index.md)：这个类型的全部成员
