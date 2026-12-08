---
title: String.toCharArray()
compat: java.lang.String#toCharArray
---

# String.toCharArray()

`String` 的 **`toCharArray()`** 方法把整个字符串复制成一个新的 `char` 数组，复制出来的数组可以随意修改，不影响原字符串。

## 语法

```java
public char[] toCharArray()
```

### 返回值

新的字符数组，长度等于 `length()`，内容是整串的 UTF-16 代码单元。空串返回长度 0 的数组，方法无参数、不抛异常。

## 描述

`toCharArray()` 每次调用都**新建并拷贝**一个数组：

```java
"ab".toCharArray() == "ab".toCharArray()   // false
```

所以"改字符串"的正确姿势是先转数组、改完再用 `new String(arr)` 换回来；直接改数组和原字符串没有任何关系。这也是 `String` 不可变的边界——数组是可变的，字符串不是。

几个容易混淆的点：

- **单位是 UTF-16 代码单元**，不是 code point。`"a😄b"` 的 `length()` 是 4，数组长度也是 4，其中 emoji 自己占两个元素；要按 code point 遍历用 {{Jref java.lang.String#codePoints}}。
- **总是整串**。只要一段的话用 {{Jref java.lang.String#getChars}}（可以复用缓冲区），或者 `substring` 后再转。
- **总是一次分配 + 一次拷贝**。在很热的循环里对同一大字符串反复 `toCharArray()` 会产生大量短命数组；能复用一块 `char[]` 就用 `getChars`。
- 与 `new String(char[])` 互为逆操作，各自都是一次拷贝。

## 示例

### 复制出来的数组可以随便改

<!-- doctest java/lang/String/StaticFactory.java#toCharArray-basic -->
```java
String s5 = "中文";
char[] arr = s5.toCharArray();
System.out.println("toCharArray  -> " + Arrays.toString(arr) + "，长度 " + arr.length);
// => toCharArray  -> [中, 文]，长度 2
arr[0] = 'X';
System.out.println("改数组后 s   -> " + s5);
// => 改数组后 s   -> 中文
System.out.println("改数组后 arr -> " + Arrays.toString(arr));
// => 改数组后 arr -> [X, 文]
```
<!-- /doctest -->

### 每次都是新数组，与 getChars 结果一致

<!-- doctest java/lang/String/StaticFactory.java#toCharArray-copy -->
```java
String s6 = "ab";
System.out.println("两次调用同一数组 -> " + (s6.toCharArray() == s6.toCharArray()));
// => 两次调用同一数组 -> false
System.out.println("空串长度         -> " + "".toCharArray().length);
// => 空串长度         -> 0
char[] viaGetChars = new char[s6.length()];
s6.getChars(0, s6.length(), viaGetChars, 0);
System.out.println("与 getChars 等值 -> " + Arrays.equals(viaGetChars, s6.toCharArray()));
// => 与 getChars 等值 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#toCharArray}}

## 参见

- {{Jref java.lang.String#getChars}} —— 复制指定区间到已有数组
- {{Jref java.lang.String#String-char}} —— 反方向：用字符数组构造字符串
- {{Jref java.lang.String#codePoints}} —— 按 code point 而不是代码单元遍历
