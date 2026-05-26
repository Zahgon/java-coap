/*
 * Copyright (C) 2022-2024 java-coap contributors (https://github.com/open-coap/java-coap)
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

import static com.mbed.coap.utils.Validations.require;
import java.util.List;
import java.util.Objects;

/**
 * Implements CoAP additional header options from
 * - RFC 7959 (Block-Wise Transfers)
 * - draft-ietf-core-observe-09
 * - RFC 9175 (Echo, Request-Tag, and Token Processing)
 * <p>
 * And custom:
 * <pre>
 *    +-----+---+---+---+---+----------------+--------+--------+----------+
 *    | No. | C | U | N | R | Name           | Format | Length | Default  |
 *    +-----+---+---+---+---+----------------+--------+--------+----------+
 *    |29644|   |   |   |   | Correlation-tag| opaque | 0-36   | (none)   |
 *    +-----+---+---+---+---+----------------+--------+--------+----------+
 * </pre>
 */
public class HeaderOptions extends BasicHeaderOptions {

    private static final byte OBSERVE = 6;

    private static final byte BLOCK_1_REQ = 27;

    private static final byte BLOCK_2_RES = 23;

    private static final byte SIZE_2_RES = 28;

    private static final int ECHO = 252;

    private static final int REQUEST_TAG = 292;

    // open-coap specific option for request tracing
    public static final int OPEN_COAP_CORRELATION_TAG = 29644;

    private Integer observe;

    private BlockOption block1Req;

    private BlockOption block2Res;

    private Integer size2Res;

    private Opaque echo;

    private Opaque requestTag;

    private String correlationTag;

    @Override
    public boolean parseOption(int type, Opaque data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    List<RawOption> getRawOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void buildToString(StringBuilder sb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the subsLifetime
     */
    public Integer getObserve() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets observer option value. Allowed value range: 3 bytes.
     *
     * @param observe the subsLifetime to set
     */
    public void setObserve(Integer observe) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the request block
     */
    public BlockOption getBlock1Req() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BlockOption getBlock2Res() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getSize2Res() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param block the block to set
     */
    public void setBlock1Req(BlockOption block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBlock2Res(BlockOption block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSize2Res(Integer size2Res) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEcho(Opaque echo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Opaque getEcho() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestTag(Opaque requestTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Opaque getRequestTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setCorrelationTag(String corrTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCorrelationTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HeaderOptions duplicate() {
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
}
