---
title: checkExec()
compat: java.lang.SecurityManager#checkExec
---

# checkExec()

```java
public void checkExec(String command)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkExec(String command)`** 检查调用线程是否有权创建子进程；没有权限时抛出 `SecurityException`。`Runtime` 的各个 `exec` 方法会在当前安全管理器上调用它。

## 参数

<dl class="api-list">
<dt><code>command</code></dt>
<dd>要执行的系统命令；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有创建子进程的权限 | `SecurityException` |
| `command` 为 `null` | `NullPointerException` |

默认实现按命令路径是否绝对分两种检查：`command` 是绝对路径时调用 `checkPermission` 传入 `FilePermission(command, "execute")`；否则传入 `FilePermission("<<ALL FILES>>", "execute")`。执行相对命令名因此需要全部文件的执行权限。覆写此方法时，应在原本要抛异常的路径上调用 `super.checkExec`。

## 示例

绝对路径与相对命令名转交的不同权限：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkExec-basic -->
```java
SecurityManager execSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.io.FilePermission" "/bin/ls" "execute")
    }
};
execSm.checkExec("/bin/ls");
execSm.checkExec("ls");
try {
    execSm.checkExec(null);
} catch (NullPointerException ex) {
    System.out.println("cmd 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => checkPermission 收到 -> ("java.io.FilePermission" "<<ALL FILES>>" "execute")
// => cmd 为 null -> java.lang.NullPointerException - null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkExec}}

## 参见

- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- {{Jref java.lang.SecurityManager#checkExit}}：检查退出虚拟机
- {{Jref java.lang.SecurityManager#checkLink}}：检查动态链接本地库
- [`SecurityManager`](../index.md)：这个类型的全部成员
