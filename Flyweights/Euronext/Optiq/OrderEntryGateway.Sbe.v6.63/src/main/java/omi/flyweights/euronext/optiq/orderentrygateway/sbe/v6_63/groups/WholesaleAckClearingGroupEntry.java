package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_63.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_63.enums.Side;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_63.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_63.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Wholesale Ack Clearing Group.
 *
 * <p>
 * WholesaleAckClearingRep
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class WholesaleAckClearingGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #symbolIndex()} starts, from the entry's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 4;

    /**
     * Where {@link #investmentDecisionWFirmShortCode()} starts, from the entry's start.
     */
    public static final int INVESTMENT_DECISION_W_FIRM_SHORT_CODE_OFFSET = 5;

    /**
     * Where {@link #nonExecutingBrokerShortCode()} starts, from the entry's start.
     */
    public static final int NON_EXECUTING_BROKER_SHORT_CODE_OFFSET = 9;

    /**
     * Where {@link #clientIdentificationShortcode()} starts, from the entry's start.
     */
    public static final int CLIENT_IDENTIFICATION_SHORTCODE_OFFSET = 13;

    /**
     * Where {@link #nonExecutingClientId()} starts, from the entry's start.
     */
    public static final int NON_EXECUTING_CLIENT_ID_OFFSET = 17;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public WholesaleAckClearingGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * investmentDecisionWFirmShortCode
     *
     * @return the value
     */
    public int investmentDecisionWFirmShortCode() {
        return Codec.getIntLE(buffer, offset + INVESTMENT_DECISION_W_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * nonExecutingBrokerShortCode
     *
     * @return the value
     */
    public int nonExecutingBrokerShortCode() {
        return Codec.getIntLE(buffer, offset + NON_EXECUTING_BROKER_SHORT_CODE_OFFSET);
    }

    /**
     * clientIdentificationShortcode
     *
     * @return the value
     */
    public int clientIdentificationShortcode() {
        return Codec.getIntLE(buffer, offset + CLIENT_IDENTIFICATION_SHORTCODE_OFFSET);
    }

    /**
     * nonExecutingClientID
     *
     * @return the value
     */
    public int nonExecutingClientId() {
        return Codec.getShortLE(buffer, offset + NON_EXECUTING_CLIENT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", investmentDecisionWFirmShortCode=").append(investmentDecisionWFirmShortCode());
        builder.append(", nonExecutingBrokerShortCode=").append(nonExecutingBrokerShortCode());
        builder.append(", clientIdentificationShortcode=").append(clientIdentificationShortcode());
        builder.append(", nonExecutingClientId=").append(nonExecutingClientId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
