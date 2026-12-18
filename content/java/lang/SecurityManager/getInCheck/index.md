---
title: getInCheck()
compat: java.lang.SecurityManager#getInCheck
---

# getInCheck()

```java
public boolean getInCheck()
```

## 描述

> **已废弃并已删除**：`SecurityManager` 已废弃，本成员随之废弃，且已在后续 JDK 中删除；此处仅保留供对照旧代码。

`SecurityManager.getInCheck` 返回 `inCheck` 字段的当前值，用来测试此刻是否有一个安全检查正在进行。它是早期安全模型留下的查询方法，值完全来自子类自行维护的 `inCheck` 字段。

基类只提供字段和这个读取方法，不会自动把 `inCheck` 置为 `true`；需要这个标记的 `SecurityManager` 子类要在进入自己的检查逻辑时设置字段、结束后恢复。新建的 `SecurityManager` 实例该值为 `false`。

## 返回值

返回 `boolean`：`inCheck` 字段的值。安全检查进行中应为 `true`，否则为 `false`；默认实现直接返回字段值。

## 示例

**默认值为 `false`；子类把 `inCheck` 置为 `true` 后读取到 `true`**

<!-- doctest java/lang/SecurityManager/SecurityManagerJob030.java#getInCheck -->
```java
Probe fresh = new Probe();
System.out.println("新建 Probe getInCheck(): " + fresh.getInCheck());
// => 新建 Probe getInCheck(): false
fresh.setInCheck(true);
System.out.println("inCheck 置为 true 后 getInCheck(): " + fresh.getInCheck());
// => inCheck 置为 true 后 getInCheck(): true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#getInCheck}}

## 参见

- {{Jref java.lang.SecurityManager#inCheck}}：这个查询方法对应的受保护字段
- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：直接执行权限检查的通用入口
- [`SecurityManager`](../index.md)：这个类型的全部成员
