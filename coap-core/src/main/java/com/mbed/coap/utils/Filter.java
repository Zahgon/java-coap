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
package com.mbed.coap.utils;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import java.util.function.Function;

/*
Filter is a transformer of a 'service' that may intercept and transform inputs and outputs
 */
@FunctionalInterface
public interface Filter<REQ, RES, IN_REQ, IN_RES> extends BiFunction<REQ, Service<IN_REQ, IN_RES>, CompletableFuture<RES>> {

    @Override
    CompletableFuture<RES> apply(REQ request, Service<IN_REQ, IN_RES> service);

    default <REQ2, RES2> Filter<REQ, RES, REQ2, RES2> andThen(Filter<IN_REQ, IN_RES, REQ2, RES2> next) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Filter<REQ, RES, IN_REQ, IN_RES> andThenIf(boolean condition, Filter<IN_REQ, IN_RES, IN_REQ, IN_RES> next) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default <REQ2> Filter<REQ, RES, REQ2, IN_RES> andThenMap(Function<IN_REQ, REQ2> nextFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Service<REQ, RES> then(Service<IN_REQ, IN_RES> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface SimpleFilter<REQ, RES> extends Filter<REQ, RES, REQ, RES> {
    }

    interface UnaryFilter<T> extends Filter<T, T, T, T> {
    }

    static <REQ, RES> SimpleFilter<REQ, RES> identity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <REQ, RES, IN_REQ, IN_RES> Filter<REQ, RES, IN_REQ, IN_RES> of(Function<REQ, IN_REQ> nextFunc, Function<IN_RES, RES> respMapFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
