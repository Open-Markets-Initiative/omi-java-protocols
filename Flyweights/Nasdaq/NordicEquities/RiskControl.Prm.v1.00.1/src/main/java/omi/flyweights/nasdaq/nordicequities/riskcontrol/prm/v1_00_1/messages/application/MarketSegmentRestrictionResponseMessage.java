package omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application;

import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.enums.State;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Codec;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Message;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.TextView;

/**
 * Represents the MarketSegmentRestrictionResponseMessage message from the RiskControl protocol.
 *
 * <p>
 * Indicates that a Market Segment has been restricted or non-restricted for a given PRM Account
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketSegmentRestrictionResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Segment Restriction Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * Where {@link #userRefNum()} starts, from the message's start.
     */
    public static final int USER_REF_NUM_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 4;

    /**
     * Where {@link #prmAccount()} starts, from the message's start.
     */
    public static final int PRM_ACCOUNT_OFFSET = 12;

    /**
     * Where {@link #marketSegment()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_OFFSET = 18;

    /**
     * Where {@link #state()} starts, from the message's start.
     */
    public static final int STATE_OFFSET = 20;

    private final TextView prmAccountView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketSegmentRestrictionResponseMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * A unique sequential number starting from 1 at start of day
     *
     * @return the value
     */
    public long userRefNum() {
        return Codec.getIntBE(buffer, offset + USER_REF_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds past midnight in UTC
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * PRM Account in which the settings apply
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView prmAccount() {
        return prmAccountView.wrap(buffer, offset + PRM_ACCOUNT_OFFSET);
    }

    /**
     * PRM Account in which the settings apply
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long prmAccountRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PRM_ACCOUNT_OFFSET);
    }

    /**
     * Market Segment to be restricted
     *
     * @return the value
     */
    public int marketSegment() {
        return Codec.getShortBE(buffer, offset + MARKET_SEGMENT_OFFSET) & 0xFFFF;
    }

    /**
     * Describes whether the restriction is currently active, previous value kept if ?
     *
     * @return the value, or null when the protocol declares none for {@link #stateRaw()}
     */
    public State state() {
        return State.get(stateRaw());
    }

    /**
     * Describes whether the restriction is currently active, previous value kept if ?
     *
     * @return the value as it was sent
     */
    public char stateRaw() {
        return (char) (buffer.getByte(offset + STATE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userRefNum=").append(userRefNum());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", prmAccount=").append(prmAccount());
        builder.append(", marketSegment=").append(marketSegment());
        State state = state();
        if (state == null) {
            builder.append(", state=").append(stateRaw());
        }
        else {
            builder.append(", state=").append(state.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
