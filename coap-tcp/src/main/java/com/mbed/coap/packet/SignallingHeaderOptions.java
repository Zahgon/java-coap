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
 * - RFC 8323
 */
public class SignallingHeaderOptions extends HeaderOptions {

    private static final byte SIGN_OPTION_2 = 2;

    private static final byte SIGN_OPTION_4 = 4;

    private final Code code;

    private Opaque signallingOption2;

    private Opaque signallingOption4;

    public SignallingHeaderOptions(Code code) {
        require(code.isSignaling());
        this.code = code;
    }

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

    public SignalingOptions toSignallingOptions(Code code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putSignallingOptions(SignalingOptions signalingOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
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
