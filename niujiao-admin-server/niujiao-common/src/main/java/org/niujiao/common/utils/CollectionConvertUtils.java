package org.niujiao.common.utils;

import org.springframework.util.CollectionUtils;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author niujiao
 * @date 2024/8/5 10:33
 */
public class CollectionConvertUtils {

	public static <T, K> Map<K, T> toMap(Collection<T> collection, Function<? super T, ? extends K> keyMapper) {
		return toMap(collection, keyMapper, Function.identity());
	}

	public static <T, K, V> Map<K, V> toMap(Collection<T> collection,
											Function<? super T, ? extends K> keyFunction,
											Function<? super T, ? extends V> valueFunction) {
		return toMap(collection, keyFunction, valueFunction, pickSecond());
	}

	public static <T, K, V> Map<K, V> toMap(Collection<T> collection,
											Function<? super T, ? extends K> keyFunction,
											Function<? super T, ? extends V> valueFunction,
											BinaryOperator<V> mergeFunction) {
		if (CollectionUtils.isEmpty(collection)) {
			return new HashMap<>(0);
		}

		return collection.stream().collect(Collectors.toMap(keyFunction, valueFunction, mergeFunction));
	}

	public static <K, V, C> Map<K, C> convertMapValue(Map<K, V> map,
													  BiFunction<K, V, C> valueFunction,
													  BinaryOperator<C> mergeFunction) {
		if (map.isEmpty()) {
			return new HashMap<>();
		}
		return map.entrySet().stream().collect(Collectors.toMap(
				Map.Entry::getKey,
				e -> valueFunction.apply(e.getKey(), e.getValue()),
				mergeFunction
		));
	}

	public static <K, V, C> Map<K, C> convertMapValue(Map<K, V> originMap, BiFunction<K, V, C> valueConverter) {
		return convertMapValue(originMap, valueConverter, pickSecond());
	}

	public static <T> BinaryOperator<T> pickFirst() {
		return (k1, k2) -> k1;
	}
	public static <T> BinaryOperator<T> pickSecond() {
		return (k1, k2) -> k2;
	}

	public static <T, R> List<R> map(List<T> collection, Function<T, R> mapper) {
		return collection.stream().map(mapper).collect(Collectors.toList());
	}

	public static <T, R> Set<R> map(Set<T> collection, Function<T, R> mapper) {
		return collection.stream().map(mapper).collect(Collectors.toSet());
	}

	public static <T, R> List<R> mapToList(Collection<T> collection, Function<T, R> mapper) {
		return collection.stream().map(mapper).collect(Collectors.toList());
	}

	public static <T, R> Set<R> mapToSet(Collection<T> collection, Function<T, R> mapper) {
		return collection.stream().map(mapper).collect(Collectors.toSet());
	}
}
