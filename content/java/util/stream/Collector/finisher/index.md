---
title: finisher()
compat: java.util.stream.Collector#finisher
---

# finisher()

```java
public abstract Function<A, R> finisher()
```

## 描述

返回一个函数：把中间累加类型 `A` 的容器转换成最终结果类型 `R`。

如果收集器带有 `IDENTITY_FINISH` 特性，则可以认为这个函数是恒等变换，只是把 `A` 未经检查地强转成 `R`（例如 `A` 和 `R` 都是 `StringBuilder`），实现可以直接跳过这次调用；这种情况下 `finisher()` 返回的函数通常直接原样返回传入的容器对象。

## 返回值

返回 `Function<A, R>`，在全部元素累加完成后对容器做最终变换，产出归约的最终结果 `R`。

## 示例

<!-- doctest java/util/stream/Collector/CollectorJob081.java#finisher-basic -->
```java
Collector<String, StringBuilder, String> finisherJoiner = makeJoiner();
Function<StringBuilder, String> finisher = finisherJoiner.finisher();
System.out.println("finisher 把容器转成最终结果 -> [" + finisher.apply(new StringBuilder("done")) + "]");
// => finisher 把容器转成最终结果 -> [done]
System.out.println("结果类型 -> " + finisher.apply(new StringBuilder("done")).getClass().getSimpleName());
// => 结果类型 -> String
Collector<String, StringBuilder, StringBuilder> identity = Collector.of(
        StringBuilder::new, StringBuilder::append,
        (left, right) -> {
            left.append(right);
            return left;
        });
StringBuilder identityBuf = new StringBuilder("same");
System.out.println("IDENTITY_FINISH 的 finisher 原样返回容器 -> " + (identity.finisher().apply(identityBuf) == identityBuf));
// => IDENTITY_FINISH 的 finisher 原样返回容器 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.stream.Collector#finisher}}

## 参见

- {{Jref java.util.stream.Collector#characteristics}} —— 通过 `IDENTITY_FINISH` 判断能否省略最终变换
- {{Jref java.util.stream.Collector#supplier}} —— 决定容器 `A` 是什么
- [`Collector`](../index.md) —— 这个接口的全部成员
