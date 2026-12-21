---
title: checkPackageDefinition()
compat: java.lang.SecurityManager#checkPackageDefinition
---

# checkPackageDefinition()

```java
public void checkPackageDefinition(String packageName)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkPackageDefinition(String packageName)`** 检查调用线程是否有权在指定包中定义类；没有权限时抛出 `SecurityException`。某些类加载器的 `loadClass` 方法会调用它。

## 参数

<dl class="api-list">
<dt><code>packageName</code></dt>
<dd>包名；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有在该受限包中定义类的权限 | `SecurityException` |
| `packageName` 为 `null` | `NullPointerException` |

默认实现先从 `java.security.Security.getProperty("package.definition")` 读取逗号分隔的受限包列表，检查 `packageName` 是否以其中某一项开头或相等；若是，则调用 `checkPermission`，传入 `RuntimePermission("defineClassInPackage." + packageName)`。不在受限列表里的包直接放行。

覆写时应在覆写方法的第一行调用 `super.checkPackageDefinition`。

## 示例

受限包与非受限包，以及 `null` 包名：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkPackageDefinition-basic -->
```java
SecurityManager defSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => com.example 不在受限包列表里，未请求权限
    }
};
defSm.checkPackageDefinition("com.example");
System.out.println("com.example 不在受限包列表里，未请求权限");
// => checkPermission 收到 -> ("java.lang.RuntimePermission" "defineClassInPackage.sun.misc")
defSm.checkPackageDefinition("sun.misc");
try {
    defSm.checkPackageDefinition(null);
} catch (NullPointerException ex) {
    System.out.println("pkg 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => pkg 为 null -> java.lang.NullPointerException - package name can't be null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkPackageDefinition}}

## 参见

- {{Jref java.lang.SecurityManager#checkPackageAccess}}：检查访问指定包
- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- {{Jref java.lang.SecurityManager#checkCreateClassLoader}}：检查创建类加载器
- [`SecurityManager`](../index.md)：这个类型的全部成员
