---
title: equals()
compat: java.lang.Integer#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

覆写 `Object.equals`：**按数值比较**（拆箱后 `==`），类型不同（哪怕值相等）或 `null` 都返回 `false`。包装类 `==` 比的是对象身份，受装箱缓存影响时真时假，比较一律用 `equals`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>待比较对象。</dd>
</dl>

## 返回值

`object` 是 `Integer` 且数值相等时 `true`。`Integer.valueOf(42).equals(42L)` 是 `false`，因为 `Long` 不是 `Integer`。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#equals -->
```java
Integer x = Integer.valueOf(42);
System.out.println("同值 Integer：" + x.equals(Integer.valueOf(42)));
// => 同值 Integer：true
System.out.println("同值 Long（类型不同）：" + x.equals(42L));
// => 同值 Long（类型不同）：false
System.out.println("和 null：" + x.equals(null));
// => 和 null：false
```
<!-- /doctest -->

**参见**：{{Jref java.lang.Object#equals}} —— 通用约定：`equals` / `hashCode` / `toString` 一起覆写

## 版本兼容性

{{Compat java.lang.Integer#equals}}
