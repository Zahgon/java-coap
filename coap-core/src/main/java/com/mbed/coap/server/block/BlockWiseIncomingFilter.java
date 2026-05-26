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
package com.mbed.coap.server.block;

import static com.mbed.coap.packet.CoapResponse.coapResponse;
import static com.mbed.coap.utils.FutureHelpers.failedFuture;
import com.mbed.coap.exception.CoapCodeException;
import com.mbed.coap.packet.BlockOption;
import com.mbed.coap.packet.BlockSize;
import com.mbed.coap.packet.CoapRequest;
import com.mbed.coap.packet.CoapResponse;
import com.mbed.coap.packet.Code;
import com.mbed.coap.packet.Opaque;
import com.mbed.coap.server.messaging.CapabilitiesResolver;
import com.mbed.coap.utils.Filter;
import com.mbed.coap.utils.Service;
import java.net.InetSocketAddress;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BlockWiseIncomingFilter implements Filter.SimpleFilter<CoapRequest, CoapResponse> {

    private static final Logger LOGGER = LoggerFactory.getLogger(BlockWiseIncomingFilter.class.getName());

    private final Map<BlockRequestId, BlockWiseIncomingTransaction> blockReqMap = new ConcurrentHashMap<>();

    private final CapabilitiesResolver capabilities;

    private final int maxIncomingBlockTransferSize;

    public BlockWiseIncomingFilter(CapabilitiesResolver capabilities, int maxIncomingBlockTransferSize) {
        this.capabilities = capabilities;
        this.maxIncomingBlockTransferSize = maxIncomingBlockTransferSize;
    }

    @Override
    public CompletableFuture<CoapResponse> apply(CoapRequest request, Service<CoapRequest, CoapResponse> service) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private BlockSize agreedBlockSize(InetSocketAddress address) {
        return capabilities.getOrDefault(address).getBlockSize();
    }

    private void removeBlockRequest(BlockRequestId blockRequestId) {
        blockReqMap.remove(blockRequestId);
    }

    public CoapResponse adjustPayloadSize(CoapRequest req, CoapResponse resp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CoapResponse updateBlockResponse(final BlockOption block2Response, final CoapRequest req, final CoapResponse resp) {
        BlockOption block2Res = block2Response;
        int blFrom = block2Res.getNr() * block2Res.getSize();
        int maxMessageSize = !block2Res.isBert() ? block2Res.getSize() : capabilities.getOrDefault(req.getPeerAddress()).getMaxOutboundPayloadSize();
        int blTo = blFrom + maxMessageSize;
        if (blTo + 1 >= resp.getPayload().size()) {
            blTo = resp.getPayload().size();
            block2Res = new BlockOption(block2Res.getNr(), block2Res.getBlockSize(), false);
        } else {
            block2Res = new BlockOption(block2Res.getNr(), block2Res.getBlockSize(), true);
        }
        int newLength = blTo - blFrom;
        if (newLength < 0) {
            newLength = 0;
        }
        // reply with payload size only in first block
        // see https://tools.ietf.org/html/draft-ietf-core-block-18#section-4 , Implementation notes
        if (req.options().getSize2Res() != null && block2Res.getNr() == 0) {
            resp.options().setSize2Res(resp.getPayload().size());
        }
        Opaque blockPayload = resp.getPayload().slice(blFrom, newLength);
        resp.options().setBlock2Res(block2Res);
        return resp.withPayload(blockPayload);
    }
}
