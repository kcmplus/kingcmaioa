package com.kingcmaioa.util;

/** Optional runtime policy supplied by the main application. Paths are relative to WebAnnexFile. */
public interface ImageStoragePolicy {
    boolean writeImagesToCos();
    boolean readImageFromCos(String relativePath);
}
