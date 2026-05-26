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
package com.mbed.coap.packet;

import com.mbed.coap.exception.CoapException;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class CoapSerializer {

    static final int PAYLOAD_MARKER = 0xFF;

    /**
     * Serialize CoAP message
     *
     * @param coapPacket CoAP packet object
     * @return serialized data
     */
    public static byte[] serialize(CoapPacket coapPacket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes serialized CoAP packet to given OutputStream.
     *
     * @param outputStream output stream
     */
    public static void serialize(CoapPacket coap, OutputStream outputStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Code writeCode(OutputStream os, CoapPacket coapPacket) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads CoAP packet from raw data.
     *
     * @param remoteAddress remote address
     * @param rawData data
     * @return CoapPacket instance
     * @throws CoapException if can not parse
     */
    public static CoapPacket deserialize(InetSocketAddress remoteAddress, byte[] rawData) throws CoapException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads CoAP packet from raw data.
     *
     * @param remoteAddress remote address
     * @param rawData data
     * @param length data length
     * @return CoapPacket instance
     * @throws CoapException if can not parse
     */
    public static CoapPacket deserialize(InetSocketAddress remoteAddress, byte[] rawData, int length) throws CoapException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * De-serialize CoAP message from input stream.
     *
     * @param remoteAddress remote address
     * @param input input stream
     * @return CoapPacket instance
     * @throws CoapException if can not parse
     */
    public static CoapPacket deserialize(InetSocketAddress remoteAddress, InputStream input) throws CoapException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
