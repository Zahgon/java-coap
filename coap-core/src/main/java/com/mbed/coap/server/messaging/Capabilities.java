/*
 * Copyright (C) 2022-2023 java-coap contributors (https://github.com/open-coap/java-coap)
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
package com.mbed.coap.server.messaging;

import static java.util.Objects.requireNonNull;
import com.mbed.coap.packet.BlockSize;
import com.mbed.coap.packet.Opaque;

/**
 * Capabilities And Settings POJO for CoAP over TCP https://tools.ietf.org/html/draft-ietf-core-coap-tcp-tls-09
 */
public class Capabilities {

    // see https://tools.ietf.org/html/draft-ietf-core-coap-tcp-tls-09#section-5.3 for base values (5.3.1, 5.3.2)
    private static final int BASE_MAX_MESSAGE_SIZE = 1152;

    private static final boolean BASE_BLOCKWISE = false;

    public static final Capabilities BASE = new Capabilities(BASE_MAX_MESSAGE_SIZE, BASE_BLOCKWISE, RequestTagSupplier.NULL);

    private final boolean blockwiseTransfer;

    private final long maxMessageSize;

    private final transient RequestTagSupplier requestTagSupplier;

    public static Capabilities min(Capabilities cap1, Capabilities cap2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Capabilities(long maxMessageSize, boolean blockwiseTransfer, RequestTagSupplier requestTagSupplier) {
        this.maxMessageSize = maxMessageSize;
        this.blockwiseTransfer = blockwiseTransfer;
        this.requestTagSupplier = requireNonNull(requestTagSupplier);
    }

    public Capabilities(long maxMessageSize, boolean blockwiseTransfer) {
        this(maxMessageSize, blockwiseTransfer, RequestTagSupplier.NULL);
    }

    public Capabilities withNewOptions(Long maxMessageSize, Boolean blockwiseTransfer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBlockTransferEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean useBlockTransfer(Opaque payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getMaxMessageSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxMessageSizeInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBERTEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BlockSize getBlockSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxOutboundPayloadSize() {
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

    public Opaque nextRequestTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
