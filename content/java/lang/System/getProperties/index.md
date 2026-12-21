---
title: getProperties()
compat: java.lang.System#getProperties
---

# getProperties()

```java
public static Properties getProperties()
```

## 描述

`System` 的 **`getProperties()`** 获取当前的系统属性。如果存在安全管理器，会先无参调用它的 `checkPropertiesAccess` 方法，这可能抛出 `SecurityException`。

当前供 {{Jref java.lang.System#getProperty-String}} 使用的系统属性集合以 `Properties` 对象返回。如果此前还没有系统属性集合，会先创建并初始化一个。返回的是**当前属性集合对象本身**，不是副本：修改这个 `Properties`（例如调用 `setProperty`）会直接影响后续 `getProperty` 的结果。

这组系统属性始终包含下表中的键：

| 键 | 值的含义 |
|---|---|
| `java.version` | 运行环境版本号 |
| `java.vendor` | 运行环境供应商 |
| `java.vendor.url` | 供应商的 URL |
| `java.home` | 安装目录 |
| `java.vm.specification.version` | 虚拟机规范版本 |
| `java.vm.specification.vendor` | 虚拟机规范供应商 |
| `java.vm.specification.name` | 虚拟机规范名称 |
| `java.vm.version` | 虚拟机实现版本 |
| `java.vm.vendor` | 虚拟机实现供应商 |
| `java.vm.name` | 虚拟机实现名称 |
| `java.specification.version` | 运行环境规范版本 |
| `java.specification.vendor` | 运行环境规范供应商 |
| `java.specification.name` | 运行环境规范名称 |
| `java.class.version` | 类文件格式版本号 |
| `java.class.path` | 类路径 |
| `java.library.path` | 加载本地库时搜索的路径列表 |
| `java.io.tmpdir` | 默认临时文件路径 |
| `java.compiler` | 要使用的 JIT 编译器名称 |
| `java.ext.dirs` | 扩展目录路径（该属性及其机制已废弃） |
| `os.name` | 操作系统名称 |
| `os.arch` | 操作系统架构 |
| `os.version` | 操作系统版本 |
| `file.separator` | 文件分隔符（UNIX 上为 `/`） |
| `path.separator` | 路径分隔符（UNIX 上为 `:`） |
| `line.separator` | 行分隔符（UNIX 上为 `\n`） |
| `user.name` | 用户账户名 |
| `user.home` | 用户主目录 |
| `user.dir` | 用户当前工作目录 |

属性值中若包含多个路径，使用平台的路径分隔符分隔。注意：即使安全管理器不允许调用 `getProperties`，它也可能单独允许 `getProperty` 操作。

## 返回值

返回 `Properties` 对象，即当前系统属性集合本身（不是拷贝）。之后调用 `getProperties` 得到的是同一个对象，对它的修改对所有读取系统属性的代码可见。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且它的 `checkPropertiesAccess` 方法不允许访问系统属性 | `SecurityException` |

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#getProperties-basic -->
```java
Properties first = System.getProperties();
Properties second = System.getProperties();
System.out.println("两次调用返回同一个 Properties 对象 -> " + (first == second));
// => 两次调用返回同一个 Properties 对象 -> true
System.out.println("包含 java.version 属性 -> " + first.containsKey("java.version"));
// => 包含 java.version 属性 -> true
System.out.println("包含 os.name 属性 -> " + first.containsKey("os.name"));
// => 包含 os.name 属性 -> true
first.setProperty("java-mdn.job038.props", "via-getProperties");
System.out.println("修改返回的 Properties 立即生效 -> " + System.getProperty("java-mdn.job038.props"));
// => 修改返回的 Properties 立即生效 -> via-getProperties
System.clearProperty("java-mdn.job038.props");
System.out.println("清理后读取 -> " + first.getProperty("java-mdn.job038.props"));
// => 清理后读取 -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#getProperties}}

## 参见

- {{Jref java.lang.System#getProperty-String}}：按单个键读取属性
- {{Jref java.lang.System#setProperty}}：设置单个属性
- {{Jref java.lang.System#setProperties}}：替换整个系统属性集合
- {{Jref java.lang.System#clearProperty}}：移除单个属性
- [`System`](../index.md)：这个类型的全部成员
