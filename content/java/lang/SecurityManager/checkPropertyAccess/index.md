---
title: checkPropertyAccess()
compat: java.lang.SecurityManager#checkPropertyAccess
---

# checkPropertyAccess()

```java
public void checkPropertyAccess(String key)
```

## 描述

> **已废弃**：`SecurityManager` 已废弃，本成员随之废弃，新代码不应再使用。

`SecurityManager` 的 **`checkPropertyAccess(String key)`** 检查调用线程是否有权读取指定键名的系统属性；没有权限时抛出 `SecurityException`。`System.getProperty` 会用到这项检查。默认实现调用 `checkPermission`，传入 `PropertyPermission(key, "read")`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>系统属性键名；不能为 <code>null</code>，也不能是空字符串。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用线程没有读取该系统属性的权限 | `SecurityException` |
| `key` 为 `null` | `NullPointerException` |
| `key` 为空字符串 | `IllegalArgumentException` |

覆写此方法时，应在原本要抛异常的路径上调用 `super.checkPropertyAccess`。

## 示例

读取单个属性的检查，以及空串和 `null` 键：

<!-- doctest java/lang/SecurityManager/SecurityManagerChecks.java#checkPropertyAccess-basic -->
```java
SecurityManager propSm = new SecurityManager() {
    @Override
    public void checkPermission(Permission permission) {
        System.out.println("checkPermission 收到 -> " + permission);
// => checkPermission 收到 -> ("java.util.PropertyPermission" "java.version" "read")
    }
};
propSm.checkPropertyAccess("java.version");
try {
    propSm.checkPropertyAccess("");
} catch (IllegalArgumentException ex) {
    System.out.println("key 为空串 -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => key 为空串 -> java.lang.IllegalArgumentException - name can't be empty
}
try {
    propSm.checkPropertyAccess(null);
} catch (NullPointerException ex) {
    System.out.println("key 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => key 为 null -> java.lang.NullPointerException - name can't be null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.SecurityManager#checkPropertyAccess}}

## 参见

- {{Jref java.lang.SecurityManager#checkPropertiesAccess}}：检查访问或修改全部系统属性
- {{Jref java.lang.SecurityManager#checkPermission-Permission}}：实际执行权限判定的方法
- [`SecurityManager`](../index.md)：这个类型的全部成员
