/*
 * Copyright (C) 2022 java-coap contributors (https://github.com/open-coap/java-coap)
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

import static com.mbed.coap.utils.Validations.*;

/**
 * Implements CoAP signaling options from draft-ietf-core-coap-tcp-tls-09.
 */
@SuppressWarnings({ "PMD.CyclomaticComplexity" })
public class SignalingOptions {

    //7.01
    private static final byte MAX_MESSAGE_SIZE = 2;

    //7.01
    private static final byte BLOCK_WISE_TRANSFER = 4;

    //7.02, 7.03
    private static final byte CUSTODY = 2;

    //7.04 Repeatable
    private static final byte ALTERNATIVE_ADDRESS = 2;

    //7.04
    private static final byte HOLD_OFF = 4;

    //7.05
    private static final byte BAD_CSM_OPTION = 2;

    // uint32 does not fit into Integer, Integer is signed
    private Long maxMessageSize;

    private Boolean blockWiseTransfer;

    private Boolean custody;

    //    private List<String> alternativeAddresses; //TODO: Better type than string?
    private String alternativeAddress;

    private Integer holdOff;

    private Integer badCsmOption;

    public static SignalingOptions capabilities(int maxMessageSize, boolean useBlockwiseTransfer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    SignalingOptions parse(int type, Opaque data, Code code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Opaque serializeOption2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Opaque serializeOption4() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getMaxMessageSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // just helper when max size < Integer.MAX_VALUE
    public void setMaxMessageSize(int maxMessageSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxMessageSize(Long maxMessageSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getBlockWiseTransfer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBlockWiseTransfer(Boolean blockWiseTransfer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getCustody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCustody(Boolean custody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAlternativeAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAlternativeAddress(String alternativeAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getHoldOff() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHoldOff(Integer holdOff) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getBadCsmOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBadCsmOption(Integer badCsmOption) {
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
