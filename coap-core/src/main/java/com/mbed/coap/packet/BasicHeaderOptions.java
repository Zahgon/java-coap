/*
 * Copyright (C) 2022-2026 java-coap contributors (https://github.com/open-coap/java-coap)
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

import static com.mbed.coap.packet.PacketUtils.read16;
import static com.mbed.coap.packet.PacketUtils.read8;
import com.mbed.coap.exception.CoapMessageFormatException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Implements CoAP basic header options.
 */
@SuppressWarnings({ "PMD.NPathComplexity", "PMD.CyclomaticComplexity" })
public class BasicHeaderOptions {

    //multiple
    public static final byte IF_MATCH = 1;

    public static final byte URI_HOST = 3;

    //multiple in request
    public static final byte ETAG = 4;

    public static final byte IF_NON_MATCH = 5;

    public static final byte URI_PORT = 7;

    //multiple
    public static final byte LOCATION_PATH = 8;

    //multiple
    public static final byte URI_PATH = 11;

    public static final byte CONTENT_FORMAT = 12;

    public static final byte MAX_AGE = 14;

    //multiple
    public static final byte URI_QUERY = 15;

    //multiple
    public static final byte ACCEPT = 17;

    //multiple
    public static final byte LOCATION_QUERY = 20;

    //not repeatable
    public static final byte PROXY_URI = 35;

    //not repeatable
    public static final byte PROXY_SCHEME = 39;

    public static final byte SIZE1 = 60;

    //
    public static final short DEFAULT_MAX_AGE = 60;

    public static final String DEFAULT_URI_HOST = "";

    //
    private Short contentFormat;

    private Long maxAge;

    private Opaque[] etag;

    private String uriHost;

    private String locationPath;

    private String locationQuery;

    private String uriPath;

    private String uriQuery;

    private Integer accept;

    private Opaque[] ifMatch;

    private Boolean ifNonMatch;

    private String proxyUri;

    private String proxyScheme;

    private Integer uriPort;

    private Integer size1;

    private Map<Integer, RawOption> unrecognizedOptions;

    protected boolean parseOption(int type, Opaque data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns value for given un-recognize option number.
     *
     * @param optNumber option number
     * @return byte array value or null if does not exist
     */
    public Opaque getCustomOption(Integer optNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsUnrecognisedCriticalOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean containsUnrecognisedCriticalOption(final Collection<Integer> customOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isCritical(int optionNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isUnsave(int optionNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasNoCacheKey(int optionNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds header option
     *
     * @param optionNumber option number
     * @param data option value as byte array
     * @return true if header type is a known, false for unknown header option
     */
    public final boolean put(int optionNumber, Opaque data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns list with header options.
     *
     * @return sorted list
     */
    List<RawOption> getRawOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void buildToString(StringBuilder sb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns content format.
     *
     * @return content format
     */
    public Short getContentFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets content format
     *
     * @param contentFormat content format
     */
    public void setContentFormat(Short contentFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Max-age Option indicates the maximum age of the resource for use in
     * cache control in seconds. The option value is represented as a variable
     * length unsigned integer between 8 and 32 bits. A default value of 60
     * seconds is assumed in the absence of this option.
     * <p>
     * When included in a request, Max-age indicates the maximum age of a cached
     * representation of that resource the client will accept. When included in
     * a response, Max-age indicates the maximum time the representation may be
     * cached before it MUST be discarded. This option MUST NOT occur more than
     * once in a header.
     * </p>
     *
     * @return max-age in seconds or null if absent
     */
    public final Long getMaxAge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return max-age in seconds
     */
    public final long getMaxAgeValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The option value is an integer number of seconds between 0 and 2^32-1
     * inclusive (about 136.1 years). A default value of 60 seconds is assumed
     * in the absence of the option in a response.
     *
     * @param maxAge max-age to set in seconds
     */
    public final void setMaxAge(Long maxAge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return first etag from array or null of array is empty
     */
    public final Opaque getEtag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param etag the etag to set
     */
    public final void setEtag(Opaque etag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Opaque[] getEtagArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEtag(Opaque[] etag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the uriAuthority
     */
    public final String getUriAuthority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param uriHost the uriHost to set
     */
    public final void setUriHost(String uriHost) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUriHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the location
     */
    public final String getLocationPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param location the location to set
     */
    public final void setLocationPath(String location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the uriPath
     */
    public final String getUriPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets uri-path. If not null or empty it must start with '/' character.
     *
     * @param uriPath the uriPath to set
     */
    public final void setUriPath(String uriPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the uriQuery
     */
    public String getUriQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param uriQuery the uriQuery to set
     */
    public void setUriQuery(String uriQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAccept(short accept) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAccept(Integer accept) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getAccept() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Opaque[] getIfMatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIfMatch(Opaque[] ifMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getIfNonMatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIfNonMatch(Boolean ifNonMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLocationQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLocationQuery(String locationQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProxyUri(String proxyUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProxyUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProxyScheme(String proxyScheme) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProxyScheme() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getUriPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUriPort(Integer uriPort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getUriQueryMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getSize1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSize1(Integer size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void serialize(OutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void writeOptionHeader(int delta, int len, OutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean deserialize(InputStream inputStream) throws IOException, CoapMessageFormatException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * De-serializes CoAP header options. Returns left stream/data length if PayloadMarker was
     * found or zero if no payload present.
     * If no payload marker found but still data present - CoapMessageException is thrown.
     */
    int deserialize(InputStream is, int availableBytes) throws IOException, CoapMessageFormatException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void duplicate(BasicHeaderOptions opts) {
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
