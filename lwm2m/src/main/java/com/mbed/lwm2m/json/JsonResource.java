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
import com.mbed.lwm2m.LWM2MResourceType;

public class JsonResource {

    @SerializedName("n")
    private final String name;

    @SerializedName("sv")
    private String stringValue;

    @SerializedName("v")
    private Number numericalValue;

    @SerializedName("bv")
    private Boolean booleanValue;

    @SerializedName("t")
    private Integer time;

    @SerializedName("ov")
    private String objectLinkValue;

    private JsonResource(String name) {
        this.name = name;
    }

    public JsonResource(String name, String stringValue) {
        this(name);
        this.stringValue = stringValue;
    }

    public JsonResource(String name, Number numericalValue) {
        this(name);
        this.numericalValue = numericalValue;
    }

    public JsonResource(String name, Boolean booleanValue) {
        this(name);
        this.booleanValue = booleanValue;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getStringValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Number getNumericalValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getBooleanValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getObjectLinkValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTime(Integer time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LWM2MResourceType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
