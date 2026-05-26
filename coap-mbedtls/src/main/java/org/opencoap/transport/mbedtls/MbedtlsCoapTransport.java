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
package org.opencoap.transport.mbedtls;

import static java.util.concurrent.CompletableFuture.completedFuture;
import static org.opencoap.transport.mbedtls.DtlsTransportContext.toTransportContext;
import com.mbed.coap.exception.CoapException;
import com.mbed.coap.packet.CoapPacket;
import com.mbed.coap.packet.CoapSerializer;
import com.mbed.coap.transport.CoapTransport;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import org.opencoap.ssl.transport.DtlsTransmitter;
import org.opencoap.ssl.transport.Packet;
import org.opencoap.ssl.transport.Transport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MbedtlsCoapTransport implements CoapTransport {

    private static final Logger LOGGER = LoggerFactory.getLogger(MbedtlsCoapTransport.class);

    private final Transport<Packet<ByteBuffer>> dtlsTransport;

    public MbedtlsCoapTransport(Transport<Packet<ByteBuffer>> dtlsTransport) {
        this.dtlsTransport = dtlsTransport;
    }

    public static MbedtlsCoapTransport of(DtlsTransmitter dtlsTransmitter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MbedtlsCoapTransport of(Transport<ByteBuffer> transport, InetSocketAddress adr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<Boolean> sendPacket(CoapPacket coapPacket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<CoapPacket> receive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CompletableFuture<CoapPacket> deserialize(Packet<ByteBuffer> packet) {
        CoapPacket coapPacket = deserializeCoap(packet);
        if (coapPacket != null) {
            return completedFuture(coapPacket);
        }
        // keep waiting
        return receive();
    }

    static CoapPacket deserializeCoap(Packet<ByteBuffer> packet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ByteArrayInputStream toInputStream(ByteBuffer byteBuffer) {
        return new ByteArrayInputStream(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining());
    }

    @Override
    public InetSocketAddress getLocalSocketAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
