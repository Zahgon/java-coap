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
package com.mbed.coap.packet;

public enum BlockSize {

    S_16(4, false),
    S_32(5, false),
    S_64(6, false),
    S_128(7, false),
    S_256(8, false),
    S_512(9, false),
    S_1024(10, false),
    S_1024_BERT(10, true);

    byte szx;

    boolean bert;

    BlockSize(int szx, boolean bert) {
        this.szx = (byte) (szx - 4);
        this.bert = bert;
    }

    public int getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int numberOfBlocksPerMessage(int totalSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BlockSize fromRawSzx(byte rawSzx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte toRawSzx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
