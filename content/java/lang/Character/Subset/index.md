---
title: Subset
compat: java.lang.Character#Subset
---

# Subset

`Character` 里声明的嵌套类 **`Subset`** 表示 Unicode 字符集的某个特定子集。

## 语法

```java
public static class Subset
```

## 描述

`Subset` 的每个实例代表 Unicode 字符集的一个子集。`Character` 类里定义的唯一子集族是 {{Jref java.lang.Character#UnicodeBlock}}（Unicode 字符块）；Java API 的其他部分也可以按自己的需要定义别的子集。

它的对外约定由三个 `final` 方法固定下来：

| 成员 | 行为 |
|---|---|
| `protected Subset(String name)` | 只供子类调用的构造器，`name` 是子集的名称；`name` 为 `null` 时抛 `NullPointerException` |
| `equals(Object obj)` | 按对象身份比较（`this == obj`）：只有同一个实例才相等 |
| `hashCode()` | 沿用 `Object.hashCode()`，同样按对象身份计算 |
| `toString()` | 返回构造时传入的 `name` 字符串 |

`equals`、`hashCode`、`toString` 都声明为 `final`，子类无法改写，从而保证所有子类的相等性判断与哈希行为始终一致。

由于构造器是 `protected`，用户代码不能直接 `new Subset(...)`，通常把 `Subset` 当作父类型来持有子集常量，例如用 `Character.Subset` 变量引用 `Character.UnicodeBlock.BASIC_LATIN`，也可以用 `instanceof Character.Subset` 判断一个对象是否来自某个子集族。

## 示例

**把 UnicodeBlock 常量当作 Subset 使用**

<!-- doctest java/lang/Character/CharacterSubsetBasics.java#subset-basic -->
```java
Character.Subset latin = Character.UnicodeBlock.BASIC_LATIN;
System.out.println("latin.toString() -> " + latin);
// => latin.toString() -> BASIC_LATIN
System.out.println("latin.equals(BASIC_LATIN) -> "
        + latin.equals(Character.UnicodeBlock.BASIC_LATIN));
// => latin.equals(BASIC_LATIN) -> true
System.out.println("latin.equals(GREEK) -> " + latin.equals(Character.UnicodeBlock.GREEK));
// => latin.equals(GREEK) -> false
System.out.println("latin.hashCode() == BASIC_LATIN.hashCode() -> "
        + (latin.hashCode() == Character.UnicodeBlock.BASIC_LATIN.hashCode()));
// => latin.hashCode() == BASIC_LATIN.hashCode() -> true
```
<!-- /doctest -->

**子类 UnicodeBlock 的典型用法**

<!-- doctest java/lang/Character/CharacterSubsetBasics.java#subset-unicode-block -->
```java
System.out.println("UnicodeBlock.of('A') -> " + Character.UnicodeBlock.of('A'));
// => UnicodeBlock.of('A') -> BASIC_LATIN
System.out.println("UnicodeBlock.of('中') -> " + Character.UnicodeBlock.of('中'));
// => UnicodeBlock.of('中') -> CJK_UNIFIED_IDEOGRAPHS
System.out.println("BASIC_LATIN instanceof Subset -> "
        + (Character.UnicodeBlock.BASIC_LATIN instanceof Character.Subset));
// => BASIC_LATIN instanceof Subset -> true
System.out.println("Subset.class.getName() -> " + Character.Subset.class.getName());
// => Subset.class.getName() -> java.lang.Character$Subset
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Character#Subset}}

## 参见

- {{Jref java.lang.Character#UnicodeBlock}}：`Character` 里唯一的子集族，`Subset` 的子类
- {{Jref java.lang.Character#UnicodeScript}}：按 Unicode 脚本划分字符的嵌套类型
- [`Character`](../index.md)：这个类型的全部成员
