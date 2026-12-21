---
title: checkDelete()
compat: java.lang.SecurityManager#checkDelete
---

# checkDelete()

```java
public void checkDelete(String file)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkDelete(String file)`** 检查调用线程是否有权删除指定文件；没有权限时抛出 `SecurityException`。`File.delete` 会在当前安全管理器上调用它。默认实现调用 `checkPermission`，传入 `FilePermission(file, "delete")`。

## 参数

<dl class="api-list">
<dt><code>file</code></dt>
<dd>与系统相关的文件名；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有删除该文件的权限 | `SecurityException` |
| `file` 为 `null` | `NullPointerException` |

覆写此方法时，应在原本要抛异常的路径上调用 `super.checkDelete`。

## 示例

默认实现转交的删除权限，以及 `null` 文件名：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkDelete-basic -->
```java
SecurityManager deleteSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.io.FilePermission" "a.txt" "delete")
    }
};
deleteSm.checkDelete("a.txt");
try {
    deleteSm.checkDelete(null);
} catch (NullPointerException ex) {
    System.out.println("file 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => file 为 null -> java.lang.NullPointerException - name can't be null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkDelete}}

## 参见

- {{Jref java.lang.SecurityManager#checkRead-String}}：检查文件读取
- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- {{Jref java.lang.SecurityManager#checkExec}}：检查执行外部命令
- [`SecurityManager`](../index.md)：这个类型的全部成员
