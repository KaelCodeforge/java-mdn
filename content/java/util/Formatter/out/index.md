---
title: out()
compat: java.util.Formatter#out
---

# out()

```java
public Appendable out()
```

## 描述

返回这个 `Formatter` 的输出目标（`Appendable`），也就是构造时传入的那个对象。

返回值就是构造时交给 `Formatter` 的目标对象本身：如果构造时没有指定目标或传入 `null`，返回的是内部新建的 `StringBuilder`；如果传入的是 `StringBuilder`、自定义 `Appendable`、流等，返回同一个实例（引用相等）。已经关闭的 `Formatter` 不再持有目标，调用 `out()` 会抛出 `FormatterClosedException`。

## 返回值

返回 `Appendable`：格式化输出的目标，与构造时传入的目标是同一个对象。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 `Formatter` 已经通过调用 `close()` 关闭 | `FormatterClosedException` |

## 示例

**`out()` 返回同一个目标对象，关闭后调用抛异常**

<!-- doctest java/util/Formatter/FormatterJob074.java#out-basic -->
```java
StringBuilder outSb = new StringBuilder();
Formatter outFmt = new Formatter(outSb, Locale.US);
System.out.println("out() 返回构造时传入的同一个对象 -> " + (outFmt.out() == outSb));
// => out() 返回构造时传入的同一个对象 -> true
outFmt.format("a=%d", 1);
System.out.println("通过 out() 看到的内容 -> [" + outFmt.out() + "]");
// => 通过 out() 看到的内容 -> [a=1]
outFmt.close();
try {
    outFmt.out();
} catch (FormatterClosedException e) {
    System.out.println("关闭后 out -> " + e.getClass().getSimpleName());
// => 关闭后 out -> FormatterClosedException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Formatter#out}}

## 参见

- {{Jref java.util.Formatter#toString}}：直接对目标调用 `toString()` 的结果
- {{Jref java.util.Formatter#Formatter}}：构造器决定输出目标
- {{Jref java.util.Formatter#close}}：关闭后 `out()` 抛异常
- [`Formatter`](../index.md)：这个类型的全部成员
