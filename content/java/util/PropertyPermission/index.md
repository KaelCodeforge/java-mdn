---
title: PropertyPermission
compat: java.util.PropertyPermission
---

# PropertyPermission

**`PropertyPermission`** 是系统属性权限：控制代码能否读取或写入指定的系统属性，属性名可以用 `*` 通配，动作分为 `read` 与 `write`。

## 描述

`PropertyPermission` 用于表示访问系统属性的权限。权限的**名字**是系统属性的名称（例如 `"java.home"`、`"os.name"` 等），命名的分层规则与属性命名约定一致。

```java
public final class PropertyPermission extends java.security.BasicPermission
```

### 名字与通配符

名字遵循分层的属性命名约定。名字末尾的星号 `*` 可以出现在 `.` 之后，也可以单独出现，表示通配匹配：例如 `"java.*"` 和 `"*"` 表示通配，而 `"*java"` 和 `"a*b"` 不是通配。通配符权限可以覆盖它下面的具体属性：`"java.*"` 蕴含 `"java.home"`，`"*"` 蕴含任意属性名。

### 动作

授予的动作通过构造器以字符串传入，字符串是**一个或多个以逗号分隔的关键字**，可选的关键字只有 `"read"` 和 `"write"`：

| 动作 | 含义 |
|---|---|
| `read` | 读取权限，允许调用 `System.getProperty` |
| `write` | 写入权限，允许调用 `System.setProperty` |

动作字符串在解析时会转换为小写，所以 `"READ,Write"` 与 `"read,write"` 等价；`getActions` 总是按 `read`、`write` 的固定顺序返回规范化字符串，例如同时授予读写时返回 `"read,write"`。

### 授权前的注意事项

在把访问某些系统属性的权限授予代码之前要格外小心。例如，授予访问 `"java.home"` 的权限会让可能怀有恶意的代码获得关于系统环境的敏感信息（Java 安装目录）；授予访问 `"user.name"` 和 `"user.home"` 的权限则会暴露用户环境的信息（用户账号名与主目录）。

### 成员职责

- 构造：{{Jref java.util.PropertyPermission#PropertyPermission}} 解析名字与动作串并校验参数。
- 判断覆盖：{{Jref java.util.PropertyPermission#implies}} 检查本权限是否蕴含另一个权限（名字按通配规则、动作按子集判断）。
- 比较与哈希：{{Jref java.util.PropertyPermission#equals}} 按名字和动作比较；{{Jref java.util.PropertyPermission#hashCode}} 使用属性名的哈希码。
- 动作与集合：{{Jref java.util.PropertyPermission#getActions}} 返回规范化的动作串；{{Jref java.util.PropertyPermission#newPermissionCollection}} 创建专门存放本类权限的集合。

**通配符权限对具体属性的覆盖**

<!-- doctest java/util/PropertyPermission/PropertyPermissionJob083.java#class-overview -->
```java
PropertyPermission read = new PropertyPermission("java.home", "read");
PropertyPermission both = new PropertyPermission("java.*", "read,write");
System.out.println("read 权限: " + read.getName() + " -> " + read.getActions());
// => read 权限: java.home -> read
System.out.println("通配符权限: " + both.getName() + " -> " + both.getActions());
// => 通配符权限: java.* -> read,write
System.out.println("通配符蕴含具体属性: " + both.implies(read));
// => 通配符蕴含具体属性: true
```
<!-- /doctest -->

{{Members java.util.PropertyPermission}}

## 版本兼容性

{{Compat java.util.PropertyPermission}}

{{MemberCompat java.util.PropertyPermission}}

## 参见

- {{Jref java.util.PropertyPermission#implies}}：通配符名字与动作子集的蕴含规则
- {{Jref java.util.PropertyPermission#getActions}}：动作串的规范化顺序
- [`java.util`](../index.md) —— 本包全部类型
