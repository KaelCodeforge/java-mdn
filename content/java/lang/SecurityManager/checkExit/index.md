---
title: checkExit()
compat: java.lang.SecurityManager#checkExit
---

# checkExit()

```java
public void checkExit(int status)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkExit(int status)`** 检查调用线程是否有权以指定状态码让虚拟机停止运行；没有权限时抛出 `SecurityException`。`Runtime.exit` 会在当前安全管理器上调用它。状态码 `0` 表示成功，其他值表示各类错误。

## 参数

<dl class="api-list">
<dt><code>status</code></dt>
<dd>退出状态码。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有以该状态码停止虚拟机的权限 | `SecurityException` |

默认实现调用 `checkPermission`，传入 `RuntimePermission("exitVM." + status)`，状态码会拼进权限名。覆写此方法时，应在原本要抛异常的路径上调用 `super.checkExit`。

## 示例

不同状态码产生不同名称的 `exitVM` 权限：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkExit-basic -->
```java
SecurityManager exitSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.lang.RuntimePermission" "exitVM.0")
// => checkPermission 收到 -> ("java.lang.RuntimePermission" "exitVM.1")
    }
};
exitSm.checkExit(0);
exitSm.checkExit(1);
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkExit}}

## 参见

- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- {{Jref java.lang.SecurityManager#checkExec}}：检查创建子进程
- [`SecurityManager`](../index.md)：这个类型的全部成员
