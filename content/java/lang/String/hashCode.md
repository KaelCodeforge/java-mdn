---
title: String.hashCode()
compat: java.lang.String#hashCode
---

# String.hashCode()

`String` 的 **`hashCode()`** 方法按固定公式把字符串内容折算成一个 `int` 哈希值，供 `HashMap`、`HashSet` 这类哈希容器使用。

## 语法

```java
public int hashCode()
```

### 返回值

内容对应的哈希值，类型 `int`（可能为负）。空串返回 `0`；方法不抛异常。

## 描述

`String` 覆写了 `Object.hashCode()`，并且把算法写进了规范，公式是：

```
h = s[0] * 31^(n-1) + s[1] * 31^(n-2) + ... + s[n-1]
```

等价于从左到右的霍纳（Horner）写法，实际实现就是这么一次遍历：`h = 31 * h + s.charAt(i)`，`int` 溢出时按补码回绕。

**为什么是 31**：31 是奇素数。乘以偶数在模 2³² 下会丢高位，所以选奇数；31 又满足 `31 * h == (h << 5) - h`，早期 JVM 上只要一条移位加一条减法，比通用乘法便宜。经验上 31 在小写英文单词上的碰撞率也很低，是 `Effective Java` 里推荐的值。

几个必须知道的点：

- **和 `equals` 的契约**：`equals` 为 `true` 的两个字符串，`hashCode()` 必须相同；反过来不成立——`"Aa"` 和 `"BB"` 的哈希都是 2112，但内容不同，这叫哈希碰撞，容器会再比一次 `equals`。
- **哈希值稳定**：公式是规范的一部分，同内容的字符串在任何 JDK、任何进程里哈希都一样（`Object.hashCode()` 才依赖对象地址）。所以可以把它写进测试断言，但不能当加密散列或唯一 ID 用。
- **空串是 0**，这一点让"空串"和"null"在哈希容器里表现不同（`null` 的哈希也是 0，但两者不 `equals`）。

## 示例

### 真实哈希值，以及公式手算

<!-- doctest java/lang/String/CharAccess.java#hash-basic -->
```java
System.out.println("\"\".hashCode()      -> " + "".hashCode());
// => "".hashCode()      -> 0
System.out.println("\"a\".hashCode()     -> " + "a".hashCode());
// => "a".hashCode()     -> 97
System.out.println("\"abc\".hashCode()   -> " + "abc".hashCode());
// => "abc".hashCode()   -> 96354
System.out.println("\"hello\".hashCode() -> " + "hello".hashCode());
// => "hello".hashCode() -> 99162322
int manual = ('a' * 31 + 'b') * 31 + 'c';
System.out.println("按公式手算 \"abc\"  -> " + manual);
// => 按公式手算 "abc"  -> 96354
```
<!-- /doctest -->

### equals 相同则 hashCode 必然相同

<!-- doctest java/lang/String/CharAccess.java#hash-contract -->
```java
String a = "hello";
String b = "hel" + "lo";
String c = "Hello";
System.out.println("a.equals(b)  -> " + a.equals(b));
// => a.equals(b)  -> true
System.out.println("a.hashCode() -> " + a.hashCode());
// => a.hashCode() -> 99162322
System.out.println("b.hashCode() -> " + b.hashCode());
// => b.hashCode() -> 99162322
System.out.println("c.hashCode() -> " + c.hashCode() + "（大小写不同，哈希也不同）");
// => c.hashCode() -> 69609650（大小写不同，哈希也不同）
```
<!-- /doctest -->

### 31 的来历与哈希碰撞

<!-- doctest java/lang/String/CharAccess.java#hash-31 -->
```java
System.out.println("\"Aa\".hashCode()   -> " + "Aa".hashCode());
// => "Aa".hashCode()   -> 2112
System.out.println("\"BB\".hashCode()   -> " + "BB".hashCode());
// => "BB".hashCode()   -> 2112
System.out.println("内容不同、哈希相同 -> " + "Aa".equals("BB") + " / " + ("Aa".hashCode() == "BB".hashCode()));
// => 内容不同、哈希相同 -> false / true
int times32 = "Aa".hashCode() << 5;
System.out.println("h << 5 再减 h     -> " + (times32 - "Aa".hashCode()) + "（即 h * 31）");
// => h << 5 再减 h     -> 65472（即 h * 31）
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#hashCode}}

## 参见

- {{Jref java.lang.String#equals}} —— 与 `hashCode` 配套的契约
- {{Jref java.lang.String#compareTo}} —— 排序用的字典序比较
- {{Jref java.lang.String#equalsIgnoreCase}} —— 忽略大小写的比较，注意它和哈希不等价
