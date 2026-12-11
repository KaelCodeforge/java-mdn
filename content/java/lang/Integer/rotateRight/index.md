---
title: rotateRight()
compat: java.lang.Integer#rotateRight
---

# rotateRight()

静态位工具：**循环右移**——低位绕回高位。与 [rotateLeft()](../rotateLeft/) 互逆：`rotateRight(rotateLeft(x, d), d) == x`。JDK 1.5 起。

```java
public static int rotateRight(int i, int distance)
```

## 返回值

循环右移后的 `int`，与 `rotateLeft(i, -distance)` 等价。

## 示例

<!-- doctest java/lang/Integer/IntegerBits.java#rotate-right -->
```java
System.out.println("3 循环右移 1 位：" + Integer.toHexString(Integer.rotateRight(3, 1)));
// => 3 循环右移 1 位：80000001
System.out.println("3 普通右移 1 位：" + Integer.toHexString(3 >>> 1));
// => 3 普通右移 1 位：1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#rotateRight}}
