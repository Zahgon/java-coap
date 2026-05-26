/*
 * Copyright (C) 2022-2025 java-coap contributors (https://github.com/open-coap/java-coap)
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
package com.mbed.coap.server;

import static com.mbed.coap.transport.TransportContext.RESPONSE_TIMEOUT;
import static com.mbed.coap.utils.Timer.toTimer;
import static com.mbed.coap.utils.Validations.require;
import static java.util.Objects.requireNonNull;
import static java.util.stream.Collectors.toList;
import com.mbed.coap.client.CoapClient;
import com.mbed.coap.packet.BlockSize;
import com.mbed.coap.packet.CoapPacket;
import com.mbed.coap.packet.CoapRequest;
import com.mbed.coap.packet.CoapResponse;
import com.mbed.coap.packet.SeparateResponse;
import com.mbed.coap.server.block.BlockWiseIncomingFilter;
import com.mbed.coap.server.block.BlockWiseNotificationFilter;
import com.mbed.coap.server.block.BlockWiseOutgoingFilter;
import com.mbed.coap.server.filter.CongestionControlFilter;
import com.mbed.coap.server.filter.EchoFilter;
import com.mbed.coap.server.filter.ResponseTimeoutFilter;
import com.mbed.coap.server.messaging.Capabilities;
import com.mbed.coap.server.messaging.CapabilitiesResolver;
import com.mbed.coap.server.messaging.CoapDispatcher;
import com.mbed.coap.server.messaging.CoapRequestConverter;
import com.mbed.coap.server.messaging.DuplicateDetector;
import com.mbed.coap.server.messaging.ExchangeFilter;
import com.mbed.coap.server.messaging.MessageIdSupplier;
import com.mbed.coap.server.messaging.MessageIdSupplierImpl;
import com.mbed.coap.server.messaging.ObservationMapper;
import com.mbed.coap.server.messaging.PiggybackedExchangeFilter;
import com.mbed.coap.server.messaging.RequestTagSupplier;
import com.mbed.coap.server.messaging.RetransmissionFilter;
import com.mbed.coap.server.observe.NotificationsReceiver;
import com.mbed.coap.server.observe.ObservationsStore;
import com.mbed.coap.transmission.RetransmissionBackOff;
import com.mbed.coap.transport.CoapTransport;
import com.mbed.coap.transport.LoggingCoapTransport;
import com.mbed.coap.utils.Filter;
import com.mbed.coap.utils.Service;
import com.mbed.coap.utils.Timer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.time.Duration;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Supplier;
import java.util.stream.Stream;

public final class CoapServerBuilder {

    //2 minutes
    private static final long DELAYED_TRANSACTION_TIMEOUT_MS = 120000;

    private Supplier<CoapTransport> coapTransport;

    private int duplicationMaxSize = 10000;

    private PutOnlyMap<CoapRequestId, CoapPacket> duplicateDetectionCache;

    private ScheduledExecutorService scheduledExecutorService;

    private MessageIdSupplier midSupplier = new MessageIdSupplierImpl();

    private Duration responseTimeout = Duration.ofMillis(DELAYED_TRANSACTION_TIMEOUT_MS);

    private DuplicatedCoapMessageCallback duplicatedCoapMessageCallback = DuplicatedCoapMessageCallback.NULL;

    private RetransmissionBackOff retransmissionBackOff = RetransmissionBackOff.ofDefault();

    //default to 10 MB
    private int maxIncomingBlockTransferSize = 10_000_000;

    private BlockSize blockSize;

    //default
    private int maxMessageSize = 1152;

    private Service<CoapRequest, CoapResponse> route = RouterService.NOT_FOUND_SERVICE;

    private int maxQueueSize = 100;

    private Filter<CoapRequest, CoapResponse, CoapRequest, CoapResponse> outboundFilter = Filter.identity();

    private Filter<CoapRequest, CoapResponse, CoapRequest, CoapResponse> routeFilter = Filter.identity();

    private Filter<CoapRequest, CoapResponse, CoapRequest, CoapResponse> inboundRequestFilter = Filter.identity();

    private NotificationsReceiver notificationsReceiver = NotificationsReceiver.REJECT_ALL;

    private ObservationsStore observationStore = ObservationsStore.ALWAYS_EMPTY;

    private RequestTagSupplier requestTagSupplier = RequestTagSupplier.createSequential();

    private boolean isTransportLoggingEnabled = true;

    private Collection<Integer> recognizedCustomOptions = Collections.emptySet();

    CoapServerBuilder() {
    }

    public CoapServerBuilder blockSize(BlockSize blockSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder transport(CoapTransport coapTransport) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder transport(Supplier<CoapTransport> coapTransport) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder route(Service<CoapRequest, CoapResponse> route) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder route(RouterService.RouteBuilder routeBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder routeFilter(Filter<CoapRequest, CoapResponse, CoapRequest, CoapResponse> routeFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder inboundRequestFilter(Filter<CoapRequest, CoapResponse, CoapRequest, CoapResponse> inboundRequestFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder outboundFilter(Filter<CoapRequest, CoapResponse, CoapRequest, CoapResponse> outboundFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder notificationsReceiver(NotificationsReceiver notificationsReceiver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder observationsStore(ObservationsStore observationsStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder maxMessageSize(int maxMessageSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder maxIncomingBlockTransferSize(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private PutOnlyMap<CoapRequestId, CoapPacket> getOrCreateDuplicateDetectorCache(ScheduledExecutorService scheduledExecutorService) {
        if (duplicateDetectionCache != null) {
            return duplicateDetectionCache;
        }
        return new DefaultDuplicateDetectorCache("Default cache", duplicationMaxSize, scheduledExecutorService);
    }

    private CapabilitiesResolver capabilities() {
        Capabilities defaultCapability;
        if (blockSize != null) {
            defaultCapability = new Capabilities(blockSize.getSize() + 1, true, requestTagSupplier);
        } else {
            defaultCapability = new Capabilities(maxMessageSize, false, requestTagSupplier);
        }
        return __ -> defaultCapability;
    }

    public CoapServerBuilder executor(ScheduledExecutorService scheduledExecutorService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder midSupplier(MessageIdSupplier midSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder retransmission(RetransmissionBackOff retransmissionBackOff) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder responseTimeout(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder duplicatedCoapMessageCallback(DuplicatedCoapMessageCallback duplicatedCallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder queueMaxSize(int maxQueueSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder duplicateMsgCacheSize(int duplicationMaxSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder duplicateMessageDetectorCache(PutOnlyMap<CoapRequestId, CoapPacket> duplicateDetectionCache) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder noDuplicateCheck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder requestTagSupplier(RequestTagSupplier requestTagSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilder transportLogging(boolean isTransportLoggingEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the collection of recognized custom critical CoAP option numbers.
     *
     * @param recognizedCustomOptions a collection of integer option numbers to be recognized as custom options
     * @return this builder instance for method chaining
     */
    public CoapServerBuilder recognizedCustomOptions(Collection<Integer> recognizedCustomOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServer build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapClient buildClient(InetSocketAddress target) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerGroup buildGroup(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
