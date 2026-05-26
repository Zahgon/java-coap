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
package org.opencoap.coap.metrics.micrometer;

import com.mbed.coap.packet.CoapRequest;
import com.mbed.coap.packet.CoapResponse;
import com.mbed.coap.utils.Filter;
import com.mbed.coap.utils.Service;
import io.micrometer.core.instrument.Meter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tag;
import io.micrometer.core.instrument.Timer;
import io.micrometer.core.instrument.config.MeterFilter;
import io.micrometer.core.instrument.distribution.DistributionStatisticConfig;
import io.micrometer.core.instrument.logging.LoggingMeterRegistry;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

public class MicrometerMetricsFilter implements Filter.SimpleFilter<CoapRequest, CoapResponse> {

    private final MeterRegistry registry;

    private final String metricName;

    private final Function<String, String> resolveRoute;

    public static MicrometerMetricsFilterBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    MicrometerMetricsFilter(MeterRegistry registry, String metricName, DistributionStatisticConfig distributionStatisticConfig, Function<String, String> resolveRoute) {
        this.registry = registry;
        this.metricName = metricName;
        this.resolveRoute = resolveRoute;
        registry.config().meterFilter(new MeterFilter() {

            @Override
            public DistributionStatisticConfig configure(Meter.Id id, DistributionStatisticConfig config) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    @Override
    public CompletableFuture<CoapResponse> apply(CoapRequest req, Service<CoapRequest, CoapResponse> service) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<Tag> requestTags(CoapRequest req, CoapResponse resp, Throwable err) {
        return Arrays.asList(Tag.of("method", req.getMethod().name()), Tag.of("status", resp != null ? resp.getCode().codeToString() : "n/a"), Tag.of("route", getRoute(req)), Tag.of("throwable", err != null ? err.getClass().getCanonicalName() : "n/a"));
    }

    private String getRoute(CoapRequest req) {
        String uriPath = req.options().getUriPath();
        uriPath = uriPath != null ? uriPath : "/";
        return resolveRoute.apply(uriPath);
    }

    public static class MicrometerMetricsFilterBuilder {

        public String DEFAULT_METRIC_NAME = "coap.server.requests";

        private MeterRegistry registry;

        private String metricName;

        private DistributionStatisticConfig distributionStatisticConfig;

        private Function<String, String> resolveRoute = Function.identity();

        MicrometerMetricsFilterBuilder() {
        }

        public MicrometerMetricsFilterBuilder registry(MeterRegistry registry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MicrometerMetricsFilterBuilder metricName(String metricName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MicrometerMetricsFilterBuilder distributionStatisticConfig(DistributionStatisticConfig distributionStatisticConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MicrometerMetricsFilterBuilder resolveRoute(Function<String, String> resolveRoute) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MicrometerMetricsFilter build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
