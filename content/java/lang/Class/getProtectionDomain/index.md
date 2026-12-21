---
title: getProtectionDomain()
compat: java.lang.Class#getProtectionDomain
---

# getProtectionDomain()

```java
public ProtectionDomain getProtectionDomain()
```

## 描述

返回这个类的 `ProtectionDomain`，它描述该类的代码源、权限集合与签名证书等安全上下文。

如果安装了安全管理器，本方法会先调用安全管理器的 `checkPermission`，检查 `RuntimePermission("getProtectionDomain")` 权限，确认允许后再返回 `ProtectionDomain`。

## 返回值

返回该类的 `ProtectionDomain` 对象，可从中读取 `CodeSource`、权限集合与保护域中的主体；系统类同样有保护域，其代码源可能为 `null`。不允许获取时不返回，而是抛出 `SecurityException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且它的 `checkPermission` 不允许获取 `ProtectionDomain` | `SecurityException` |

## 示例

**取得系统类与应用类的保护域**

<!-- doctest java/lang/Class/ClassResourceAccess.java#getProtectionDomain -->
```java
ProtectionDomain boot = String.class.getProtectionDomain();
System.out.println("String 的 ProtectionDomain 非空：" + (boot != null));
// => String 的 ProtectionDomain 非空：true
System.out.println("返回类型：" + boot.getClass().getSimpleName());
// => 返回类型：ProtectionDomain
ProtectionDomain own = ClassResourceAccess.class.getProtectionDomain();
System.out.println("应用类的 ProtectionDomain 非空：" + (own != null) + "，代码源非空：" + (own.getCodeSource() != null));
// => 应用类的 ProtectionDomain 非空：true，代码源非空：true
```
<!-- /doctest -->

`String` 与自定义类都能拿到非空的 `ProtectionDomain`；应用类的保护域还带有代码源，可以用 `getCodeSource()` 进一步查看它从哪里加载。

## 版本兼容性

{{Compat java.lang.Class#getProtectionDomain}}

## 参见

- {{Jref java.lang.Class#getClassLoader}} —— 加载这个类的类加载器
- {{Jref java.lang.Class#getSigners}} —— 类的签名者信息
- {{Jref java.lang.Class#getResource}} —— 查找与类关联的资源
- [`Class`](../index.md) —— 这个类型的全部成员
