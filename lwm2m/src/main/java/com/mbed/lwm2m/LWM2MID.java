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
package com.mbed.lwm2m;

import java.util.Objects;

@SuppressWarnings("PMD.AvoidDollarSigns")
public class LWM2MID implements Comparable<LWM2MID> {

    public static final LWM2MID $0 = LWM2MID.from(0);

    public static final LWM2MID $1 = LWM2MID.from(1);

    public static final LWM2MID $2 = LWM2MID.from(2);

    public static final LWM2MID $3 = LWM2MID.from(3);

    public static final LWM2MID $4 = LWM2MID.from(4);

    public static final LWM2MID $5 = LWM2MID.from(5);

    public static final LWM2MID $6 = LWM2MID.from(6);

    public static final LWM2MID $7 = LWM2MID.from(7);

    public static final LWM2MID $8 = LWM2MID.from(8);

    public static final LWM2MID $9 = LWM2MID.from(9);

    public static final LWM2MID $10 = LWM2MID.from(10);

    public static final LWM2MID $11 = LWM2MID.from(11);

    public static final LWM2MID $12 = LWM2MID.from(12);

    public static final LWM2MID $13 = LWM2MID.from(13);

    public static final LWM2MID $14 = LWM2MID.from(14);

    public static final LWM2MID $15 = LWM2MID.from(15);

    public static final LWM2MID $16 = LWM2MID.from(16);

    private final String stringId;

    private int intId;

    public static LWM2MID create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LWM2MID from(String stringId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LWM2MID from(int intId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LWM2MID(String stringId) {
        this.stringId = stringId;
        try {
            this.intId = Integer.parseInt(stringId);
        } catch (NumberFormatException exception) {
            this.intId = stringId != null ? stringId.hashCode() & 0x08FF : -1;
        }
    }

    public LWM2MID(int intId) {
        this.stringId = String.valueOf(intId);
        this.intId = intId;
    }

    public String stringValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int intValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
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

    @Override
    public int compareTo(LWM2MID that) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
