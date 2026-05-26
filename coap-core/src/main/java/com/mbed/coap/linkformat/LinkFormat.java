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

import static com.mbed.coap.utils.Validations.require;
import java.io.Serializable;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Implements CoRE Link Format defined in RFC 6690
 *
 * @see <a
 * href="http://tools.ietf.org/rfc/rfc6690.txt">http://tools.ietf.org/rfc/rfc6690.txt</a>
 */
public class LinkFormat implements Serializable {

    private static final long serialVersionUID = 100003L;

    private String uri;

    private final Map<String, Object> params = new HashMap<>();

    //
    //--- RFC 6690 ---
    static final String LINK_RESOURCE_TYPE = "rt";

    static final String LINK_INTERFACE_DESCRIPTION = "if";

    static final String LINK_MAXIMUM_SIZE = "sz";

    static final String LINK_RELATIONS = "rel";

    static final String LINK_ANCHOR = "anchor";

    static final String LINK_REV = "rev";

    static final String LINK_HREFLANG = "hreflang";

    static final String LINK_MEDIA = "media";

    static final String LINK_TITLE = "title";

    static final String LINK_TYPE = "type";

    //
    //--- RFC 7252 ---
    static final String LINK_CONTENT_TYPE = "ct";

    //--- draft-ietf-core-observe-08 ---
    static final String LINK_OBSERVABLE = "obs";

    //no ietf spec
    static final String LINK_AUTO_OBSERVABLE = "aobs";

    //draft-shelby-core-resource-directory-04
    static final String LINK_RESOURCE_INSTANCE = "ins";

    static final String LINK_EXPORT = "exp";

    static void parseParam(LinkFormat lf, String paramName, String paramValue) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void parse(String paramName, LinkFormat lf, CharSequence val) throws ParseException, NumberFormatException {
        if (LINK_MAXIMUM_SIZE.equals(paramName)) {
            lf.setMaximumSize(Integer.parseInt(val.toString()));
        } else if (LINK_CONTENT_TYPE.equals(paramName)) {
            lf.setContentType(Short.parseShort(val.toString().split(" ")[0]));
        } else if (LINK_HREFLANG.equals(paramName)) {
            lf.setHRefLang(((PToken) val).toString());
        } else if (LINK_RELATIONS.equals(paramName)) {
            lf.set(LINK_RELATIONS, (String) val);
        } else if (LINK_TITLE.equals(paramName)) {
            require(val instanceof String);
            lf.setTitle(val.toString());
        } else if (LINK_ANCHOR.equals(paramName)) {
            require(val instanceof String);
            lf.setAnchor(val.toString());
        } else if (LINK_REV.equals(paramName)) {
            require(val instanceof String);
            lf.set(LINK_REV, val.toString());
        } else if (LINK_RESOURCE_TYPE.equals(paramName)) {
            require(val instanceof String);
            lf.set(LINK_RESOURCE_TYPE, val.toString());
        } else if (LINK_INTERFACE_DESCRIPTION.equals(paramName)) {
            require(val instanceof String);
            lf.set(LINK_INTERFACE_DESCRIPTION, val.toString());
        } else if (LINK_OBSERVABLE.equals(paramName)) {
            require(val == null);
            lf.setObservable(Boolean.TRUE);
        } else if (LINK_MEDIA.equals(paramName)) {
            //expects quoted or ptoken
            lf.setMedia(val.toString());
        } else if (LINK_TYPE.equals(paramName)) {
            //expects quoted or ptoken
            lf.setType(val.toString());
        } else if (LINK_RESOURCE_INSTANCE.equals(paramName)) {
            require(val instanceof String);
            lf.setResourceInstance(val.toString());
        } else if (LINK_EXPORT.equals(paramName)) {
            if (val != null) {
                throw new ParseException("Parameter 'exp' is a flag, not expected value", 0);
            }
            lf.setExport(Boolean.TRUE);
        } else {
            //custom (link-extension)
            if (val == null) {
                lf.set(paramName, Boolean.TRUE);
            } else if (val instanceof PToken) {
                lf.set(paramName, (PToken) val);
            } else {
                lf.set(paramName, (String) val);
            }
        }
    }

    LinkFormat() {
        // nothing to initialize
    }

    public LinkFormat(String uri) {
        this.uri = uri;
    }

