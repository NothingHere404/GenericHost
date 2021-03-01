package io.gitee.nn.dependencyinjection;

import io.gitee.nn.dependencyinjection.abstractions.IServiceCollection;
import io.gitee.nn.dependencyinjection.abstractions.ServiceDescriptor;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class ServiceCollection implements IServiceCollection {
    private final List<ServiceDescriptor> _descriptors = new ArrayList<>();

    @Override
    public int size() {
        return _descriptors.size();
    }

    @Override
    public boolean isEmpty() {
        return _descriptors.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return _descriptors.contains(o);
    }

    @Override
    public Iterator<ServiceDescriptor> iterator() {
        return _descriptors.iterator();
    }

    @Override
    public Object[] toArray() {
        return _descriptors.toArray();
    }

    @Deprecated
    @Override
    public <T> T[] toArray(T @NotNull [] a) {
        return _descriptors.toArray(a);
    }

    @Override
    public boolean add(ServiceDescriptor serviceDescriptor) {
        return _descriptors.add(serviceDescriptor);
    }

    @Override
    public boolean remove(Object o) {
        return _descriptors.remove(o);
    }

    @Override
    public boolean containsAll(@NotNull Collection<?> c) {
        return _descriptors.containsAll(c);
    }

    @Override
    public boolean addAll(@NotNull Collection<? extends ServiceDescriptor> c) {
        return _descriptors.addAll(c);
    }

    @Override
    public boolean addAll(int index, @NotNull Collection<? extends ServiceDescriptor> c) {
        return _descriptors.addAll(index, c);
    }

    @Override
    public boolean removeAll(@NotNull Collection<?> c) {
        return _descriptors.removeAll(c);
    }

    @Override
    public boolean retainAll(@NotNull Collection<?> c) {
        return _descriptors.retainAll(c);
    }

    @Override
    public void clear() {
        _descriptors.clear();
    }

    @Override
    public ServiceDescriptor get(int index) {
        return _descriptors.get(index);
    }

    @Override
    public ServiceDescriptor set(int index, ServiceDescriptor element) {
        return _descriptors.set(index, element);
    }

    @Override
    public void add(int index, ServiceDescriptor element) {
        _descriptors.add(index, element);
    }

    @Override
    public ServiceDescriptor remove(int index) {
        return _descriptors.remove(index);
    }

    @Override
    public int indexOf(Object o) {
        return _descriptors.indexOf(o);
    }

    @Override
    public int lastIndexOf(Object o) {
        return _descriptors.lastIndexOf(o);
    }

    @Override
    public ListIterator<ServiceDescriptor> listIterator() {
        return _descriptors.listIterator();
    }

    @Override
    public ListIterator<ServiceDescriptor> listIterator(int index) {
        return _descriptors.listIterator(index);
    }

    @Override
    public List<ServiceDescriptor> subList(int fromIndex, int toIndex) {
        return _descriptors.subList(fromIndex, toIndex);
    }
}
