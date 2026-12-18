import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.Supplier;

public class OptionalBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static String fallback(int[] calls, String value) {
        calls[0]++;
        return value;
    }

    public static void main(String[] args) {
        section("overview");
        Optional<String> name = Optional.of("小林");
        Optional<String> missing = Optional.ofNullable(null);
        System.out.println("有值: " + name.isPresent() + ", 空: " + missing.isPresent());
        System.out.println("映射并过滤后: " + name.map(String::length).filter(n -> n > 1).orElse(0));
        System.out.println("空值兜底: " + missing.map(String::length).orElse(0));
        name.ifPresent(v -> System.out.println("收到值: " + v));

        section("empty");
        Optional<String> emptyOpt = Optional.<String>empty();
        System.out.println("isPresent = " + emptyOpt.isPresent());
        System.out.println("equals(Optional.empty()) = " + emptyOpt.equals(Optional.<String>empty()));
        try {
            emptyOpt.get();
        } catch (NoSuchElementException e) {
            System.out.println("empty.get() 抛 " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("equals-basic");
        Optional<String> a = Optional.of("abc");
        Optional<String> b = Optional.of(new String("abc"));
        Optional<String> empty1 = Optional.<String>empty();
        Optional<String> empty2 = Optional.<String>empty();
        System.out.println("值相等 = " + a.equals(b));
        System.out.println("空 equals 空 = " + empty1.equals(empty2));
        System.out.println("有值 equals 空 = " + a.equals(empty1));
        System.out.println("值不同 = " + a.equals(Optional.of("abd")));
        System.out.println("与非 Optional 比较 = " + a.equals("abc"));
        System.out.println("与 null 比较 = " + a.equals(null));
        System.out.println("同一个实例 = " + a.equals(a));

        section("filter-basic");
        Optional<String> filterText = Optional.of("Hello");
        Optional<String> kept = filterText.filter(s -> s.startsWith("H"));
        System.out.println("满足条件 = " + kept);
        System.out.println("满足条件时返回原对象 = " + (kept == filterText));
        Optional<String> dropped = filterText.filter(s -> s.length() > 10);
        System.out.println("不满足条件 = " + dropped + ", isPresent = " + dropped.isPresent());
        Optional<String> filterEmpty = Optional.<String>empty();
        System.out.println("空值 filter 仍是空 = " + filterEmpty.filter(s -> true));
        try {
            filterText.filter(null);
        } catch (NullPointerException e) {
            System.out.println("predicate 为 null 抛 " + e.getClass().getSimpleName());
        }
        try {
            filterEmpty.filter(null);
        } catch (NullPointerException e) {
            System.out.println("空值 filter(null) 也抛 " + e.getClass().getSimpleName());
        }

        section("flatMap-basic");
        Optional<String> flatText = Optional.of("  abc  ");
        Optional<String> trimmed = flatText.flatMap(s -> Optional.of(s.trim()));
        System.out.println("flatMap 结果 = " + trimmed + ", 没有套两层 = " + trimmed.get().equals("abc"));
        Optional<String> flatEmpty = Optional.<String>empty();
        int[] flatCalls = {0};
        Optional<String> flatSkipped = flatEmpty.flatMap(s -> {
            flatCalls[0]++;
            return Optional.of(s);
        });
        System.out.println("空值不调用 mapper: " + flatSkipped + ", 调用次数 = " + flatCalls[0]);
        try {
            flatText.flatMap(s -> (Optional<String>) null);
        } catch (NullPointerException e) {
            System.out.println("mapper 返回 null 抛 " + e.getClass().getSimpleName());
        }
        try {
            Optional<Object> ignored = flatText.flatMap(null);
        } catch (NullPointerException e) {
            System.out.println("mapper 为 null 抛 " + e.getClass().getSimpleName());
        }

        section("get-basic");
        Optional<String> getPresent = Optional.of("有值");
        System.out.println("get() = " + getPresent.get());
        Optional<String> getEmpty = Optional.<String>empty();
        try {
            getEmpty.get();
        } catch (NoSuchElementException e) {
            System.out.println("空 Optional 调 get() 抛 " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("hashCode-basic");
        System.out.println("空 Optional 的 hashCode = " + Optional.<String>empty().hashCode());
        String hashValue = "abc";
        Optional<String> hashOpt = Optional.of(hashValue);
        System.out.println("有值时等于值的 hashCode = " + (hashOpt.hashCode() == hashValue.hashCode()));
        System.out.println("相等的 Optional 哈希相同 = " + (Optional.of("abc").hashCode() == hashOpt.hashCode()));

        section("ifPresent-basic");
        int[] ifCalls = {0};
        Optional.of("有值").ifPresent(v -> {
            ifCalls[0]++;
            System.out.println("consumer 收到 " + v);
        });
        System.out.println("有值时执行次数 = " + ifCalls[0]);
        Optional<String> ifEmpty = Optional.<String>empty();
        ifEmpty.ifPresent(v -> {
            ifCalls[0]++;
            System.out.println("不该出现");
        });
        System.out.println("空值时执行次数仍为 = " + ifCalls[0]);
        try {
            Optional.of("有值").ifPresent(null);
        } catch (NullPointerException e) {
            System.out.println("有值且 consumer 为 null 抛 " + e.getClass().getSimpleName());
        }
        try {
            ifEmpty.ifPresent(null);
            System.out.println("空值时 consumer 为 null 不抛异常");
        } catch (NullPointerException e) {
            System.out.println("不应该抛异常");
        }

        section("isPresent-basic");
        System.out.println("Optional.of(\"a\").isPresent() = " + Optional.of("a").isPresent());
        System.out.println("Optional.empty().isPresent() = " + Optional.<String>empty().isPresent());
        System.out.println("Optional.ofNullable(null).isPresent() = " + Optional.ofNullable((String) null).isPresent());

        section("map-basic");
        Optional<String> mapText = Optional.of("hello");
        Optional<Integer> length = mapText.map(String::length);
        System.out.println("map 后 = " + length);
        Optional<String> toNull = mapText.map(s -> null);
        System.out.println("mapper 返回 null 得到空 = " + toNull + ", isPresent = " + toNull.isPresent());
        Optional<String> mapEmpty = Optional.<String>empty();
        int[] mapCalls = {0};
        Optional<Integer> mapSkipped = mapEmpty.map(s -> {
            mapCalls[0]++;
            return s.length();
        });
        System.out.println("空值不调用 mapper: " + mapSkipped + ", 调用次数 = " + mapCalls[0]);
        try {
            mapText.map(null);
        } catch (NullPointerException e) {
            System.out.println("mapper 为 null 抛 " + e.getClass().getSimpleName());
        }

        section("of-basic");
        String ofValue = "abc";
        Optional<String> ofOpt = Optional.of(ofValue);
        System.out.println("isPresent = " + ofOpt.isPresent() + ", get() = " + ofOpt.get());
        System.out.println("get() 返回的就是原对象 = " + (ofOpt.get() == ofValue));
        try {
            Optional.of(null);
        } catch (NullPointerException e) {
            System.out.println("of(null) 抛 " + e.getClass().getSimpleName());
        }

        section("ofNullable-basic");
        Optional<String> nullablePresent = Optional.ofNullable("abc");
        Optional<String> nullValue = Optional.ofNullable((String) null);
        Optional<String> nullableEmpty = Optional.<String>empty();
        System.out.println("非 null: isPresent = " + nullablePresent.isPresent() + ", get() = " + nullablePresent.get());
        System.out.println("null: isPresent = " + nullValue.isPresent());
        System.out.println("null 得到的就是空 Optional = " + nullValue.equals(nullableEmpty));

        section("orElse-basic");
        System.out.println("有值时 = " + Optional.of("有值").orElse("兜底"));
        System.out.println("空值时 = " + Optional.<String>empty().orElse("兜底"));
        System.out.println("空值时 other 可以为 null = " + Optional.<String>empty().orElse(null));
        int[] orElseCalls = {0};
        String result = Optional.of("有值").orElse(fallback(orElseCalls, "兜底"));
        System.out.println("有值时仍返回 = " + result + ", 但 other 参数被求值次数 = " + orElseCalls[0]);

        section("orElseGet-basic");
        int[] orElseGetCalls = {0};
        String orElseGetPresent = Optional.of("有值").orElseGet(() -> {
            orElseGetCalls[0]++;
            return "兜底";
        });
        System.out.println("有值时 = " + orElseGetPresent + ", supplier 调用次数 = " + orElseGetCalls[0]);
        String missingValue = Optional.<String>empty().orElseGet(() -> {
            orElseGetCalls[0]++;
            return "兜底";
        });
        System.out.println("空值时 = " + missingValue + ", supplier 调用次数 = " + orElseGetCalls[0]);
        try {
            Optional.<String>empty().orElseGet(null);
        } catch (NullPointerException e) {
            System.out.println("空值且 supplier 为 null 抛 " + e.getClass().getSimpleName());
        }
        Optional<String> presentWithNullSupplier = Optional.of("有值");
        System.out.println("有值时 supplier 为 null 不抛 = " + presentWithNullSupplier.orElseGet(null));

        section("orElseThrow-basic");
        int[] orElseThrowCalls = {0};
        String orElseThrowPresent = Optional.of("有值").orElseThrow(() -> {
            orElseThrowCalls[0]++;
            return new IllegalStateException("不该调用");
        });
        System.out.println("有值时 = " + orElseThrowPresent + ", supplier 调用次数 = " + orElseThrowCalls[0]);
        try {
            Optional.<String>empty().orElseThrow(() -> new IllegalStateException("缺少必要的值"));
        } catch (IllegalStateException e) {
            System.out.println("空值抛 " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            Optional.<String>empty().orElseThrow(IllegalArgumentException::new);
        } catch (IllegalArgumentException e) {
            System.out.println("可自定义异常类型: " + e.getClass().getSimpleName());
        }
        try {
            Optional.<String>empty().orElseThrow((Supplier<IllegalStateException>) null);
        } catch (NullPointerException e) {
            System.out.println("空值且 supplier 为 null 抛 " + e.getClass().getSimpleName());
        }
        System.out.println("有值时 supplier 为 null 不抛 = " + Optional.of("有值").orElseThrow((Supplier<IllegalStateException>) null));

        section("toString-basic");
        System.out.println("有值 = " + Optional.of("abc").toString());
        System.out.println("空 = " + Optional.<String>empty().toString());
        System.out.println("null 值不会出现: " + Optional.ofNullable((String) null).toString());
    }
}
