---
title: setSecurityManager()
compat: java.lang.System#setSecurityManager
---

# setSecurityManager()

```java
public static void setSecurityManager(SecurityManager value)
```

## 描述

> **已废弃**：安全管理器机制已废弃，`System.setSecurityManager(...)` 随之废弃，新代码不应再安装安全管理器。

`System` 的 **`setSecurityManager`** 设置系统级安全管理器。传入非 `null` 对象会把它安装为当前安全管理器；传入 `null` 则卸载当前安全管理器。

如果当前已经安装了安全管理器，本方法会先调用现有管理器的 `checkPermission`，以 `RuntimePermission("setSecurityManager")` 检查是否允许替换，不允许就抛 `SecurityException`。如果当前没有安装安全管理器，而传入参数也是 `null`，则什么也不做直接返回。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要安装的安全管理器；传 <code>null</code> 表示卸载当前安全管理器。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 当前已安装安全管理器，且其 `checkPermission` 不允许 `RuntimePermission("setSecurityManager")` 替换 | `SecurityException` |

## 示例

**安装、被拒绝替换与卸载**

<!-- doctest java/lang/System/SystemJob039.java#setSecurityManager-basic -->
```java
System.out.println("初始 SecurityManager -> " + System.getSecurityManager());
// => 初始 SecurityManager -> null
System.setSecurityManager(null);
System.out.println("没有管理器时设 null 后 -> " + System.getSecurityManager());
// => 没有管理器时设 null 后 -> null
final boolean[] deny = {true};
SecurityManager strict = new SecurityManager() {
    @Override
    public void checkPermission(Permission perm) {
        if (deny[0] && "setSecurityManager".equals(perm.getName())) {
            throw new SecurityException("拒绝替换安全管理器");
        }
    }

    @Override
    public void checkPermission(Permission perm, Object context) {
        checkPermission(perm);
    }
};
System.setSecurityManager(strict);
System.out.println("安装后 getSecurityManager() == strict -> " + (System.getSecurityManager() == strict));
// => 安装后 getSecurityManager() == strict -> true
try {
    System.setSecurityManager(null);
} catch (SecurityException e) {
    System.out.println("已有管理器拒绝替换 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => 已有管理器拒绝替换 -> SecurityException: 拒绝替换安全管理器
}
deny[0] = false;
System.setSecurityManager(null);
System.out.println("允许替换后卸载 -> " + System.getSecurityManager());
// => 允许替换后卸载 -> null
```
<!-- /doctest -->

初始没有安装安全管理器；安装自定义管理器后 `getSecurityManager()` 返回同一个对象。该管理器在 `deny[0]` 为 `true` 时拒绝 `setSecurityManager` 权限，所以卸载请求抛出 `SecurityException` 并带着自定义消息；把开关关掉后再次卸载成功，`getSecurityManager()` 又变回 `null`。

## 版本兼容性

{{Compat java.lang.System#setSecurityManager}}

## 参见

- {{Jref java.lang.System#getSecurityManager}}：读取当前安装的安全管理器
- [`System`](../index.md)：这个类型的全部成员
- [`SecurityManager`](../../SecurityManager/index.md)：安全管理器基类
