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
package com.mbed.lwm2m.model;

import com.google.gson.annotations.SerializedName;

public class ResourceModel implements ResourceValidator {

    @SerializedName("resource-id")
    private final String resourceID;

    @SerializedName("resource-name")
    private final String resourceName;

    private final String operations;

    private final Instances instances;

    private final Type type;

    private final String range;

    private final String description;

    private ResourceValidator validator;

    public ResourceModel(String resourceID, String resourceName, String operations, Instances instances, Type type, String range, String description) {
        this.resourceID = resourceID;
        this.resourceName = resourceName;
        this.operations = operations;
        this.instances = instances;
        this.type = type;
        this.range = range;
        this.description = description;
    }

    public String getResourceID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResourceName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOperations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReadable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWriteable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isExecutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Instances getInstances() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRange() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isValid(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isValid(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isValid(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("PMD.AvoidSynchronizedAtMethodLevel")
    private synchronized ResourceValidator getValidator() {
        if (validator == null) {
            switch(type) {
                case STRING:
                    validator = StringResourceValidator.createResourceValidator(range);
                    break;
                case INTEGER:
                    validator = IntegerResourceValidator.createResourceValidator(range);
                    break;
                case FLOAT:
                    break;
                case BOOLEAN:
                    validator = IntegerResourceValidator.createResourceValidator("[0,1]");
                    break;
                case OPAQUE:
                    validator = OpaqueResourceValidator.createResourceValidator(range);
                    break;
                case TIME:
                    validator = IntegerResourceValidator.createResourceValidator("[0-]");
                    break;
                case EXECUTABLE:
                    validator = new DefaultResourceValidator(false);
                    break;
                default:
            }
        }
        return validator;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
