/*
 * Copyright (C) 2022-2023 java-coap contributors (https://github.com/open-coap/java-coap)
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
package com.mbed.lwm2m;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Deprecated
public class LWM2MObjectInstance {

    private final LWM2MID id;

    private final List<LWM2MResource> resources;

    public LWM2MObjectInstance(LWM2MID id, List<LWM2MResource> resources) {
        this.id = Objects.requireNonNull(id);
        this.resources = new ArrayList<>(resources);
    }

    public LWM2MObjectInstance(LWM2MID id, LWM2MResource... resources) {
        this(id, Arrays.asList(resources));
    }

    public LWM2MObjectInstance(List<LWM2MResource> resources) {
        this(new LWM2MID(null), resources);
    }

    public LWM2MObjectInstance(LWM2MResource... resources) {
        this(Arrays.asList(resources));
    }

    public LWM2MID getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<LWM2MResource> getResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LWM2MResource getResource(LWM2MID id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addResource(LWM2MResource newResource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addResources(List<LWM2MResource> newResources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
