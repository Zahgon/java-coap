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

import java.io.Serializable;
import java.util.Objects;

/**
 * This class implements RFC7959 (Block-Wise Transfers in the Constrained Application Protocol)
 */
public final class BlockOption implements Serializable {

    private final int blockNr;

    private final boolean more;

    private final BlockSize blockSize;

    public BlockOption(int blockNr, BlockSize blockSize, boolean more) {
        this.blockNr = blockNr;
        this.blockSize = Objects.requireNonNull(blockSize);
        this.more = more;
    }

    public BlockOption(Opaque raw) {
        int bl = raw.toInt();
        blockNr = bl >> 4;
        more = (bl & 0x8) != 0;
        byte szx = (byte) (bl & 0x07);
        blockSize = BlockSize.fromRawSzx(szx);
    }

    public Opaque toBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the blockNr
     */
    public int getNr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BlockSize getBlockSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the size
     */
    public int getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasMore() {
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
}
