/*
 * Copyright (C) 2022-2023 java-coap contributors (https://github.com/open-coap/java-coap)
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
import java.util.Objects;

public class SeparateResponse {

    private final CoapResponse response;

    private final Opaque token;

    private final InetSocketAddress peerAddress;

    public SeparateResponse(CoapResponse response, Opaque token, InetSocketAddress peerAddress) {
        this.response = Objects.requireNonNull(response);
        this.token = Objects.requireNonNull(token);
        this.peerAddress = peerAddress;
    }

    @Deprecated
    public SeparateResponse(CoapResponse response, Opaque token, InetSocketAddress peerAddress, TransportContext transContext) {
        this(response.withContext(transContext), token, peerAddress);
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Opaque getToken() {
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

    public Code getCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HeaderOptions options() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Opaque getPayload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapResponse asResponse() {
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

    public SeparateResponse withPayload(Opaque newPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SeparateResponse duplicate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
