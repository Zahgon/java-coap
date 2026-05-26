/**
 * Copyright (C) 2011-2018 ARM Limited. All rights reserved.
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
package com.mbed.lwm2m.transport;

/**
 * Implements transport binding as specified in chapter 5.2.1.1
 */
public final class TransportBinding {

    private final boolean isUDP;

    private final boolean isSMS;

    private final boolean isQueueMode;

    public static final TransportBinding DEFAULT = new TransportBinding(true, false, false);

    TransportBinding(boolean isUDP, boolean isSMS, boolean isQueueMode) {
        this.isUDP = isUDP;
        this.isSMS = isSMS;
        this.isQueueMode = isQueueMode;
    }

    public static TransportBinding parse(String binding) throws TransportBindingParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isQueueMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSMS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUDP() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
