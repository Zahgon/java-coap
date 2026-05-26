/*
 * Copyright (C) 2022-2023 java-coap contributors (https://github.com/open-coap/java-coap)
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

import static java.util.Collections.unmodifiableList;
import static java.util.Collections.unmodifiableMap;
import com.mbed.coap.packet.CoapRequest;
import com.mbed.coap.packet.CoapResponse;
import com.mbed.coap.packet.Method;
import com.mbed.coap.utils.Filter;
import com.mbed.coap.utils.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class RouterService implements Service<CoapRequest, CoapResponse> {

    private final Map<RequestMatcher, Service<CoapRequest, CoapResponse>> handlers;

    private final List<Entry<RequestMatcher, Service<CoapRequest, CoapResponse>>> prefixedHandlers;

    public final Service<CoapRequest, CoapResponse> defaultHandler;

    public final static Service<CoapRequest, CoapResponse> NOT_FOUND_SERVICE = request -> CoapResponse.notFound().toFuture();

    public static RouteBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RouterService(Map<RequestMatcher, Service<CoapRequest, CoapResponse>> handlers, Service<CoapRequest, CoapResponse> defaultHandler) {
        this.handlers = unmodifiableMap(handlers.entrySet().stream().filter(entry -> !entry.getKey().isPrefixed()).collect(Collectors.toMap(Entry::getKey, Entry::getValue)));
        this.prefixedHandlers = unmodifiableList(handlers.entrySet().stream().filter(entry -> entry.getKey().isPrefixed()).collect(Collectors.toList()));
        this.defaultHandler = defaultHandler;
    }

    @Override
    public CompletableFuture<CoapResponse> apply(CoapRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Service<CoapRequest, CoapResponse> findHandler(RequestMatcher requestMatcher) {
        Service<CoapRequest, CoapResponse> nextService;
        nextService = handlers.get(requestMatcher.withAnyMethod());
        if (nextService != null) {
            return nextService;
        }
        for (Entry<RequestMatcher, Service<CoapRequest, CoapResponse>> e : prefixedHandlers) {
            if (e.getKey().matches(requestMatcher)) {
                return e.getValue();
            }
        }
        return defaultHandler;
    }

    public static class RouteBuilder {

        private final Map<RequestMatcher, Service<CoapRequest, CoapResponse>> handlers = new HashMap<>();

        public Service<CoapRequest, CoapResponse> defaultHandler = NOT_FOUND_SERVICE;

        private Filter<CoapRequest, CoapResponse, CoapRequest, CoapResponse> filter = Filter.identity();

        public RouteBuilder get(String uriPath, Service<CoapRequest, CoapResponse> service) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RouteBuilder post(String uriPath, Service<CoapRequest, CoapResponse> service) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RouteBuilder put(String uriPath, Service<CoapRequest, CoapResponse> service) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RouteBuilder delete(String uriPath, Service<CoapRequest, CoapResponse> service) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RouteBuilder fetch(String uriPath, Service<CoapRequest, CoapResponse> service) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RouteBuilder patch(String uriPath, Service<CoapRequest, CoapResponse> service) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RouteBuilder iPatch(String uriPath, Service<CoapRequest, CoapResponse> service) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RouteBuilder any(String uriPath, Service<CoapRequest, CoapResponse> service) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private RouteBuilder add(Method method, String uriPath, Service<CoapRequest, CoapResponse> service) {
            handlers.put(new RequestMatcher(method, uriPath), filter.then(service));
            return this;
        }

        public RouteBuilder defaultHandler(Service<CoapRequest, CoapResponse> defaultHandler) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RouteBuilder mergeRoutes(RouteBuilder otherBuilder) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RouteBuilder filter(Filter<CoapRequest, CoapResponse, CoapRequest, CoapResponse> wrapperFilterProducer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Service<CoapRequest, CoapResponse> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RequestMatcher {

        final Method method;

        final String uriPath;

        private transient final boolean isPrefixed;

        RequestMatcher(Method method, String uriPath) {
            this.method = method;
            if (uriPath == null) {
                this.isPrefixed = false;
                this.uriPath = "/";
            } else {
                this.isPrefixed = uriPath.endsWith("*");
                if (isPrefixed) {
                    this.uriPath = uriPath.substring(0, uriPath.length() - 1);
                } else {
                    this.uriPath = uriPath;
                }
            }
        }

        public boolean isPrefixed() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean matches(RequestMatcher other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RequestMatcher withAnyMethod() {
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
}
