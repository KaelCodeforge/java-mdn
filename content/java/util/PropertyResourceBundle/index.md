---
title: PropertyResourceBundle
compat: java.util.PropertyResourceBundle
---

# PropertyResourceBundle

**`PropertyResourceBundle`** 是 `ResourceBundle` 的具体子类，用一份 `.properties` 属性文件里的静态字符串集合来管理某个区域的资源。

## 描述

资源包的整体概念与加载机制见 [`ResourceBundle`](../ResourceBundle/index.md)。与其他类型的资源包不同，使用 `PropertyResourceBundle` 时**不需要继承它**：直接提供包含资源数据的 `.properties` 文件即可，`ResourceBundle.getBundle` 会自动寻找合适的属性文件并创建一个引用它的 `PropertyResourceBundle` 实例（完整的查找与实例化策略见 `ResourceBundle.getBundle`）。

### 属性文件示例

下面是一个基础名为 `MyResources` 的资源包族中的德语成员 `MyResources_de`，对应文件 `MyResources_de.properties` 的内容（官方文档里的一个相关示例还展示了如何向这个资源族添加以 `ListResourceBundle` 子类实现的资源包）：

```properties
# MessageFormat 模式
s1=Die Platte \"{1}\" enthält {0}.

# 模式中 {0} 的位置
s2=1

# 磁盘名称示例
s3=Meine Platte

# ChoiceFormat 选项
s4=keine Dateien
s5=eine Datei
s6={0,number} Dateien

# 日期示例
s7=3. März 1996
```

键名（示例里的 `s1` 等）完全由你决定，只要与程序里取值时使用的一致即可。键**区分大小写**。属性文件里用 `#` 开头的是注释，等号左边是键、右边是值。

### 编码与构造方式

`PropertyResourceBundle` 既可以由 `InputStream` 构造，也可以由 `Reader` 构造，两者都表示一份属性文件：

- 从 `InputStream` 构造时，要求输入流按 **ISO-8859-1** 编码；无法用 ISO-8859-1 表示的字符必须按《Java 语言规范》第 3.3 节写成 Unicode 转义（`\uXXXX`）；
- 从 `Reader` 构造时没有这个编码限制，由调用方选择 `Reader` 的字符集。

属性文件加载后以键值对形式保存，值都是字符串；用 {{Jref java.util.PropertyResourceBundle#getKeys}} 可以枚举本包及父包的键，{{Jref java.util.PropertyResourceBundle#handleGetObject}} 按本包取值，受保护的 {{Jref java.util.PropertyResourceBundle#handleKeySet}} 只返回本包自己的键。

### 线程安全

如果 `PropertyResourceBundle` 子类（或实例）会被多个线程同时使用，其实现必须保证线程安全；本类中非抽象方法的默认实现是线程安全的。

## 示例

<!-- doctest java/util/PropertyResourceBundle/PropertyResourceBundleBasics.java#class-demo -->
```java
PropertyResourceBundle bundle = new PropertyResourceBundle(new StringReader("greeting=Hello\nuser=world\n"));
System.out.println("greeting -> " + bundle.getString("greeting"));
// => greeting -> Hello
System.out.println("user -> " + bundle.getString("user"));
// => user -> world
System.out.println("getObject 的值类型 -> " + bundle.getObject("greeting").getClass().getSimpleName());
// => getObject 的值类型 -> String
System.out.println("不存在的键 -> " + bundle.handleGetObject("missing"));
// => 不存在的键 -> null
```
<!-- /doctest -->

直接从一段属性文本构造资源包，再用 `getString` / `getObject` 按键取值；取不到时 `handleGetObject` 返回 `null`，值都是 `String`。

## 成员一览

{{Members java.util.PropertyResourceBundle}}

## 版本兼容性

{{Compat java.util.PropertyResourceBundle}}

{{MemberCompat java.util.PropertyResourceBundle}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`ResourceBundle`](../ResourceBundle/index.md) —— 资源包的抽象基类与加载机制
- [`ListResourceBundle`](../ListResourceBundle/index.md) —— 用键值对数组定义资源的另一种资源包
- [`Properties`](../Properties/index.md) —— 属性文件的解析实现与 `load` 方法
