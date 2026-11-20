/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Use of this software is governed by the Kingcmaioa License Agreement
 * obtained after purchasing a license from Kingcmaioa.
 * <p>
 * 1. This software is for development use only under a valid license
 * from Kingcmaioa.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with Kingcmaioa.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.support;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * 仿SynchronizedMap, ReentrantLock实现的简单读写锁Map
 *
 * @param <K>
 * @param <V>
 */
public class VtSafeMap<K, V> implements Map<K, V>, Serializable {
    
    private final Map<K, V> delegate;
    
    private final ReentrantLock lock = new ReentrantLock();
    
    public VtSafeMap() {
        this.delegate = new HashMap<>();
    }
    
    public VtSafeMap(int initialCapacity) {
        this.delegate = new HashMap<>(initialCapacity);
    }
    
    public VtSafeMap(Map<? extends K, ? extends V> m) {
        this.delegate = new HashMap<>(m);
    }
    
    @Override
    public int size() {
        lock.lock();
        try {
            return delegate.size();
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public boolean isEmpty() {
        lock.lock();
        try {
            return delegate.isEmpty();
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public boolean containsKey(Object key) {
        lock.lock();
        try {
            return delegate.containsKey(key);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public boolean containsValue(Object value) {
        lock.lock();
        try {
            return delegate.containsValue(value);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public V get(Object key) {
        lock.lock();
        try {
            return delegate.get(key);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public V put(K key, V value) {
        lock.lock();
        try {
            return delegate.put(key, value);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public V remove(Object key) {
        lock.lock();
        try {
            return delegate.remove(key);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public void putAll(Map<? extends K, ? extends V> m) {
        lock.lock();
        try {
            delegate.putAll(m);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public void clear() {
        lock.lock();
        try {
            delegate.clear();
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public Set<K> keySet() {
        lock.lock();
        try {
            return new HashSet<>(delegate.keySet());
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public Collection<V> values() {
        lock.lock();
        try {
            return new ArrayList<>(delegate.values());
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public Set<Entry<K, V>> entrySet() {
        lock.lock();
        try {
            return new HashSet<>(delegate.entrySet());
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public V getOrDefault(Object key, V defaultValue) {
        lock.lock();
        try {
            return delegate.getOrDefault(key, defaultValue);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public V putIfAbsent(K key, V value) {
        lock.lock();
        try {
            return delegate.putIfAbsent(key, value);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public boolean remove(Object key, Object value) {
        lock.lock();
        try {
            return delegate.remove(key, value);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public boolean replace(K key, V oldValue, V newValue) {
        lock.lock();
        try {
            return delegate.replace(key, oldValue, newValue);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public V replace(K key, V value) {
        lock.lock();
        try {
            return delegate.replace(key, value);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction) {
        lock.lock();
        try {
            return delegate.computeIfAbsent(key, mappingFunction);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public V computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        lock.lock();
        try {
            return delegate.computeIfPresent(key, remappingFunction);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public V compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        lock.lock();
        try {
            return delegate.compute(key, remappingFunction);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public V merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
        lock.lock();
        try {
            return delegate.merge(key, value, remappingFunction);
        } finally {
            lock.unlock();
        }
    }
    
    @Override
    public void forEach(BiConsumer<? super K, ? super V> action) {
        lock.lock();
        try {
            delegate.forEach(action);
        } finally {
            lock.unlock();
        }
    }
}
