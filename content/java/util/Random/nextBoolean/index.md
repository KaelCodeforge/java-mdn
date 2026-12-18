---
title: nextBoolean()
compat: java.util.Random#nextBoolean
---

# nextBoolean()

```java
public boolean nextBoolean()
```

## 描述

`Random` 的 **`nextBoolean`** 返回下一个伪随机、均匀分布的 `boolean` 值：`true` 与 `false` 以（近似）相等的概率产生。

类 `Random` 的实现等价于 `next(1) != 0`。

## 返回值

返回下一个伪随机 `boolean` 值，`true` 和 `false` 出现的概率近似相等。

## 示例

**连续取布尔值**

<!-- doctest java/util/Random/RandomJob065.java#nextBoolean-basic -->
```java
Random boolRng = new Random(42L);
int trueCount = 0;
StringBuilder seq = new StringBuilder();
for (int i = 0; i < 10; i++) {
    boolean v = boolRng.nextBoolean();
    if (v) trueCount++;
    if (i > 0) seq.append(", ");
    seq.append(v);
}
System.out.println("十次 nextBoolean -> " + seq);
// => 十次 nextBoolean -> true, false, true, false, false, true, false, true, true, false
System.out.println("其中 true 个数 -> " + trueCount);
// => 其中 true 个数 -> 5
```
<!-- /doctest -->

固定种子后十次结果与 `true` 的个数都是确定的；实际使用时没有种子就没有可复现性。

## 版本兼容性

{{Compat java.util.Random#nextBoolean}}

## 参见

- {{Jref java.util.Random#nextInt}} —— 生成随机整数
- {{Jref java.util.Random#nextDouble}} —— 生成 `[0.0, 1.0)` 小数
- [`Random`](../index.md) —— 这个类型的全部成员
