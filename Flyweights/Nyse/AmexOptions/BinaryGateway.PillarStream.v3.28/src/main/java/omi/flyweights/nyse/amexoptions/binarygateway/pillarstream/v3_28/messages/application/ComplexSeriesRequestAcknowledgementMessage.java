package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.ReasonCode;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.SideU;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.groups.LegGroupEntry;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.groups.LegGroupList;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Codec;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Flyweight;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Message;

/**
 * Represents the ComplexSeriesRequestAcknowledgementMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Complex Series Request Acknowledgement Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexSeriesRequestAcknowledgementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Series Request Acknowledgement Message";

    /**
     * The least length of the message in bytes, with no Leg Group entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 24;

    /**
     * Where {@link #transactTimeTimestamp()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #reasonCode()} starts, from the message's start.
     */
    public static final int REASON_CODE_OFFSET = 16;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 18;

    /**
     * Where {@link #sideU()} starts, from the message's start.
     */
    public static final int SIDE_U_OFFSET = 22;

    /**
     * Where {@link #repeatingGroups()} starts, from the message's start.
     */
    public static final int REPEATING_GROUPS_OFFSET = 23;

    /**
     * Where {@link #legGroup()} starts, from the message's start.
     */
    public static final int LEG_GROUP_OFFSET = 24;

    private final LegGroupList legGroupList = new LegGroupList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexSeriesRequestAcknowledgementMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Leg Group entries as {@link #repeatingGroups()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = LEG_GROUP_OFFSET + (long) repeatingGroups() * LegGroupEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Exchange application time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTimeTimestamp() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_TIMESTAMP_OFFSET);
    }

    /**
     * Client order identifier unique per Username and MPID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Matching engine reason code qualifying the event
     *
     * @return the value, or null when the protocol declares none for {@link #reasonCodeRaw()}
     */
    public ReasonCode reasonCode() {
        return ReasonCode.get(reasonCodeRaw());
    }

    /**
     * Matching engine reason code qualifying the event
     *
     * @return the value as it was sent
     */
    public int reasonCodeRaw() {
        return Codec.getShortLE(buffer, offset + REASON_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Identifier of the security; both sides of a cross must match
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Optional side change; zero indicates no change
     *
     * @return the value, or null when the protocol declares none for {@link #sideURaw()}
     */
    public SideU sideU() {
        return SideU.get(sideURaw());
    }

    /**
     * Optional side change; zero indicates no change
     *
     * @return the value as it was sent
     */
    public short sideURaw() {
        return (short) (buffer.getByte(offset + SIDE_U_OFFSET) & 0xFF);
    }

    /**
     * Number of repeating quote acknowledgement groups included
     *
     * @return the value
     */
    public short repeatingGroups() {
        return (short) (buffer.getByte(offset + REPEATING_GROUPS_OFFSET) & 0xFF);
    }

    /**
     * Complex Series Request Acknowledgement repeating groups
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #repeatingGroups()} counts
     */
    public LegGroupList legGroup() {
        return legGroupList.wrap(buffer, offset + LEG_GROUP_OFFSET, (int) repeatingGroups());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTimeTimestamp=").append(transactTimeTimestamp());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        ReasonCode reasonCode = reasonCode();
        if (reasonCode == null) {
            builder.append(", reasonCode=").append(reasonCodeRaw());
        }
        else {
            builder.append(", reasonCode=").append(reasonCode.name());
        }
        builder.append(", symbolId=").append(symbolId());
        SideU sideU = sideU();
        if (sideU == null) {
            builder.append(", sideU=").append(sideURaw());
        }
        else {
            builder.append(", sideU=").append(sideU.name());
        }
        builder.append(", repeatingGroups=").append(repeatingGroups());
        builder.append(", legGroup=[");
        LegGroupList entries = legGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
