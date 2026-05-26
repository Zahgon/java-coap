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
package com.mbed.coap.linkformat;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class LinkFormatBuilder {

    public static String toString(Collection<LinkFormat> links) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses link value list.
     *
     * @param linkValueList textual representation of link value list
     * @return array of link format
     * @throws ParseException when link is malformed
     */
    public static LinkFormat[] parseList(String linkValueList) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses link value list.
     *
     * @param linkValueList textual representation of link value list
     * @return list with parsed link value objects
     * @throws ParseException when link is malformed
     */
    public static List<LinkFormat> parseLinkAsList(String linkValueList) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses single line of link value
     *
     * @param ln link value text representation
     * @return LinkFormat parsed object
     * @throws ParseException when link is malformed
     */
    public static LinkFormat parse(String ln) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<LinkFormat> filter(List<LinkFormat> list, Map<String, String> queryFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isAccepted(Map<String, String> queryFilter, LinkFormat lf) {
        for (Map.Entry<String, String> entry : queryFilter.entrySet()) {
            String val = entry.getValue();
            String key = entry.getKey();
            if (!filter(key, lf, val)) {
                return false;
            }
        }
        return true;
    }

    private static boolean filter(String key, LinkFormat lf, String val) {
        if (key.equals(LinkFormat.LINK_RELATIONS) || key.equals(LinkFormat.LINK_REV) || key.equals(LinkFormat.LINK_RESOURCE_TYPE) || key.equals(LinkFormat.LINK_INTERFACE_DESCRIPTION) || key.equals(LinkFormat.LINK_CONTENT_TYPE)) {
            //for parameters with multiple values ('relation-types')
            String[] paramVals = lf.getParamRelationTypes(key);
            return hasMatch(val, paramVals);
        } else if (key.equals(LinkFormat.LINK_OBSERVABLE) || key.equals(LinkFormat.LINK_EXPORT)) {
            //for flag parameters
            return lf.getParam(key) != null;
        } else if ("href".equals(key)) {
            return hasMatch(val, lf.getUri());
        } else {
            return hasMatch(val, lf.getParam(key));
        }
    }

    private static boolean hasMatch(String queryVal, String... paramVals) {
        if (paramVals == null || paramVals.length == 0 || paramVals[0] == null) {
            return false;
        }
        if (queryVal.endsWith("*")) {
            String query = queryVal.substring(0, queryVal.length() - 1);
            for (String p : paramVals) {
                if (p.startsWith(query)) {
                    return true;
                }
            }
        } else {
            for (String p : paramVals) {
                if (p.equals(queryVal)) {
                    return true;
                }
            }
        }
        return false;
    }
}
