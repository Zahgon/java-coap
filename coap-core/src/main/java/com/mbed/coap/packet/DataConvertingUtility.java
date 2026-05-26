/*
 * Copyright (C) 2022-2023 java-coap contributors (https://github.com/open-coap/java-coap)
 * Copyright (C) 2011-2021 ARM Limited. All rights reserved.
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

import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class that provides static helper methods for creating and parsing CoAP packet
 */
public final class DataConvertingUtility {

    private DataConvertingUtility() {
        //keep private
    }

    /**
     * Splits string with given character. Unlike String.split(..) this method
     * does not remove empty elements.
     *
     * @param val text to be split
     * @param ch splitting character
     */
    static String[] split(String val, char ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, String> parseUriQuery(String uriQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, List<String>> parseUriQueryMult(String uriQuery) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Opaque[] extendOption(Opaque[] orig, Opaque extend) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String extendOption(String orig, Opaque extend, String delimiter, boolean startWithDelimiter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
