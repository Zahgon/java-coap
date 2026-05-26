/*
 * Copyright (C) 2022-2024 java-coap contributors (https://github.com/open-coap/java-coap)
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

import static com.mbed.coap.transport.TransportContext.NON_CONFIRMABLE;
import com.mbed.coap.transport.TransportContext;
import java.net.InetSocketAddress;
import java.util.Objects;

/**
 * This class encode and decode CoAP messages based on RFC 7252 document
 */
public class CoapPacket {

    private MessageType messageType = MessageType.Confirmable;

    private int messageId;

    private Code code;

    private Method method;

    private Opaque payload = Opaque.EMPTY;

    private final InetSocketAddress remoteAddress;

    private HeaderOptions options = new HeaderOptions();

    private Opaque token = Opaque.EMPTY;

    private TransportContext transportContext = TransportContext.EMPTY;

    /**
     * CoAP packet constructor.
     *
     * @param remoteAddress remote address
     */
    public CoapPacket(InetSocketAddress remoteAddress) {
        this.remoteAddress = remoteAddress;
    }

    /**
     * Constructs CoAP response.
     *
     * @param code response code
     * @param messageType message type
     * @param otherEndAddress destination address
     */
    public CoapPacket(Code code, MessageType messageType, InetSocketAddress otherEndAddress) {
        this.code = code;
        this.messageType = messageType;
        this.remoteAddress = otherEndAddress;
    }

    /**
     * Constructs CoAP request.
     *
     * @param method request method
     * @param messageType message type
     * @param uriPath uri path
     * @param remoteAddress destination address
     */
    public CoapPacket(Method method, MessageType messageType, String uriPath, InetSocketAddress remoteAddress) {
        this.method = method;
        this.messageType = messageType;
        this.headers().setUriPath(uriPath);
        this.remoteAddress = remoteAddress;
    }

    public static CoapPacket from(CoapRequest req) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CoapPacket from(SeparateResponse resp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapResponse toCoapResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SeparateResponse toSeparateResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InetSocketAddress getRemoteAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRemoteAddrString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns CoAP header options instance.
     *
     * @return header options instance
     */
    public final HeaderOptions headers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHeaderOptions(HeaderOptions options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates response CoapPacket object setting default response parameters.
     *
     * @return response CoapPacket object
     */
    public CoapPacket createResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates response CoapPacket object setting default response parameters.
     *
     * @param responseCode response code
     * @return response CoapPacket object
     */
    public CoapPacket createResponse(Code responseCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapPacket createResponseFrom(CoapResponse coapResponse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CoapRequest toCoapRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns CoAP message type.
     *
     * @return message type
     */
    public MessageType getMessageType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets CoAP message type.
     *
     * @param messageType message type
     */
    public void setMessageType(MessageType messageType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns method.
     *
     * @return method
     */
    public Method getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets CoAP method.
     *
     * @param method method
     */
    public void setMethod(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets message identification.
     *
     * @param messageID message ID
     */
    public void setMessageId(int messageID) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns message identification.
     *
     * @return message ID
     */
    public int getMessageId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return payload as byte array.
     *
     * @return payload
     */
    public Opaque getPayload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns payload as String.
     *
     * @return payload as String or null if payload is empty
     */
    public String getPayloadString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets CoAP payload data as String.
     *
     * @param payload payload
     */
    public void setPayload(String payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets CoAP payload data as byte array.
     *
     * @param payload payload
     */
    public void setPayload(Opaque payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setToken(Opaque token) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Opaque getToken() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns CoAP code.
     *
     * @return code value or null
     */
    public Code getCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets CoAP code.
     *
     * @param code CoAP code
     */
    public void setCode(Code code) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Indicates if this CoAP packet is Confirmable and must be acknowledged.
     *
     * @return true if this message must be acknowledged
     */
    public boolean isConfirmable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString(boolean printFullPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString(boolean printFullPayload, boolean printPayloadOnlyAsHex, boolean printAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString(boolean printFullPayload, boolean printPayloadOnlyAsHex, boolean printAddress, boolean doNotPrintPayload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("PMD.AvoidDuplicateLiterals")
    private void payloadToString(boolean printFullPayload, boolean printPayloadOnlyAsHex, boolean doNotPrintPayload, StringBuilder sb) {
        if (payload.nonEmpty()) {
            if (doNotPrintPayload) {
                sb.append(" pl(").append(payload.size()).append(')');
            } else {
                payloadToString(printFullPayload, sb, printPayloadOnlyAsHex);
            }
        }
    }

    private void payloadToString(boolean printFullPayload, StringBuilder sb, boolean printPayloadOnlyAsHex) {
        if (!printPayloadOnlyAsHex && isTextBasedContentFormat()) {
            String decodedPayload = getPayloadString();
            if (decodedPayload.length() < 46 || printFullPayload) {
                sb.append(" pl:'").append(decodedPayload).append('\'');
            } else {
                sb.append(" pl(").append(payload.size()).append("):'").append(decodedPayload, 0, 44).append("..'");
            }
        } else {
            if (!printFullPayload) {
                sb.append(" pl(").append(payload.size()).append("):0x").append(payload.toHex(22));
            } else {
                sb.append(" pl(").append(payload.size()).append("):0x").append(payload.toHex());
            }
        }
    }

    private boolean isTextBasedContentFormat() {
        if (headers().getContentFormat() == null) {
            return false;
        }
        return headers().getContentFormat() == MediaTypes.CT_TEXT_PLAIN || headers().getContentFormat() == MediaTypes.CT_APPLICATION_JSON || headers().getContentFormat() == MediaTypes.CT_APPLICATION_LINK__FORMAT || headers().getContentFormat() == MediaTypes.CT_APPLICATION_XML || headers().getContentFormat() == MediaTypes.CT_APPLICATION_LWM2M_JSON;
    }

    public boolean isEmptyAck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSeparateResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTransportContext(TransportContext transportContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TransportContext getTransportContext() {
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