    /**
     * Sets custom link attribute with text value
     *
     * @param parameterName parameter name
     * @param parameterValue parameter value
     */
    public void set(String parameterName, String parameterValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets link parameter with its value.
     *
     * @param parameterName link parameter name
     * @param parameterValue value as ptoken
     */
    public void set(String parameterName, PToken parameterValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets custom link attribute with number value
     *
     * @param parameterName parameter name
     * @param parameterValue value
     */
    public void set(String parameterName, Integer parameterValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets custom link attribute with boolean type of value
     *
     * @param parameterName parameter name
     * @param parameterValue value
     */
    public void set(String parameterName, Boolean parameterValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets link parameter with value of relation types.
     *
     * @param parameterName parameter name
     * @param parameterValue array of values
     * @throws IllegalArgumentException when contains illegal characters
     */
    public void set(String parameterName, String... parameterValue) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets resource types parameter.
     *
     * @param resourceTypes array with resource type values
     * @throws IllegalArgumentException when contains illegal characters
     */
    public void setResourceType(String... resourceTypes) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaximumSize(Integer val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaximumSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContentType(Short val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets interface description parameter.
     *
     * @param ifArr array of interface descriptions
     * @throws IllegalArgumentException when contains illegal characters
     */
    public void setInterfaceDescription(String... ifArr) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setObservable(Boolean val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOAutobservable(Boolean val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getObservable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResourceInstance(String val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExport(Boolean val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets link relations
     *
     * @param relations array with relations data
     * @throws IllegalArgumentException when contains illegal characters
     */
    public void setRelations(String... relations) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns array with link relations
     *
     * @return array with link relations or null if does not exist
     */
    public String[] getRelations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets anchor parameter. This is used to describe a relationship between
     * two resources.
     *
     * @param anchor anchor parameter value
     */
    public void setAnchor(String anchor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns anchor parameter
     *
     * @return anchor parameter value or null if does not exist
     */
    public String getAnchor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets rev parameter.
     *
     * @param revArr rev parameter value
     * @throws IllegalArgumentException when contains illegal characters
     */
    public void setRev(String... revArr) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getRev() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHRefLang(String hreflangValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getHRefLang() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMedia(String media) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMedia() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTitle(String title) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void buildToString(StringBuilder sb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getParam(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Short getParamShort(String name) {
        Object val = params.get(name);
        if (val != null) {
            if (val instanceof Short) {
                return (Short) val;
            }
            try {
                return Short.parseShort(val.toString().split(" ")[0]);
            } catch (NumberFormatException ex) {
                return null;
            }
        }
        return null;
    }

    private Integer getParamInt(String name) {
        Object val = params.get(name);
        if (val instanceof Integer) {
            return (Integer) val;
        }
        return null;
    }

    private boolean getParamBoolean(String name) {
        return params.get(name) != null;
    }

    public String[] getParamRelationTypes(String paramName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the uri
     */
    public String getUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isObservable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Interface description 'if' attribute.
     *
     * <p>
     * The interface description attribute is used to provide a name, URI or URN
     * indicating a specific interface definition used to interact with the
     * target resource. One can think of this as describing verbs usable on a
     * resource. The interface description attribute is meant to describe the
     * generic REST interface to interact with a resource or a set of resources.
     * </p>
     *
     * @return array with interface description
     */
    public String[] getInterfaceDescriptionArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns first occurrence of interface description or null if is empty.
     *
     * @return interface description or null if does not exist
     */
    public String getInterfaceDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the Resource Type 'rt' attribute. It is used to assign an
     * application-specific semantic type to a resource. Multiple Resource Types
     * MAY be included in the value of this parameter
     * <p>
     * The Resource Type attribute is not meant to be used to assign a
     * human-readable name to a resource. The "title" attribute defined in
     * [RFC5988] is meant for that purpose.
     * </p>
     *
     * @return array with resource types
     */
    public String[] getResourceTypeArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns first occurrence of resource type or null if is empty.
     *
     * @return resource type or null if does not exist
     */
    public String getResourceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Content-type code 'ct' attribute
     * <p>
     * The Content-type code "ct" attribute provides a hint about the Internet
     * media type this resource returns. Note that this is only a hint, and does
     * not override the Content-type Option of a CoAP response obtained by
     * actually following the link. The value is in the CoAP identifier code
     * format as a decimal ASCII integer [I-D.ietf-core-coap]. For example
     * application/xml would be indicated as "ct=41". If no Content-type code
     * attribute is present then nothing about the type can be assumed. The
     * Content-type code attribute MUST NOT appear more than once in a link.
     * </p>
     * Alternatively, the "type" attribute MAY be used to indicate an Internet
     * media type as a quoted-string [RFC5988]. It is not however expected that
     * constrained implementations are able to parse quoted- string Content-type
     * values. A link MAY include either a ct attribute or a type attribute, but
     * MUST NOT include both.
     *
     * @return Content type
     */
    public Short getContentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Maximum size estimate 'sz' attribute
     * <p>
     * The maximum size estimate attribute "sz" gives an indication of the
     * maximum size of the resource indicated by the target URI. This attribute
     * is not expected to be included for small resources that can comfortably
     * by carried in a single Maximum Transmission Unit (MTU), but SHOULD be
     * included for resources larger than that. The maximum size estimate
     * attribute MUST NOT appear more than once in a link.
     * </p>
     *
     * @return Maximum size estimate
     */
    public Integer getMaxSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResourceInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUri(String uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
