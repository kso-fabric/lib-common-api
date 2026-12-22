package cz.kso.fabric.common.api;

public interface Timestamped<T> {

    T getCreatedAt();

    T getUpdatedAt();
}
