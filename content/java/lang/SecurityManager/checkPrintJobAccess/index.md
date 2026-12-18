---
title: checkPrintJobAccess()
compat: java.lang.SecurityManager#checkPrintJobAccess
---

# checkPrintJobAccess()

```java
public void checkPrintJobAccess()
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkPrintJobAccess()`** 检查调用线程是否有权发起打印任务请求；没有权限时抛出 `SecurityException`。默认实现调用 `checkPermission`，传入 `RuntimePermission("queuePrintJob")`。

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有发起打印任务的权限 | `SecurityException` |

覆写此方法时，应在原本要抛异常的路径上调用 `super.checkPrintJobAccess`。

## 示例

默认实现转交的 `queuePrintJob` 权限：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkPrintJobAccess-basic -->
```java
SecurityManager printSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.lang.RuntimePermission" "queuePrintJob")
    }
};
printSm.checkPrintJobAccess();
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkPrintJobAccess}}

## 参见

- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- {{Jref java.lang.SecurityManager#checkAwtEventQueueAccess}}：另一项与图形界面相关的检查
- [`SecurityManager`](../index.md)：这个类型的全部成员
