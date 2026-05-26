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

import static java.util.Objects.requireNonNull;
import com.mbed.coap.client.CoapClient;
import com.mbed.coap.packet.BlockSize;
import com.mbed.coap.packet.CoapPacket;
import com.mbed.coap.packet.CoapRequest;
import com.mbed.coap.packet.CoapResponse;
import com.mbed.coap.packet.CoapTcpPacketConverter;
import com.mbed.coap.packet.Code;
import com.mbed.coap.packet.SeparateResponse;
import com.mbed.coap.server.block.BlockWiseIncomingFilter;
import com.mbed.coap.server.block.BlockWiseNotificationFilter;
import com.mbed.coap.server.block.BlockWiseOutgoingFilter;
import com.mbed.coap.server.filter.CongestionControlFilter;
import com.mbed.coap.server.messaging.Capabilities;
import com.mbed.coap.server.messaging.CapabilitiesStorage;
import com.mbed.coap.server.messaging.CapabilitiesStorageImpl;
import com.mbed.coap.server.messaging.CoapTcpDispatcher;
import com.mbed.coap.server.messaging.PayloadSizeVerifier;
import com.mbed.coap.server.messaging.TcpExchangeFilter;
import com.mbed.coap.server.observe.NotificationsReceiver;
import com.mbed.coap.server.observe.ObservationsStore;
import com.mbed.coap.transport.CoapTcpTransport;
import com.mbed.coap.transport.LoggingCoapTransport;
import com.mbed.coap.utils.Filter;
import com.mbed.coap.utils.Service;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.function.Function;

public class CoapServerBuilderForTcp {

    private CoapTcpTransport coapTransport;

    private Service<CoapRequest, CoapResponse> route = RouterService.NOT_FOUND_SERVICE;

    //default
    private int maxMessageSize = 1152;

    private CapabilitiesStorage csmStorage;

    //default to 10 MB
    private int maxIncomingBlockTransferSize = 10_000_000;

    private int maxQueueSize = 100;

    private BlockSize blockSize;

    private Filter.SimpleFilter<CoapRequest, CoapResponse> outboundFilter = Filter.identity();

    private Filter.SimpleFilter<CoapRequest, CoapResponse> routeFilter = Filter.identity();

    private NotificationsReceiver notificationsReceiver = NotificationsReceiver.REJECT_ALL;

    private ObservationsStore observationsStore = ObservationsStore.ALWAYS_EMPTY;

    private Boolean isTransportLoggingEnabled = true;

    private Collection<Integer> recognizedCustomOptions = Collections.emptySet();

    CoapServerBuilderForTcp() {
        csmStorage = new CapabilitiesStorageImpl();
    }

    private CapabilitiesStorage capabilities() {
        return csmStorage;
    }

    public final CoapServerBuilderForTcp blockSize(BlockSize blockSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilderForTcp transport(CoapTcpTransport coapTransport) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilderForTcp route(Service<CoapRequest, CoapResponse> route) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilderForTcp route(RouterService.RouteBuilder routeBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilderForTcp routeFilter(Filter.SimpleFilter<CoapRequest, CoapResponse> routeFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilderForTcp csmStorage(CapabilitiesStorage csmStorage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilderForTcp maxMessageSize(int maxMessageSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilderForTcp maxIncomingBlockTransferSize(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilderForTcp queueMaxSize(int maxQueueSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilderForTcp outboundFilter(Filter.SimpleFilter<CoapRequest, CoapResponse> outboundFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilderForTcp notificationsReceiver(NotificationsReceiver notificationsReceiver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilderForTcp observationsStore(ObservationsStore observationsStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServerBuilderForTcp transportLogging(Boolean transportLogging) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the collection of recognized custom critical CoAP option numbers.
     *
     * @param recognizedCustomOptions a collection of integer option numbers to be recognized as custom options
     * @return this builder instance for method chaining
     */
    public CoapServerBuilderForTcp recognizedCustomOptions(Collection<Integer> recognizedCustomOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapClient buildClient(InetSocketAddress target) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapServer build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean hasRoute() {
        return !Objects.equals(route, RouterService.NOT_FOUND_SERVICE);
    }
}
