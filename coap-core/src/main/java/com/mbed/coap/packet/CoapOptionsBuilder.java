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
package com.mbed.coap.packet;

import java.time.Duration;
import java.util.function.Consumer;
import java.util.function.Function;

public class CoapOptionsBuilder {

    private final HeaderOptions options;

    public static CoapOptionsBuilder options() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoapOptionsBuilder from(HeaderOptions options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CoapOptionsBuilder(HeaderOptions options) {
        this.options = options;
    }

    public HeaderOptions build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder observe(Integer observe) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder unsetObserve() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder etag(Opaque etag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder etag(Opaque... etag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder contentFormat(Short contentFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder maxAge(int maxAge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder block2Res(BlockOption block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder block2Res(int blockNr, BlockSize blockSize, boolean more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder unsetBlock2Res() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder unsetBlock1Req() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder size2Res(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder unsetSize2Res() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder unsetCorrelationTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder unsetCustom(int optionNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder block1Req(BlockOption block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder ifNull(Function<HeaderOptions, Object> predicate, Consumer<CoapOptionsBuilder> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder block1Req(int blockNr, BlockSize blockSize, boolean more) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder maxAge(Duration maxAge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder locationPath(String locationPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder size1(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder uriPath(String uriPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder accept(Short accept) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder custom(int optionNumber, Opaque data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder proxyUri(String proxyUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder host(String uriHost) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder query(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder query(String name, String val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder ifMatch(Opaque etag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder locationQuery(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder ifNonMatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder proxyScheme(String scheme) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder echo(Opaque echo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder requestTag(Opaque requestTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapOptionsBuilder correlationTag(String correlationTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
