/**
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
package com.mbed.lwm2m.json;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This class represents a JSON resource array as described in OMA LWM2M
 * specification chapter 6.3.4.
 */
public class JsonResourceArray {

    public static final String CT_APPLICATION_LWM2M_JSON = "application/vnd.oma.lwm2m+json";

    @SerializedName("e")
    private final List<JsonResource> resources;

    @SerializedName("bt")
    private Integer baseTime;

    @SerializedName("bn")
    private String baseName;

    public JsonResourceArray() {
        resources = new ArrayList<>();
    }

    public List<JsonResource> getResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addResources(List<JsonResource> resources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getBaseTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBaseTime(Integer baseTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBaseName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBaseName(String baseName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
