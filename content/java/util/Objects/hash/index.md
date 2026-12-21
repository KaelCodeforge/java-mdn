---
title: hash()
compat: java.util.Objects#hash
---

# hash()

```java
public static int hash(Object[] values)
```

## 描述

`Objects` 的 **`hash`** 把一组值合成一个哈希值，专门用来写 `hashCode()`。

它等价于 `Arrays.hashCode(new Object[]{...})`：从 1 开始，每个值依次 `result = 31 * result + Objects.hashCode(v)`。参数是可变参数，所以 `Objects.hash(a, b, c)` 传几个都行。

同样的输入一定得到同样的结果——「内容相等的对象，哈希必须相同」是哈希容器的前提，这个方法照办。

**每次调用都会新建一个 `Object[]`**——在热点路径上（比如百万次 `HashMap` 查找）建议手写乘法，而不是每次 `Objects.hash`。

## 参数

<dl class="api-list">
<dt><code>values</code></dt>
<dd>参与计算的值，可以为 <code>null</code>（<code>null</code> 元素按 0 计入）。整个数组传 <code>null</code> 时返回 0。</dd>
</dl>

## 返回值

返回合成后的 `int`。

## 示例

**合成多个字段**

<!-- doctest java/util/Objects/Utility.java#hash -->
```java
System.out.println("单个: " + Objects.hash("abc"));
// => 单个: 96385
System.out.println("三个参数: " + Objects.hash(1, "a", true));
// => 三个参数: 34990
Point p = new Point(3, 4);
System.out.println("与手写 hashCode 一致: " + (p.hashCode() == Objects.hash(3, 4)));
// => 与手写 hashCode 一致: true
```
<!-- /doctest -->

手工展开成 `31 * (31 * (31 * 1 + h1) + h2) + h3` 会得到同样的 `34990`，打印出的 `true` 就是在验证这一点。

**写自己的 hashCode**

```java
@Override
public int hashCode() {
    return Objects.hash(name, age, email);   // 简单、正确、够用
}
```

**基本类型要注意装箱**

`Objects.hash(1, 2)` 会把两个 `int` 分别装箱成 `Integer` 再算，结果和 `Objects.hash(new int[]{1, 2})` **不同**（后者把整个数组当一个元素）。基本类型多时，直接 `31 * result + value` 更省。

## 版本兼容性

{{Compat java.util.Objects#hash}}

## 参见

- {{Jref java.util.Objects#hashCode}} —— 单个对象的哈希
- {{Jref java.util.Objects#equals}} —— 成对重写的另一半
- {{Jref java.util.Arrays#deepHashCode}} —— 含嵌套数组时用那个
