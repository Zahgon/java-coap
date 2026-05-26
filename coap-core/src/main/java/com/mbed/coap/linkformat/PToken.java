/*
 * Copyright (C) 2022-2023 java-coap contributors (https://github.com/open-coap/java-coap)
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
package com.mbed.coap.linkformat;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

public final class PToken implements CharSequence, Serializable {

    //'!'
    private static final int validRangeStart = 33;

    //'~'
    private static final int validRangeStop = 126;

    private static final char[] nonValidInRange = { ',', ';', '\\' };

    private final String val;

    public PToken(String val) throws IllegalArgumentException {
        if (!validate(val)) {
            throw new IllegalArgumentException("Illegal character in a ptoken");
        }
        this.val = val;
    }

    private static boolean validate(String ptoken) {
        for (int i = 0; i < ptoken.length(); i++) {
            char c = ptoken.charAt(i);
            if (!(c >= validRangeStart && c <= validRangeStop && Arrays.binarySearch(nonValidInRange, c) < 0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public char charAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSequence subSequence(int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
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
