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

import java.util.Arrays;

final class RawOption implements Comparable<RawOption> {

    final int optNumber;

    final Opaque[] optValues;

    static RawOption fromString(int num, String[] strArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RawOption fromUint(int num, long uintVal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RawOption fromString(int num, String stringVal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RawOption fromEmpty(int num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    RawOption(int optNumber, Opaque[] optValues) {
        this.optNumber = optNumber;
        this.optValues = optValues;
    }

    RawOption(int optNumber, Opaque singleOptValue) {
        this.optNumber = optNumber;
        this.optValues = new Opaque[1];
        this.optValues[0] = singleOptValue;
    }

    Opaque getFirstValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(RawOption o) {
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
}
