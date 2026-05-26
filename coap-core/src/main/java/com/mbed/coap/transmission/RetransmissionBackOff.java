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
package com.mbed.coap.transmission;

import static com.mbed.coap.utils.Validations.require;
import com.mbed.coap.CoapConstants;
import java.time.Duration;
import java.util.Random;

@FunctionalInterface
public interface RetransmissionBackOff {

    /**
     * Calculates wait interval for an attempt counter. Note that first
     * attempt starts with value: 1
     *
     * @param attempt attempt counter
     * @return interval in milliseconds
     */
    Duration next(int attempt);

    static RetransmissionBackOff ofFixed(Duration interval, int maxAttempts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RetransmissionBackOff ofFixed(Duration interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RetransmissionBackOff ofExponential(Duration first, int maxAttempts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RetransmissionBackOff ofExponential(Duration first, int maxAttempts, float randomFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RetransmissionBackOff ofDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
