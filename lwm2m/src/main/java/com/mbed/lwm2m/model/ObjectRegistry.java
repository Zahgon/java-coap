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
package com.mbed.lwm2m.model;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ObjectRegistry {

    private static final String LWM2M_OBJECTS_JSON = "lwm2m-objects.json";

    @SerializedName("lwm2m-objects")
    private List<ObjectModel> objects;

    private Map<String, ObjectModel> objectMap;

    public static ObjectRegistry createObjectRegistry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectRegistry createObjectRegistry(Reader reader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ObjectRegistry() {
        objectMap = new ConcurrentHashMap<>();
    }

    public ObjectRegistry(List<ObjectModel> objects) {
        this();
        this.objects = objects;
        buildObjectMap();
    }

    public void addObjectModels(List<ObjectModel> models) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ObjectModel> getObjectModels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns OMA resource type for given uri path. If could not find then
     * null.
     *
     * @param uriPath
     * @return OMA resource type
     * @throws InvalidResourceURIException
     */
    public Type getOmaResourceType(String uriPath) throws InvalidResourceURIException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectModel getObjectModel(String id) throws NotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int indexOf(ObjectModel object) {
        for (int index = 0; index < objects.size(); index++) {
            if (objects.get(index).getObjectID().equals(object.getObjectID())) {
                return index;
            }
        }
        return -1;
    }

    private ObjectRegistry buildObjectMap() {
        for (ObjectModel object : objects) {
            objectMap.put(object.getObjectID(), object);
            object.buildResourceMap();
        }
        return this;
    }
}
