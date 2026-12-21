---
title: hashCode()
compat: java.util.Objects#hashCode
---

# hashCode()

```java
public static int hashCode(Object object)
```

## 描述

`Objects` 的 **`hashCode`** 取一个对象的哈希值，`null` 时返回 `0` 而不是抛 `NullPointerException`。

它是 `object == null ? 0 : object.hashCode()` 的简写。在重写 `equals` / `hashCode` 的场景里非常有用：字段可以是 `null`，不用每处都判一次。

规定“`null` 的哈希是 0”不是随便定的：有了它，含 `null` 字段的对象也能算出一个稳定的哈希，不必给每个字段写一次三元表达式。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要算哈希的对象，可以为 <code>null</code>。</dd>
</dl>

## 返回值

| 情况 | 返回值 |
|---|---|
| `object` 为 `null` | `0` |
| 否则 | `object.hashCode()` |

## 示例

**null 得 0**

<!-- doctest java/util/Objects/Utility.java#hash-code -->
```java
System.out.println("null 的哈希值规定为: " + Objects.hashCode(null));
// => null 的哈希值规定为: 0
System.out.println("字符串: " + Objects.hashCode("abc"));
// => 字符串: 96354
System.out.println("与直接调用一致: " + "abc".hashCode());
// => 与直接调用一致: 96354
```
<!-- /doctest -->

`"abc".hashCode()` 是 96354，`Objects.hashCode("abc")` 结果一样——非 `null` 时它完全不改变结果。

**写自己的 hashCode**

```java
@Override
public int hashCode() {
    int result = Objects.hashCode(name);   // name 可能是 null
    result = 31 * result + age;
    return result;
}
```

## 版本兼容性

{{Compat java.util.Objects#hashCode}}

## 参见

- {{Jref java.util.Objects#hash}} —— 把多个字段一次合起来算
- {{Jref java.util.Objects#equals}} —— 必须和它成对重写
- {{Jref java.util.Arrays#hashCode}} —— 数组的内容哈希（`Object.hashCode` 对数组是地址）
