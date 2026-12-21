---
title: checkLink()
compat: java.lang.SecurityManager#checkLink
---

# checkLink()

```java
public void checkLink(String libraryName)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkLink(String libraryName)`** 检查调用线程是否有权动态链接由字符串参数指明的库代码；没有权限时抛出 `SecurityException`。参数既可以是库的简名，也可以是完整文件名。`Runtime.load` 与 `Runtime.loadLibrary` 会在当前安全管理器上调用它。默认实现调用 `checkPermission`，传入 `RuntimePermission("loadLibrary." + libraryName)`。

## 参数

<dl class="api-list">
<dt><code>libraryName</code></dt>
<dd>要加载的库名；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有动态链接该库的权限 | `SecurityException` |
| `libraryName` 为 `null` | `NullPointerException` |

覆写此方法时，应在原本要抛异常的路径上调用 `super.checkLink`。

## 示例

默认实现转交的 `loadLibrary` 权限，以及 `null` 库名：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkLink-basic -->
```java
SecurityManager linkSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.lang.RuntimePermission" "loadLibrary.foo")
    }
};
linkSm.checkLink("foo");
try {
    linkSm.checkLink(null);
} catch (NullPointerException ex) {
    System.out.println("lib 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => lib 为 null -> java.lang.NullPointerException - library can't be null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkLink}}

## 参见

- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- {{Jref java.lang.SecurityManager#checkCreateClassLoader}}：检查创建类加载器
- {{Jref java.lang.SecurityManager#checkExec}}：检查创建子进程
- [`SecurityManager`](../index.md)：这个类型的全部成员
