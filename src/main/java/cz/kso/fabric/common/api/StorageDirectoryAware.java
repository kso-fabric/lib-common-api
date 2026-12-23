package cz.kso.fabric.common.api;

import java.util.UUID;

public interface StorageDirectoryAware extends Identifiable<UUID> {

    UUID getStorageDirectoryId();

    void setStorageDirectoryId(UUID storageDirectoryId);
}
