---
title: ListResourceBundle
compat: java.util.ListResourceBundle
---

# ListResourceBundle

**`ListResourceBundle`** 是 `ResourceBundle` 的抽象子类，用一张键值对列表管理某个区域的资源：子类重写 `getContents()`，返回一个二维 `Object` 数组，每个元素是一对「键、值」。

## 描述

`ListResourceBundle` 是一般资源包机制的现成实现，资源包的整体概念见 [`ResourceBundle`](../ResourceBundle/index.md)。

子类**必须**重写 {{Jref java.util.ListResourceBundle#getContents}}，返回一个数组，数组的每一项是由两个对象组成的数对：

- 第一个元素是**键**，必须是 `String`；
- 第二个元素是该键关联的**值**，可以是任意对象，不限于字符串。

示例中的键形如 `s1`、`s2` 等；键的形式完全由你决定，只要与程序里取值时使用的键一致即可。键**区分大小写**。

下面的示例展示基础名为 `MyResources` 的一个资源包族里的两个成员：`MyResources` 是族的默认成员，`MyResources_fr` 是法语成员（用 `.properties` 文件实现的对应示例见 [`PropertyResourceBundle`](../PropertyResourceBundle/index.md)）：

```java
public class MyResources extends ListResourceBundle {
    protected Object[][] getContents() {
        return new Object[][] {
            // LOCALIZE THIS
            {"s1", "The disk \"{1}\" contains {0}."},  // MessageFormat pattern
            {"s2", "1"},                               // location of {0} in pattern
            {"s3", "My Disk"},                         // sample disk name
            {"s4", "no files"},                        // first ChoiceFormat choice
            {"s5", "one file"},                        // second ChoiceFormat choice
            {"s6", "{0,number} files"},                // third ChoiceFormat choice
            {"s7", "3 Mar 96"},                        // sample date
            {"s8", new Dimension(1, 5)}                // real object, not just string
            // END OF MATERIAL TO LOCALIZE
        };
    }
}

public class MyResources_fr extends ListResourceBundle {
    protected Object[][] getContents() {
        return new Object[][] {
            // LOCALIZE THIS
            {"s1", "Le disque \"{1}\" {0}."},          // MessageFormat pattern
            {"s2", "1"},                               // location of {0} in pattern
            {"s3", "Mon disque"},                      // sample disk name
            {"s4", "ne contient pas de fichiers"},     // first ChoiceFormat choice
            {"s5", "contient un fichier"},             // second ChoiceFormat choice
            {"s6", "contient {0,number} fichiers"},    // third ChoiceFormat choice
            {"s7", "3 mars 1996"},                     // sample date
            {"s8", new Dimension(1, 3)}                // real object, not just string
            // END OF MATERIAL TO LOCALIZE
        };
    }
}
```

如果 `ListResourceBundle` 子类的实例会被多个线程同时使用，其实现必须保证线程安全；本类中方法的默认实现是线程安全的。

## 示例

<!-- doctest java/util/ListResourceBundle/ListResourceBundleBasics.java#class-demo -->
```java
Messages demo = new Messages();
System.out.println("greeting -> " + demo.getString("greeting"));
// => greeting -> Hello
System.out.println("answer -> " + demo.getObject("answer"));
// => answer -> 42
System.out.println("ok -> " + demo.getString("ok"));
// => ok -> OK
```
<!-- /doctest -->

继承 `ListResourceBundle` 后只需要写 `getContents()`，取值时用 `ResourceBundle` 的 `getString` / `getObject` 等方法即可，父链查找与缓存都由父类统一处理。

## 成员一览

{{Members java.util.ListResourceBundle}}

## 版本兼容性

{{Compat java.util.ListResourceBundle}}

{{MemberCompat java.util.ListResourceBundle}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`ResourceBundle`](../ResourceBundle/index.md) —— 资源包的抽象基类与加载机制
- [`PropertyResourceBundle`](../PropertyResourceBundle/index.md) —— 用 `.properties` 文件定义的资源包
- [`Locale`](../Locale/index.md) —— 表示区域
