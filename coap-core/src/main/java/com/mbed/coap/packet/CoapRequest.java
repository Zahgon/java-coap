/*
 * Copyright (C) 2022-2026 java-coap contributors (https://github.com/open-coap/java-coap)
 * Copyright (C) 2011-2021 ARM Limited. All rights reserved.
 * SPDX-License-Identifier: Apache-2.0
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.mbed.coap.packet;

import static com.mbed.coap.utils.FutureHelpers.wrapExceptions;
import com.mbed.coap.transport.TransportContext;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.time.Duration;
import java.util.Objects;
import java.util.function.Consumer;

public final class CoapRequest {

    private final Method method;

    private final Opaque token;

    private final HeaderOptions options;

    private final Opaque payload;

    private final InetSocketAddress peerAddress;

    private final TransportContext transContext;

    public CoapRequest(Method method, Opaque token, HeaderOptions options, Opaque payload, InetSocketAddress peerAddress, TransportContext transContext) {
        this.method = Objects.requireNonNull(method);
        this.token = Objects.requireNonNull(token);
        this.options = Objects.requireNonNull(options);
        this.payload = Objects.requireNonNull(payload);
        this.peerAddress = peerAddress;
        this.transContext = Objects.requireNonNull(transContext);
    }

    private CoapRequest(InetSocketAddress peerAddress, TransportContext transContext) {
        // ping
        this.method = null;
        this.token = Opaque.EMPTY;
        this.options = new HeaderOptions();
        this.payload = Opaque.EMPTY;
        this.peerAddress = Objects.requireNonNull(peerAddress);
        this.transContext = Objects.requireNonNull(transContext);
    }

    // --- STATIC BUILDERS ---
    public static Builder request(Method method, String uriPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder get(String uriPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder put(String uriPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder post(String uriPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder delete(String uriPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder fetch(String uriPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder patch(String uriPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder iPatch(String uriPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder observe(String uriPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoapRequest ping(InetSocketAddress peerAddress, TransportContext transContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --------------------
    public Method getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Opaque getToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HeaderOptions options() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Opaque getPayload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InetSocketAddress getPeerAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransportContext getTransContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getTransContext(TransportContext.Key<T> key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getTransContext(TransportContext.Key<T> key, T defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---  MODIFIERS ---
    @Deprecated
    public CoapRequest withToken(Opaque newToken) {
        return new CoapRequest(method, newToken, options, payload, peerAddress, transContext);
    }

    @Deprecated
    public CoapRequest withOptions(Consumer<CoapOptionsBuilder> optionsFunc) {
        CoapOptionsBuilder optionsBuilder = CoapOptionsBuilder.from(options);
        optionsFunc.accept(optionsBuilder);
        return new CoapRequest(method, token, optionsBuilder.build(), payload, peerAddress, transContext);
    }

    @Deprecated
    public CoapRequest withPayload(Opaque newPayload) {
        return new CoapRequest(method, token, options, newPayload, peerAddress, transContext);
    }

    @Deprecated
    public CoapRequest withAddress(InetSocketAddress newPeerAddress) {
        return new CoapRequest(method, token, options, payload, newPeerAddress, transContext);
    }

    public Builder modify() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private final Method method;

        private Opaque token = Opaque.EMPTY;

        private final CoapOptionsBuilder options;

        private Opaque payload = Opaque.EMPTY;

        private InetSocketAddress peerAddress;

        private TransportContext transContext = TransportContext.EMPTY;

        private Builder(Method method, String uriPath) {
            this.method = method;
            this.options = CoapOptionsBuilder.options();
            this.options.uriPath(uriPath);
        }

        private Builder(Method method, Opaque token, CoapOptionsBuilder options, Opaque payload, InetSocketAddress peerAddress, TransportContext transContext) {
            this.method = method;
            this.token = token;
            this.options = options;
            this.payload = payload;
            this.peerAddress = peerAddress;
            this.transContext = transContext;
        }

        public CoapRequest build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CoapRequest to(InetSocketAddress address) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CoapRequest toLocal(int localPort) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CoapRequest from(InetSocketAddress address) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CoapRequest fromLocal(int localPort) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder payload(Opaque payload, short contentFormat) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder payload(String payload, short contentFormat) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder payload(String newPayload) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder payload(Opaque payload) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder payload(byte[] payload) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder payload(byte[] payload, short contentFormat) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder token(Opaque token) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder token(long token) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder context(TransportContext newTransportContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public <T> Builder addContext(TransportContext.Key<T> key, T value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public <T> Builder addContext(TransportContext context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder address(InetSocketAddress address) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder options(Consumer<CoapOptionsBuilder> optionsFunc) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder observe() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder deregisterObserve() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder accept(Short contentFormat) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder blockSize(BlockSize size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder block1Req(int blockNr, BlockSize size, boolean more) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder block2Res(int blockNr, BlockSize blockSize, boolean more) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder size1(int size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder etag(Opaque... etag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder query(String query) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxAge(Duration maxAge) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder host(String host) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder query(String name, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder contentFormat(Short contentFormat) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
