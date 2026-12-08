---
title: String.intern()
compat: java.lang.String#intern
---

# String.intern()

`String` 的 **`intern()`** 方法返回字符串池中与当前内容相等的那个实例：池里已有就返回它，没有就把当前字符串放进去再返回。

## 语法

```java
public native String intern()
```

### 返回值

字符串池中的规范实例。返回值与本字符串**内容**一定相等（`intern().equals(this)` 恒为 `true`），但**引用**不一定相同：池里原本就有一份时，返回的是那一份。

## 描述

字符串池（string pool，HotSpot 里叫 `StringTable`）存放字符串的"规范实例"。两种东西会自动进池：**字面量**（`"hello"`）和**编译期常量表达式**（`"hel" + "lo"` 这种能折叠成常量的拼接）。运行时算出来的字符串（`变量 + "lo"`、`readLine()` 读进来的、`new String("x")` 造出来的）默认**不在**池里。

`intern()` 就是"把这份内容换成池里的那一份"：

- 池里已有内容相同的字符串 → 返回池里那个引用，参数对象本身不进池；
- 池里没有 → 把当前对象放进池并返回它自己。

因此 `intern() == 字面量` 成立，`new String("x").intern() == "x"` 也成立，于是可以用 `==` 比较——这正是 `intern()` 最常见的用途：把大量重复的字符串规范成同一份，既省内存又能用 `==` 快速比较。

代价也要算清楚：

- 每次 `intern()` 都要在池里做一次哈希查找，池里没有还要插入。数量大时会成为瓶颈，桶数可以用 `-XX:StringTableSize` 调整（不同 JDK 版本的默认值不一样）。
- `intern()` 是 `native` 方法，调用有 JNI 开销；普通业务里 `equals` 完全够用。

版本背景：Java 7 起字符串池从永久代搬到了**堆**，Java 8 已经移除永久代（改用 Metaspace），所以池里的对象和其它堆对象一起参与垃圾回收——但某个条目何时被回收属于 JVM 实现细节，不要拿 `intern()` 当内存管理手段。

## 示例

### 字面量、new 与 intern

<!-- doctest java/lang/String/Compare.java#intern-basic -->
```java
String lit1 = "hello";
String lit2 = "hello";
String made = new String("hello");
System.out.println("字面量 == 字面量 -> " + (lit1 == lit2));
// => 字面量 == 字面量 -> true
System.out.println("new String == 字面量 -> " + (made == lit1));
// => new String == 字面量 -> false
System.out.println("made.intern() == 字面量 -> " + (made.intern() == lit1));
// => made.intern() == 字面量 -> true
```
<!-- /doctest -->

### 运行时拼接不进池

<!-- doctest java/lang/String/Compare.java#intern-computed -->
```java
String head = "hel";
String runtime = head + "lo";
String folded = "hel" + "lo";
System.out.println("运行时拼接 == 字面量 -> " + (runtime == "hello"));
// => 运行时拼接 == 字面量 -> false
System.out.println("编译期常量折叠 == 字面量 -> " + (folded == "hello"));
// => 编译期常量折叠 == 字面量 -> true
System.out.println("runtime.intern() == 字面量 -> " + (runtime.intern() == "hello"));
// => runtime.intern() == 字面量 -> true
```
<!-- /doctest -->

### intern 之后用 == 比较

<!-- doctest java/lang/String/Compare.java#intern-identity -->
```java
String x = new String("dup").intern();
String y = new String("dup").intern();
System.out.println("两次 intern 是同一对象 -> " + (x == y));
// => 两次 intern 是同一对象 -> true
System.out.println("x 就是池里的那个 -> " + (x == "dup"));
// => x 就是池里的那个 -> true
System.out.println("new 出来的对象不在池里 -> " + (new String("dup") == "dup"));
// => new 出来的对象不在池里 -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#intern}}

## 参见

- {{Jref java.lang.String#equals}} —— 不用池也能比内容
- {{Jref java.lang.String#String-String}} —— `new String(s)` 一定新建对象、绕开池
- {{Jref java.lang.String#compareTo}} —— 需要大小关系时的比较方式
