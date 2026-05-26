/*
 * Copyright (C) 2022-2024 java-coap contributors (https://github.com/open-coap/java-coap)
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

import com.mbed.coap.transport.TransportContext;
import java.net.InetSocketAddress;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class CoapResponse {

    private final Code code;

    private final HeaderOptions options;

    private final Opaque payload;

    private final TransportContext transContext;

    private CoapResponse(Code code, Opaque payload, HeaderOptions options, TransportContext transContext) {
        this.code = code;
        this.payload = Objects.requireNonNull(payload);
        this.options = Objects.requireNonNull(options);
        this.transContext = Objects.requireNonNull(transContext);
    }

    // --- STATIC CONSTRUCTORS ---
    public static CoapResponse of(Code code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoapResponse of(Code code, Opaque payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoapResponse of(Code code, Opaque payload, HeaderOptions options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoapResponse of(Code code, String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --- BUILDER CONSTRUCTORS ---
    public static CoapResponse.Builder coapResponse(Code code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoapResponse.Builder ok() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoapResponse.Builder ok(Opaque payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoapResponse.Builder ok(String payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoapResponse.Builder ok(String payload, short contentFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoapResponse.Builder notFound() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoapResponse.Builder badRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------
    public Code getCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HeaderOptions options() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Opaque getPayload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPayloadString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public SeparateResponse toSeparate(Opaque token, InetSocketAddress peerAddress, TransportContext transContext) {
        return new SeparateResponse(this.withContext(transContext), token, peerAddress);
    }

    public SeparateResponse toSeparate(Opaque token, InetSocketAddress peerAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransportContext getTransContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getTransContext(TransportContext.Key<T> key) {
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

    // ---  IMMUTABLE MODIFIERS ---
    public CoapResponse withPayload(Opaque newPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapResponse withOptions(Consumer<CoapOptionsBuilder> optionsFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapResponse withContext(TransportContext otherTransContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private final Code code;

        private final CoapOptionsBuilder options = CoapOptionsBuilder.options();

        private Opaque payload = Opaque.EMPTY;

        private TransportContext transContext = TransportContext.EMPTY;

        private Builder(Code code) {
            this.code = code;
        }

        public CoapResponse build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Deprecated
        public SeparateResponse toSeparate(Opaque token, InetSocketAddress peerAddress, TransportContext transContext) {
            return build().toSeparate(token, peerAddress, transContext);
        }

        public SeparateResponse toSeparate(Opaque token, InetSocketAddress peerAddress) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CompletableFuture<CoapResponse> toFuture() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder payload(Opaque payload) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder payload(String payload) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder payload(String payload, short contentFormat) {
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

        public Builder options(Consumer<CoapOptionsBuilder> builder) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder locationPath(String locationPath) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder etag(Opaque etag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder block1Req(int blockNr, BlockSize blockSize, boolean more) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder block2Res(int blockNr, BlockSize blockSize, boolean more) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxAge(int maxAge) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxAge(Duration maxAge) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder observe(int observe) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder contentFormat(short contentFormat) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder size2Res(int size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
