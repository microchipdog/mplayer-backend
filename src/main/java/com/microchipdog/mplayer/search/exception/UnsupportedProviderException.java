package com.microchipdog.mplayer.search.exception;

import com.microchipdog.mplayer.catalog.model.Provider;

public class UnsupportedProviderException extends RuntimeException {
    public UnsupportedProviderException(Provider provider) {
        super("Unsupported search provider: " + provider);
    }
}
